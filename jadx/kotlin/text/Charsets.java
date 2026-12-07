package kotlin.text;

import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Charsets.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0006R\u0014\u0010\u0011\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0006R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0006R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0006R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0006R\u0011\u0010\u001a\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001b\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\b\u0010\u0019R\u0011\u0010\u001c\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0019¨\u0006\u001d"}, d2 = {"Lkotlin/text/Charsets;", "", "<init>", "()V", "Ljava/nio/charset/Charset;", "b", "Ljava/nio/charset/Charset;", "UTF_8", "c", "UTF_16", "d", "UTF_16BE", "e", "UTF_16LE", "f", "US_ASCII", "g", "ISO_8859_1", "h", "utf_32", "i", "utf_32le", "j", "utf_32be", "a", "()Ljava/nio/charset/Charset;", "UTF_32", "UTF_32LE", "UTF_32BE", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Charsets {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final Charsets f108687a = new Charsets();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final Charset f108688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final Charset f108689c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final Charset f108690d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final Charset f108691e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final Charset f108692f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final Charset f108693g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private static volatile Charset f108694h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.m
    private static volatile Charset f108695i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.m
    private static volatile Charset f108696j;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        Intrinsics.o(charsetForName, "forName(...)");
        f108688b = charsetForName;
        Charset charsetForName2 = Charset.forName("UTF-16");
        Intrinsics.o(charsetForName2, "forName(...)");
        f108689c = charsetForName2;
        Charset charsetForName3 = Charset.forName("UTF-16BE");
        Intrinsics.o(charsetForName3, "forName(...)");
        f108690d = charsetForName3;
        Charset charsetForName4 = Charset.forName("UTF-16LE");
        Intrinsics.o(charsetForName4, "forName(...)");
        f108691e = charsetForName4;
        Charset charsetForName5 = Charset.forName("US-ASCII");
        Intrinsics.o(charsetForName5, "forName(...)");
        f108692f = charsetForName5;
        Charset charsetForName6 = Charset.forName("ISO-8859-1");
        Intrinsics.o(charsetForName6, "forName(...)");
        f108693g = charsetForName6;
    }

    private Charsets() {
    }

    @qd.l
    @JvmName(name = "UTF32")
    public final Charset a() {
        Charset charset = f108694h;
        if (charset != null) {
            return charset;
        }
        Charset charsetForName = Charset.forName("UTF-32");
        Intrinsics.o(charsetForName, "forName(...)");
        f108694h = charsetForName;
        return charsetForName;
    }

    @qd.l
    @JvmName(name = "UTF32_BE")
    public final Charset b() {
        Charset charset = f108696j;
        if (charset != null) {
            return charset;
        }
        Charset charsetForName = Charset.forName("UTF-32BE");
        Intrinsics.o(charsetForName, "forName(...)");
        f108696j = charsetForName;
        return charsetForName;
    }

    @qd.l
    @JvmName(name = "UTF32_LE")
    public final Charset c() {
        Charset charset = f108695i;
        if (charset != null) {
            return charset;
        }
        Charset charsetForName = Charset.forName("UTF-32LE");
        Intrinsics.o(charsetForName, "forName(...)");
        f108695i = charsetForName;
        return charsetForName;
    }
}