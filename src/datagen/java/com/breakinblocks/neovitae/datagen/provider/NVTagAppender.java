package com.breakinblocks.neovitae.datagen.provider;

import net.minecraft.core.Registry;
import net.minecraft.data.tags.TagAppender;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagEntry;
import net.minecraft.tags.TagKey;

import java.util.Collection;
import java.util.List;

public final class NVTagAppender<T> implements TagAppender<T> {
    private final TagAppender<T> delegate;
    private final Registry<T> registry;

    public NVTagAppender(TagAppender<T> delegate, Registry<T> registry) {
        this.delegate = delegate;
        this.registry = registry;
    }

    private ResourceKey<T> keyOf(T value) {
        return registry.getResourceKey(value)
                .orElseThrow(() -> new IllegalStateException("Unregistered tag entry: " + value));
    }

    @SafeVarargs
    public final NVTagAppender<T> add(T... values) {
        for (T value : values) {
            delegate.add(keyOf(value));
        }
        return this;
    }

    public NVTagAppender<T> addAll(List<? extends T> values) {
        for (T value : values) {
            delegate.add(keyOf(value));
        }
        return this;
    }

    @Override
    public NVTagAppender<T> add(ResourceKey<T> element) {
        delegate.add(element);
        return this;
    }

    @SafeVarargs
    @Override
    public final NVTagAppender<T> add(ResourceKey<T>... elements) {
        for (ResourceKey<T> element : elements) {
            delegate.add(element);
        }
        return this;
    }

    @Override
    public NVTagAppender<T> addAll(Collection<ResourceKey<T>> elements) {
        elements.forEach(delegate::add);
        return this;
    }

    @Override
    public NVTagAppender<T> addOptional(ResourceKey<T> element) {
        delegate.addOptional(element);
        return this;
    }

    @Override
    public NVTagAppender<T> addTag(TagKey<T> tag) {
        delegate.addTag(tag);
        return this;
    }

    @Override
    public NVTagAppender<T> addOptionalTag(TagKey<T> tag) {
        delegate.addOptionalTag(tag);
        return this;
    }

    @SafeVarargs
    @Override
    public final NVTagAppender<T> addTags(TagKey<T>... values) {
        for (TagKey<T> value : values) {
            delegate.addTag(value);
        }
        return this;
    }

    @Override
    public NVTagAppender<T> add(TagEntry entry) {
        delegate.add(entry);
        return this;
    }

    @Override
    public NVTagAppender<T> replace(boolean value) {
        delegate.replace(value);
        return this;
    }

    @Override
    public NVTagAppender<T> remove(ResourceKey<T> element) {
        delegate.remove(element);
        return this;
    }

    @Override
    public NVTagAppender<T> remove(TagKey<T> tag) {
        delegate.remove(tag);
        return this;
    }
}
