package cn.itcast.embedding;


import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.JsonReader;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * 套餐规则数据向量化处理组件
 * 在应用启动时将rule.json中的规则数据转换为向量并存储到向量数据库
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class PackageDataEmbedding {

    private final VectorStore vectorStore;

    @Value("classpath:rule.json")
    private Resource resource;

    @PostConstruct
    public void init() throws Exception {
        // 1. 创建JSON读取器并加载文件内容
        JsonReader jsonReader = new JsonReader(this.resource, "type", "condition", "description");
        List<Document> documentList = jsonReader.get();

        // 2. 将处理后的文档向量化并存入向量存储
        this.vectorStore.add(documentList);
        log.info("数据写入向量库成功，数据条数：{}", documentList.size());
    }
}