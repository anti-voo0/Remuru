package kotlin.text;

import androidx.compose.material3.ob;
import kotlin.ExperimentalStdlibApi;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.SinceKotlin;
import kotlin.Unit;
import kotlin.WasExperimental;
import kotlin.internal.InlineOnly;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: HexFormat.kt */
/* JADX INFO: loaded from: classes7.dex */
@SinceKotlin(version = "2.2")
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0004\u0018\u0019\u001a\u001bB!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001c"}, d2 = {"Lkotlin/text/HexFormat;", "", "", "upperCase", "Lkotlin/text/HexFormat$BytesHexFormat;", "bytes", "Lkotlin/text/HexFormat$NumberHexFormat;", "number", "<init>", "(ZLkotlin/text/HexFormat$BytesHexFormat;Lkotlin/text/HexFormat$NumberHexFormat;)V", "", "toString", "()Ljava/lang/String;", "a", "Z", "e", "()Z", "b", "Lkotlin/text/HexFormat$BytesHexFormat;", "c", "()Lkotlin/text/HexFormat$BytesHexFormat;", "Lkotlin/text/HexFormat$NumberHexFormat;", "d", "()Lkotlin/text/HexFormat$NumberHexFormat;", "BytesHexFormat", "NumberHexFormat", "Builder", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
@WasExperimental(markerClass = {ExperimentalStdlibApi.class})
public final class HexFormat {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    public static final Companion f108713d = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final HexFormat f108714e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final HexFormat f108715f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f108716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final BytesHexFormat f108717b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final NumberHexFormat f108718c;

