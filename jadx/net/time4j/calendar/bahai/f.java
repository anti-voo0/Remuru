package net.time4j.calendar.bahai;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: FormattedContent.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class f {
    private static final /* synthetic */ f[] $VALUES;
    public static final f HTML;
    public static final f MEANING;
    public static final f TRANSCRIPTION;

    /* JADX INFO: compiled from: FormattedContent.java */
    enum a extends f {
        a(String str, int i10) {
            super(str, i10);
        }

        @Override // net.time4j.calendar.bahai.f
        String a() {
            return "t";
        }
    }

    static {
        a aVar = new a("TRANSCRIPTION", 0);
        TRANSCRIPTION = aVar;
        f fVar = new f("MEANING", 1) { // from class: net.time4j.calendar.bahai.f.b
            @Override // net.time4j.calendar.bahai.f
            String a() {
                return "m";
            }
        };
        MEANING = fVar;
        f fVar2 = new f("HTML", 2) { // from class: net.time4j.calendar.bahai.f.c
            @Override // net.time4j.calendar.bahai.f
            String a() {
                return "h";
            }
        };
        HTML = fVar2;
        $VALUES = new f[]{aVar, fVar, fVar2};
    }

    private f(String str, int i10) {
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) $VALUES.clone();
    }

    abstract String a();

    f(String str, int i10, a aVar) {
    }
}