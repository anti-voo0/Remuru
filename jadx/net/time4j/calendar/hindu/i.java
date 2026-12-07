package net.time4j.calendar.hindu;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: HinduRule.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class i {
    private static final /* synthetic */ i[] $VALUES;
    public static final i AMANTA;
    public static final i AMANTA_ASHADHA;
    public static final i AMANTA_KARTIKA;
    public static final i MADRAS;
    public static final i MALAYALI;
    public static final i ORISSA;
    public static final i PURNIMANTA;
    public static final i TAMIL;

    /* JADX INFO: compiled from: HinduRule.java */
    enum a extends i {
        a(String str, int i10) {
            super(str, i10);
        }

        @Override // net.time4j.calendar.hindu.i
        net.time4j.calendar.hindu.f a() {
            return net.time4j.calendar.hindu.f.SAKA;
        }
    }

    static {
        a aVar = new a("ORISSA", 0);
        ORISSA = aVar;
        i iVar = new i("TAMIL", 1) { // from class: net.time4j.calendar.hindu.i.b
            @Override // net.time4j.calendar.hindu.i
            net.time4j.calendar.hindu.f a() {
                return net.time4j.calendar.hindu.f.SAKA;
            }
        };
        TAMIL = iVar;
        i iVar2 = new i("MALAYALI", 2) { // from class: net.time4j.calendar.hindu.i.c
            @Override // net.time4j.calendar.hindu.i
            net.time4j.calendar.hindu.f a() {
                return net.time4j.calendar.hindu.f.KOLLAM;
            }
        };
        MALAYALI = iVar2;
        i iVar3 = new i("MADRAS", 3) { // from class: net.time4j.calendar.hindu.i.d
            @Override // net.time4j.calendar.hindu.i
            net.time4j.calendar.hindu.f a() {
                return net.time4j.calendar.hindu.f.SAKA;
            }
        };
        MADRAS = iVar3;
        i iVar4 = new i("AMANTA", 4) { // from class: net.time4j.calendar.hindu.i.e
            @Override // net.time4j.calendar.hindu.i
            net.time4j.calendar.hindu.f a() {
                return net.time4j.calendar.hindu.f.VIKRAMA;
            }
        };
        AMANTA = iVar4;
        i iVar5 = new i("AMANTA_ASHADHA", 5) { // from class: net.time4j.calendar.hindu.i.f
            @Override // net.time4j.calendar.hindu.i
            net.time4j.calendar.hindu.f a() {
                return net.time4j.calendar.hindu.f.VIKRAMA;
            }
        };
        AMANTA_ASHADHA = iVar5;
        i iVar6 = new i("AMANTA_KARTIKA", 6) { // from class: net.time4j.calendar.hindu.i.g
            @Override // net.time4j.calendar.hindu.i
            net.time4j.calendar.hindu.f a() {
                return net.time4j.calendar.hindu.f.VIKRAMA;
            }
        };
        AMANTA_KARTIKA = iVar6;
        i iVar7 = new i("PURNIMANTA", 7) { // from class: net.time4j.calendar.hindu.i.h
            @Override // net.time4j.calendar.hindu.i
            net.time4j.calendar.hindu.f a() {
                return net.time4j.calendar.hindu.f.VIKRAMA;
            }
        };
        PURNIMANTA = iVar7;
        $VALUES = new i[]{aVar, iVar, iVar2, iVar3, iVar4, iVar5, iVar6, iVar7};
    }

    private i(String str, int i10) {
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) $VALUES.clone();
    }

    abstract net.time4j.calendar.hindu.f a();

    public j b() {
        return new j(this, a());
    }

    i(String str, int i10, a aVar) {
    }
}