    /* JADX INFO: compiled from: HexFormat.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\u0018\u00002\u00020\u0001B\t\b\u0001¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\t\u001a\u00020\u00062\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007H\u0087\bø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ,\u0010\f\u001a\u00020\u00062\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007H\u0087\bø\u0001\u0000¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0016\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0017R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001d\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001cR\u0011\u0010 \u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006!"}, d2 = {"Lkotlin/text/HexFormat$Builder;", "", "<init>", "()V", "Lkotlin/Function1;", "Lkotlin/text/HexFormat$BytesHexFormat$Builder;", "", "Lkotlin/ExtensionFunctionType;", "builderAction", "b", "(Lkotlin/jvm/functions/Function1;)V", "Lkotlin/text/HexFormat$NumberHexFormat$Builder;", "f", "Lkotlin/text/HexFormat;", "a", "()Lkotlin/text/HexFormat;", "", "Z", "e", "()Z", "g", "(Z)V", "upperCase", "Lkotlin/text/HexFormat$BytesHexFormat$Builder;", "_bytes", "c", "Lkotlin/text/HexFormat$NumberHexFormat$Builder;", "_number", "()Lkotlin/text/HexFormat$BytesHexFormat$Builder;", "bytes", "d", "()Lkotlin/text/HexFormat$NumberHexFormat$Builder;", "number", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f108719a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.m
        private BytesHexFormat.Builder f108720b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.m
        private NumberHexFormat.Builder f108721c;

        @PublishedApi
        public Builder() {
            HexFormat.f108713d.getClass();
            this.f108719a = HexFormat.f108714e.e();
        }

        @InlineOnly
        private final void b(Function1<? super BytesHexFormat.Builder, Unit> builderAction) {
            Intrinsics.p(builderAction, "builderAction");
            builderAction.invoke(c());
        }

        @InlineOnly
        private final void f(Function1<? super NumberHexFormat.Builder, Unit> builderAction) {
            Intrinsics.p(builderAction, "builderAction");
            builderAction.invoke(d());
        }

        @qd.l
        @PublishedApi
        public final HexFormat a() {
            BytesHexFormat bytesHexFormatA;
            NumberHexFormat numberHexFormatA;
            boolean z10 = this.f108719a;
            BytesHexFormat.Builder builder = this.f108720b;
            if (builder != null) {
                bytesHexFormatA = builder.a();
            } else {
                BytesHexFormat.f108722j.getClass();
                bytesHexFormatA = BytesHexFormat.f108723k;
            }
            NumberHexFormat.Builder builder2 = this.f108721c;
            if (builder2 != null) {
                numberHexFormatA = builder2.a();
            } else {
                NumberHexFormat.f108739h.getClass();
                numberHexFormatA = NumberHexFormat.f108740i;
            }
            return new HexFormat(z10, bytesHexFormatA, numberHexFormatA);
        }

        @qd.l
        public final BytesHexFormat.Builder c() {
            if (this.f108720b == null) {
                this.f108720b = new BytesHexFormat.Builder();
            }
            BytesHexFormat.Builder builder = this.f108720b;
            Intrinsics.m(builder);
            return builder;
        }

        @qd.l
        public final NumberHexFormat.Builder d() {
            if (this.f108721c == null) {
                this.f108721c = new NumberHexFormat.Builder();
            }
            NumberHexFormat.Builder builder = this.f108721c;
            Intrinsics.m(builder);
            return builder;
        }

        public final boolean e() {
            return this.f108719a;
        }

        public final void g(boolean z10) {
            this.f108719a = z10;
        }
    }

    /* JADX INFO: compiled from: HexFormat.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u0000  2\u00020\u0001:\u0002'(B9\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0012\u001a\u00060\u000ej\u0002`\u000f2\n\u0010\u0010\u001a\u00060\u000ej\u0002`\u000f2\u0006\u0010\u0011\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001c\u0010\rR\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u0019\u0010\rR\u0017\u0010\t\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u001d\u0010\rR\u001a\u0010\"\u001a\u00020\u001e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010$\u001a\u00020\u001e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001f\u001a\u0004\b#\u0010!R\u001a\u0010&\u001a\u00020\u001e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b%\u0010\u001f\u001a\u0004\b%\u0010!¨\u0006)"}, d2 = {"Lkotlin/text/HexFormat$BytesHexFormat;", "", "", "bytesPerLine", "bytesPerGroup", "", "groupSeparator", "byteSeparator", "bytePrefix", "byteSuffix", "<init>", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "sb", "indent", "b", "(Ljava/lang/StringBuilder;Ljava/lang/String;)Ljava/lang/StringBuilder;", "a", "I", "g", "()I", "f", "c", "Ljava/lang/String;", "h", "d", "e", "", "Z", "j", "()Z", "noLineAndGroupSeparator", "k", "shortByteSeparatorNoPrefixAndSuffix", "i", "ignoreCase", "Builder", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class BytesHexFormat {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @qd.l
        public static final Companion f108722j = new Companion(null);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @qd.l
        private static final BytesHexFormat f108723k = new BytesHexFormat(Integer.MAX_VALUE, Integer.MAX_VALUE, "  ", "", "", "");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f108724a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f108725b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private final String f108726c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private final String f108727d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        private final String f108728e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.l
        private final String f108729f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final boolean f108730g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f108731h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final boolean f108732i;

        /* JADX INFO: compiled from: HexFormat.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006R*\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00078\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR*\u0010\u0012\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00078\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\t\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR\"\u0010\u001a\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R*\u0010\u001d\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\u00138\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u0014\u0010\u0017\"\u0004\b\u001c\u0010\u0019R*\u0010\u001f\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\u00138\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0015\u001a\u0004\b\u000f\u0010\u0017\"\u0004\b\u001e\u0010\u0019R*\u0010!\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\u00138\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b \u0010\u0019¨\u0006\""}, d2 = {"Lkotlin/text/HexFormat$BytesHexFormat$Builder;", "", "<init>", "()V", "Lkotlin/text/HexFormat$BytesHexFormat;", "a", "()Lkotlin/text/HexFormat$BytesHexFormat;", "", "value", "I", "f", "()I", "l", "(I)V", "bytesPerLine", "b", "e", "k", "bytesPerGroup", "", "c", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "m", "(Ljava/lang/String;)V", "groupSeparator", "d", "i", "byteSeparator", "h", "bytePrefix", "j", "byteSuffix", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Builder {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f108733a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f108734b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            @qd.l
            private String f108735c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            @qd.l
            private String f108736d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            @qd.l
            private String f108737e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            @qd.l
            private String f108738f;

            public Builder() {
                Companion companion = BytesHexFormat.f108722j;
                companion.getClass();
                this.f108733a = BytesHexFormat.f108723k.g();
                companion.getClass();
                this.f108734b = BytesHexFormat.f108723k.f();
                companion.getClass();
                this.f108735c = BytesHexFormat.f108723k.h();
                companion.getClass();
                this.f108736d = BytesHexFormat.f108723k.d();
                companion.getClass();
                this.f108737e = BytesHexFormat.f108723k.c();
                companion.getClass();
                this.f108738f = BytesHexFormat.f108723k.e();
            }

            @qd.l
            public final BytesHexFormat a() {
                return new BytesHexFormat(this.f108733a, this.f108734b, this.f108735c, this.f108736d, this.f108737e, this.f108738f);
            }

            @qd.l
            public final String b() {
                return this.f108737e;
            }

            @qd.l
            public final String c() {
                return this.f108736d;
            }

            @qd.l
            public final String d() {
                return this.f108738f;
            }

            public final int e() {
                return this.f108734b;
            }

            public final int f() {
                return this.f108733a;
            }

            @qd.l
            public final String g() {
                return this.f108735c;
            }

            public final void h(@qd.l String value) {
                Intrinsics.p(value, "value");
                if (StringsKt__StringsKt.m3(value, '\n', false, 2, null) || StringsKt__StringsKt.m3(value, '\r', false, 2, null)) {
                    throw new IllegalArgumentException("LF and CR characters are prohibited in bytePrefix, but was ".concat(value));
                }
                this.f108737e = value;
            }

            public final void i(@qd.l String value) {
                Intrinsics.p(value, "value");
                if (StringsKt__StringsKt.m3(value, '\n', false, 2, null) || StringsKt__StringsKt.m3(value, '\r', false, 2, null)) {
                    throw new IllegalArgumentException("LF and CR characters are prohibited in byteSeparator, but was ".concat(value));
                }
                this.f108736d = value;
            }

            public final void j(@qd.l String value) {
                Intrinsics.p(value, "value");
                if (StringsKt__StringsKt.m3(value, '\n', false, 2, null) || StringsKt__StringsKt.m3(value, '\r', false, 2, null)) {
                    throw new IllegalArgumentException("LF and CR characters are prohibited in byteSuffix, but was ".concat(value));
                }
                this.f108738f = value;
            }

            public final void k(int i10) {
                if (i10 <= 0) {
                    throw new IllegalArgumentException(android.support.v4.media.a.a("Non-positive values are prohibited for bytesPerGroup, but was ", i10));
                }
                this.f108734b = i10;
            }

            public final void l(int i10) {
                if (i10 <= 0) {
                    throw new IllegalArgumentException(android.support.v4.media.a.a("Non-positive values are prohibited for bytesPerLine, but was ", i10));
                }
                this.f108733a = i10;
            }

            public final void m(@qd.l String str) {
                Intrinsics.p(str, "<set-?>");
                this.f108735c = str;
            }
        }

        /* JADX INFO: compiled from: HexFormat.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lkotlin/text/HexFormat$BytesHexFormat$Companion;", "", "<init>", "()V", "Lkotlin/text/HexFormat$BytesHexFormat;", "Default", "Lkotlin/text/HexFormat$BytesHexFormat;", "a", "()Lkotlin/text/HexFormat$BytesHexFormat;", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @qd.l
            public final BytesHexFormat a() {
                return BytesHexFormat.f108723k;
            }

            private Companion() {
            }
        }

        public BytesHexFormat(int i10, int i11, @qd.l String groupSeparator, @qd.l String byteSeparator, @qd.l String bytePrefix, @qd.l String byteSuffix) {
            Intrinsics.p(groupSeparator, "groupSeparator");
            Intrinsics.p(byteSeparator, "byteSeparator");
            Intrinsics.p(bytePrefix, "bytePrefix");
            Intrinsics.p(byteSuffix, "byteSuffix");
            this.f108724a = i10;
            this.f108725b = i11;
            this.f108726c = groupSeparator;
            this.f108727d = byteSeparator;
            this.f108728e = bytePrefix;
            this.f108729f = byteSuffix;
            this.f108730g = i10 == Integer.MAX_VALUE && i11 == Integer.MAX_VALUE;
            this.f108731h = bytePrefix.length() == 0 && byteSuffix.length() == 0 && byteSeparator.length() <= 1;
            this.f108732i = HexFormatKt.c(groupSeparator) || HexFormatKt.c(byteSeparator) || HexFormatKt.c(bytePrefix) || HexFormatKt.c(byteSuffix);
        }

        @qd.l
        public final StringBuilder b(@qd.l StringBuilder sb2, @qd.l String indent) {
            Intrinsics.p(sb2, "sb");
            Intrinsics.p(indent, "indent");
            sb2.append(indent);
            sb2.append("bytesPerLine = ");
            sb2.append(this.f108724a);
            sb2.append(",");
            sb2.append('\n');
            sb2.append(indent);
            sb2.append("bytesPerGroup = ");
            sb2.append(this.f108725b);
            sb2.append(",");
            sb2.append('\n');
            sb2.append(indent);
            sb2.append("groupSeparator = \"");
            sb2.append(this.f108726c);
            sb2.append("\",");
            sb2.append('\n');
            sb2.append(indent);
            sb2.append("byteSeparator = \"");
            sb2.append(this.f108727d);
            sb2.append("\",");
            sb2.append('\n');
            sb2.append(indent);
            sb2.append("bytePrefix = \"");
            sb2.append(this.f108728e);
            sb2.append("\",");
            sb2.append('\n');
            sb2.append(indent);
            sb2.append("byteSuffix = \"");
            sb2.append(this.f108729f);
            sb2.append("\"");
            return sb2;
        }

        @qd.l
        public final String c() {
            return this.f108728e;
        }

        @qd.l
        public final String d() {
            return this.f108727d;
        }

        @qd.l
        public final String e() {
            return this.f108729f;
        }

        public final int f() {
            return this.f108725b;
        }

        public final int g() {
            return this.f108724a;
        }

        @qd.l
        public final String h() {
            return this.f108726c;
        }

        public final boolean i() {
            return this.f108732i;
        }

        public final boolean j() {
            return this.f108730g;
        }

        public final boolean k() {
            return this.f108731h;
        }

        @qd.l
        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("BytesHexFormat(\n");
            b(sb2, "    ");
            sb2.append('\n');
            sb2.append(")");
            return sb2.toString();
        }
    }

    /* JADX INFO: compiled from: HexFormat.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Lkotlin/text/HexFormat$Companion;", "", "<init>", "()V", "Lkotlin/text/HexFormat;", "Default", "Lkotlin/text/HexFormat;", "a", "()Lkotlin/text/HexFormat;", "UpperCase", "b", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @qd.l
        public final HexFormat a() {
            return HexFormat.f108714e;
        }

        @qd.l
        public final HexFormat b() {
            return HexFormat.f108715f;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: HexFormat.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u0000 \u00162\u00020\u0001:\u0002%&B)\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0011\u001a\u00060\rj\u0002`\u000e2\n\u0010\u000f\u001a\u00060\rj\u0002`\u000e2\u0006\u0010\u0010\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0014\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR \u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001b\u0010\u001dR\u001a\u0010!\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b \u0010\u001aR\u001a\u0010#\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0018\u001a\u0004\b\"\u0010\u001aR\u001a\u0010$\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u0017\u0010\u001a¨\u0006'"}, d2 = {"Lkotlin/text/HexFormat$NumberHexFormat;", "", "", "prefix", "suffix", "", "removeLeadingZeros", "", "minLength", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZI)V", "toString", "()Ljava/lang/String;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "sb", "indent", "b", "(Ljava/lang/StringBuilder;Ljava/lang/String;)Ljava/lang/StringBuilder;", "a", "Ljava/lang/String;", "f", "h", "c", "Z", "g", "()Z", "d", "I", "()I", "e", "()V", "i", "isDigitsOnly", "j", "isDigitsOnlyAndNoPadding", "ignoreCase", "Builder", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class NumberHexFormat {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @qd.l
        public static final Companion f108739h = new Companion(null);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @qd.l
        private static final NumberHexFormat f108740i = new NumberHexFormat("", "", false, 1);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final String f108741a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final String f108742b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f108743c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f108744d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f108745e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f108746f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final boolean f108747g;

        /* JADX INFO: compiled from: HexFormat.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006R*\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00078\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR*\u0010\u0012\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00078\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\t\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR\"\u0010\u001a\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R0\u0010 \u001a\u00020\u001b2\u0006\u0010\b\u001a\u00020\u001b8\u0006@FX\u0087\u000e¢\u0006\u0018\n\u0004\b\n\u0010\u001c\u0012\u0004\b\u0014\u0010\u0003\u001a\u0004\b\u000f\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lkotlin/text/HexFormat$NumberHexFormat$Builder;", "", "<init>", "()V", "Lkotlin/text/HexFormat$NumberHexFormat;", "a", "()Lkotlin/text/HexFormat$NumberHexFormat;", "", "value", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "h", "(Ljava/lang/String;)V", "prefix", "b", "f", "j", "suffix", "", "c", "Z", "e", "()Z", "i", "(Z)V", "removeLeadingZeros", "", "I", "()I", "g", "(I)V", "minLength", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nHexFormat.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HexFormat.kt\nkotlin/text/HexFormat$NumberHexFormat$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,845:1\n1#2:846\n*E\n"})
        public static final class Builder {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @qd.l
            private String f108748a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @qd.l
            private String f108749b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private boolean f108750c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f108751d;

            public Builder() {
                Companion companion = NumberHexFormat.f108739h;
                companion.getClass();
                this.f108748a = NumberHexFormat.f108740i.f();
                companion.getClass();
                this.f108749b = NumberHexFormat.f108740i.h();
                companion.getClass();
                this.f108750c = NumberHexFormat.f108740i.g();
                companion.getClass();
                this.f108751d = NumberHexFormat.f108740i.d();
            }

            @SinceKotlin(version = "2.0")
            public static /* synthetic */ void c() {
            }

