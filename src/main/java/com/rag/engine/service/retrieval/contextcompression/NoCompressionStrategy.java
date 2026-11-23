package com.rag.engine.service.retrieval.contextcompression;

import com.rag.engine.dto.ChunkParagraph;
import com.rag.engine.dto.CompressedSentence;
import com.rag.engine.service.retrieval.dto.RankedChunk;
import com.rag.engine.service.retrieval.dto.RetrievedChunk;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class NoCompressionStrategy implements ContextCompressionStrategy{
    @Override
    public String getName() {
        return "no-compression";
    }

    @Override
    public List<CompressedSentence> compressContext(List<RankedChunk> chunks, String originalQuery) {

        List<CompressedSentence> list = new ArrayList<>();

        for (RankedChunk chunk : chunks){

            RetrievedChunk retrievedChunk = chunk.chunk();
            for (int i = 0; i < retrievedChunk.paragraphs().size(); ++i){
                ChunkParagraph chunkParagraph = retrievedChunk.paragraphs().get(i);
                list.add(new CompressedSentence(retrievedChunk.id(), retrievedChunk.section(), chunkParagraph.paragraphNumber(), chunkParagraph.pageNumber(), chunkParagraph.content(), chunk.score()));
            }
        }

        return list;
    }
}
