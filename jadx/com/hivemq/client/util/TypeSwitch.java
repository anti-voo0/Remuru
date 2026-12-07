package com.hivemq.client.util;

import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes5.dex */
public interface TypeSwitch<T> {

    public static class Default<T> implements TypeSwitch<T> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        @Nullable
        private final T f91452t;

        Default(@Nullable T t10) {
            this.f91452t = t10;
        }

        @Override // com.hivemq.client.util.TypeSwitch
        @NotNull
        /* JADX INFO: renamed from: is */
        public <I extends T> TypeSwitch<T> is2(@NotNull Class<I> cls, @NotNull Consumer<I> consumer) {
            if (!cls.isInstance(this.f91452t)) {
                return this;
            }
            consumer.accept(this.f91452t);
            return TypeSwitch.never();
        }
    }

    public static class Never implements TypeSwitch<Object> {

        @NotNull
        static final Never INSTANCE = new Never();

        private Never() {
        }

        @Override // com.hivemq.client.util.TypeSwitch
        @NotNull
        /* JADX INFO: renamed from: is, reason: merged with bridge method [inline-methods] */
        public <I> TypeSwitch<Object> is2(@NotNull Class<I> cls, @NotNull Consumer<I> consumer) {
            return this;
        }
    }

    @NotNull
    static <T> TypeSwitch<T> never() {
        return Never.INSTANCE;
    }

    @NotNull
    static <T> TypeSwitch<T> when(@Nullable T t10) {
        return t10 == null ? never() : new Default(t10);
    }

    @NotNull
    /* JADX INFO: renamed from: is */
    <I extends T> TypeSwitch<T> is2(@NotNull Class<I> cls, @NotNull Consumer<I> consumer);
}