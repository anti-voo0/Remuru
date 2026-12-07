package com.google.common.cache;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: RemovalCause.java */
/* JADX INFO: loaded from: classes4.dex */
@h
@com.google.common.annotations.b
public abstract class u {
    public static final u EXPLICIT = new a("EXPLICIT", 0);
    public static final u REPLACED = new u("REPLACED", 1) { // from class: com.google.common.cache.u.b
        @Override // com.google.common.cache.u
        boolean b() {
            return false;
        }
    };
    public static final u COLLECTED = new u("COLLECTED", 2) { // from class: com.google.common.cache.u.c
        @Override // com.google.common.cache.u
        boolean b() {
            return true;
        }
    };
    public static final u EXPIRED = new u("EXPIRED", 3) { // from class: com.google.common.cache.u.d
        @Override // com.google.common.cache.u
        boolean b() {
            return true;
        }
    };
    public static final u SIZE = new u("SIZE", 4) { // from class: com.google.common.cache.u.e
        @Override // com.google.common.cache.u
        boolean b() {
            return true;
        }
    };
    private static final /* synthetic */ u[] $VALUES = a();

    /* JADX INFO: compiled from: RemovalCause.java */
    enum a extends u {
        a(String $enum$name, int $enum$ordinal) {
            super($enum$name, $enum$ordinal);
        }

        @Override // com.google.common.cache.u
        boolean b() {
            return false;
        }
    }

    private u(String $enum$name, int $enum$ordinal) {
    }

    private static /* synthetic */ u[] a() {
        return new u[]{EXPLICIT, REPLACED, COLLECTED, EXPIRED, SIZE};
    }

    public static u valueOf(String name) {
        return (u) Enum.valueOf(u.class, name);
    }

    public static u[] values() {
        return (u[]) $VALUES.clone();
    }

    abstract boolean b();

    u(String str, int i10, a aVar) {
    }
}