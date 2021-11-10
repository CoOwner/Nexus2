package com.hyzeria.hub.model;

import java.util.concurrent.CompletableFuture;

/**
 * @author Emily
 * @since 11/9/2021
 */

public interface PersistentModel<K> {

    void load(CompletableFuture<K> k);

    CompletableFuture<Void> save();

}
