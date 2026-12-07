package net.time4j.tz.model;

import androidx.compose.runtime.tooling.f0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: OffsetIndicator.java */
/* JADX INFO: loaded from: classes7.dex */
public class i {
    private static final /* synthetic */ i[] $VALUES;
    public static final i STANDARD_TIME;
    public static final i UTC_TIME;
    static final i[] VALUES;
    public static final i WALL_TIME;

    /* JADX INFO: compiled from: OffsetIndicator.java */
    enum a extends i {
        a(String str, int i10) {
            super(str, i10);
        }

        @Override // net.time4j.tz.model.i
        public char a() {
            return 'u';
        }
    }

    static {
        a aVar = new a("UTC_TIME", 0);
        UTC_TIME = aVar;
        i iVar = new i("STANDARD_TIME", 1) { // from class: net.time4j.tz.model.i.b
            @Override // net.time4j.tz.model.i
            public char a() {
                return 's';
            }
        };
        STANDARD_TIME = iVar;
        i iVar2 = new i("WALL_TIME", 2) { // from class: net.time4j.tz.model.i.c
            @Override // net.time4j.tz.model.i
            public char a() {
                return 'w';
            }
        };
        WALL_TIME = iVar2;
        $VALUES = new i[]{aVar, iVar, iVar2};
        VALUES = values();
    }

    private i(String str, int i10) {
    }

    public static i b(char c10) {
        if (c10 != 'g') {
            if (c10 == 's') {
                return STANDARD_TIME;
            }
            if (c10 != 'u') {
                if (c10 == 'w') {
                    return WALL_TIME;
                }
                if (c10 != 'z') {
                    throw new IllegalArgumentException(f0.a("Unknown offset indicator: ", c10));
                }
            }
        }
        return UTC_TIME;
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) $VALUES.clone();
    }

    public char a() {
        throw new AbstractMethodError();
    }

    i(String str, int i10, a aVar) {
    }
}