            @qd.l
            public final NumberHexFormat a() {
                return new NumberHexFormat(this.f108748a, this.f108749b, this.f108750c, this.f108751d);
            }

            public final int b() {
                return this.f108751d;
            }

            @qd.l
            public final String d() {
                return this.f108748a;
            }

            public final boolean e() {
                return this.f108750c;
            }

            @qd.l
            public final String f() {
                return this.f108749b;
            }

            public final void g(int i10) {
                if (i10 <= 0) {
                    throw new IllegalArgumentException(android.support.v4.media.a.a("Non-positive values are prohibited for minLength, but was ", i10).toString());
                }
                this.f108751d = i10;
            }

            public final void h(@qd.l String value) {
                Intrinsics.p(value, "value");
                if (StringsKt__StringsKt.m3(value, '\n', false, 2, null) || StringsKt__StringsKt.m3(value, '\r', false, 2, null)) {
                    throw new IllegalArgumentException("LF and CR characters are prohibited in prefix, but was ".concat(value));
                }
                this.f108748a = value;
            }

            public final void i(boolean z10) {
                this.f108750c = z10;
            }

            public final void j(@qd.l String value) {
                Intrinsics.p(value, "value");
                if (StringsKt__StringsKt.m3(value, '\n', false, 2, null) || StringsKt__StringsKt.m3(value, '\r', false, 2, null)) {
                    throw new IllegalArgumentException("LF and CR characters are prohibited in suffix, but was ".concat(value));
                }
                this.f108749b = value;
            }
        }

        /* JADX INFO: compiled from: HexFormat.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lkotlin/text/HexFormat$NumberHexFormat$Companion;", "", "<init>", "()V", "Lkotlin/text/HexFormat$NumberHexFormat;", "Default", "Lkotlin/text/HexFormat$NumberHexFormat;", "a", "()Lkotlin/text/HexFormat$NumberHexFormat;", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @qd.l
            public final NumberHexFormat a() {
                return NumberHexFormat.f108740i;
            }

            private Companion() {
            }
        }

        public NumberHexFormat(@qd.l String prefix, @qd.l String suffix, boolean z10, int i10) {
            Intrinsics.p(prefix, "prefix");
            Intrinsics.p(suffix, "suffix");
            this.f108741a = prefix;
            this.f108742b = suffix;
            this.f108743c = z10;
            this.f108744d = i10;
            boolean z11 = prefix.length() == 0 && suffix.length() == 0;
            this.f108745e = z11;
            this.f108746f = z11 && i10 == 1;
            this.f108747g = HexFormatKt.c(prefix) || HexFormatKt.c(suffix);
        }

        @SinceKotlin(version = "2.0")
        public static /* synthetic */ void e() {
        }

        @qd.l
        public final StringBuilder b(@qd.l StringBuilder sb2, @qd.l String indent) {
            Intrinsics.p(sb2, "sb");
            Intrinsics.p(indent, "indent");
            sb2.append(indent);
            sb2.append("prefix = \"");
            sb2.append(this.f108741a);
            sb2.append("\",");
            sb2.append('\n');
            sb2.append(indent);
            sb2.append("suffix = \"");
            sb2.append(this.f108742b);
            sb2.append("\",");
            sb2.append('\n');
            sb2.append(indent);
            sb2.append("removeLeadingZeros = ");
            sb2.append(this.f108743c);
            sb2.append(',');
            sb2.append('\n');
            sb2.append(indent);
            sb2.append("minLength = ");
            sb2.append(this.f108744d);
            return sb2;
        }

        public final boolean c() {
            return this.f108747g;
        }

        public final int d() {
            return this.f108744d;
        }

        @qd.l
        public final String f() {
            return this.f108741a;
        }

        public final boolean g() {
            return this.f108743c;
        }

        @qd.l
        public final String h() {
            return this.f108742b;
        }

        public final boolean i() {
            return this.f108745e;
        }

        public final boolean j() {
            return this.f108746f;
        }

        @qd.l
        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("NumberHexFormat(\n");
            b(sb2, "    ");
            sb2.append('\n');
            sb2.append(")");
            return sb2.toString();
        }
    }

    static {
        BytesHexFormat.Companion companion = BytesHexFormat.f108722j;
        companion.getClass();
        BytesHexFormat bytesHexFormat = BytesHexFormat.f108723k;
        NumberHexFormat.Companion companion2 = NumberHexFormat.f108739h;
        companion2.getClass();
        f108714e = new HexFormat(false, bytesHexFormat, NumberHexFormat.f108740i);
        companion.getClass();
        BytesHexFormat bytesHexFormat2 = BytesHexFormat.f108723k;
        companion2.getClass();
        f108715f = new HexFormat(true, bytesHexFormat2, NumberHexFormat.f108740i);
    }

    public HexFormat(boolean z10, @qd.l BytesHexFormat bytes, @qd.l NumberHexFormat number) {
        Intrinsics.p(bytes, "bytes");
        Intrinsics.p(number, "number");
        this.f108716a = z10;
        this.f108717b = bytes;
        this.f108718c = number;
    }

    @qd.l
    public final BytesHexFormat c() {
        return this.f108717b;
    }

    @qd.l
    public final NumberHexFormat d() {
        return this.f108718c;
    }

    public final boolean e() {
        return this.f108716a;
    }

    @qd.l
    public String toString() {
        StringBuilder sbA = ob.a("HexFormat(\n    upperCase = ");
        sbA.append(this.f108716a);
        sbA.append(",\n    bytes = BytesHexFormat(\n");
        this.f108717b.b(sbA, "        ");
        sbA.append('\n');
        sbA.append("    ),");
        sbA.append('\n');
        sbA.append("    number = NumberHexFormat(");
        sbA.append('\n');
        this.f108718c.b(sbA, "        ");
        sbA.append('\n');
        sbA.append("    )");
        sbA.append('\n');
        sbA.append(")");
        return sbA.toString();
    }
}