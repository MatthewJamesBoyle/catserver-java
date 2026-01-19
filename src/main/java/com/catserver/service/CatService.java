package com.catserver.service;

import com.catserver.domain.CatResult;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

@Service
public class CatService {

    private final ImageGetter imageGetter;
    private final FactGetter factGetter;

    public CatService(ImageGetter imageGetter, FactGetter factGetter) {
        this.imageGetter = imageGetter;
        this.factGetter = factGetter;
    }

    public CatResult getImageAndFact() {
        CompletableFuture<String> imageFuture = CompletableFuture.supplyAsync(imageGetter::getImage);
        CompletableFuture<String> factFuture = CompletableFuture.supplyAsync(factGetter::getFact);

        try {
            CompletableFuture.allOf(imageFuture, factFuture).join();
            return new CatResult(imageFuture.get(), factFuture.get());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Interrupted while fetching cat data", e);
        } catch (ExecutionException e) {
            throw new RuntimeException("Error fetching cat data", e.getCause());
        }
    }
}
