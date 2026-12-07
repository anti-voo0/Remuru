package kotlin.text;

import androidx.camera.camera2.internal.o3;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.ExperimentalStdlibApi;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.ResultKt;
import kotlin.SinceKotlin;
import kotlin.Unit;
import kotlin.WasExperimental;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: Regex.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0012\u0018\u0000 \u001c2\u00060\u0001j\u0002`\u0002:\u0002DEB\u0011\b\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tB\u0019\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\fB\u001f\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\r¢\u0006\u0004\b\u0005\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u0018H\u0086\u0004¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u0018¢\u0006\u0004\b\u001c\u0010\u001bJ!\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u0014\u001a\u00020\u00182\b\b\u0002\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b \u0010!J%\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001f0\"2\u0006\u0010\u0014\u001a\u00020\u00182\b\b\u0002\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u0014\u001a\u00020\u0018¢\u0006\u0004\b%\u0010&J!\u0010(\u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u0014\u001a\u00020\u00182\u0006\u0010'\u001a\u00020\u001dH\u0007¢\u0006\u0004\b(\u0010!J\u001f\u0010)\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00182\u0006\u0010'\u001a\u00020\u001dH\u0007¢\u0006\u0004\b)\u0010*J\u001d\u0010,\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00182\u0006\u0010+\u001a\u00020\u0007¢\u0006\u0004\b,\u0010-J)\u00100\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00182\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00180.¢\u0006\u0004\b0\u00101J\u001d\u00102\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00182\u0006\u0010+\u001a\u00020\u0007¢\u0006\u0004\b2\u0010-J%\u00105\u001a\b\u0012\u0004\u0012\u00020\u0007042\u0006\u0010\u0014\u001a\u00020\u00182\b\b\u0002\u00103\u001a\u00020\u001d¢\u0006\u0004\b5\u00106J'\u00107\u001a\b\u0012\u0004\u0012\u00020\u00070\"2\u0006\u0010\u0014\u001a\u00020\u00182\b\b\u0002\u00103\u001a\u00020\u001dH\u0007¢\u0006\u0004\b7\u0010$J\u000f\u00108\u001a\u00020\u0007H\u0016¢\u0006\u0004\b8\u00109J\r\u0010:\u001a\u00020\u0003¢\u0006\u0004\b:\u0010;R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u001e\u0010@\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0011\u0010\b\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bA\u00109R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\r8F¢\u0006\u0006\u001a\u0004\bB\u0010C¨\u0006F"}, d2 = {"Lkotlin/text/Regex;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "Ljava/util/regex/Pattern;", "nativePattern", "<init>", "(Ljava/util/regex/Pattern;)V", "", "pattern", "(Ljava/lang/String;)V", "Lkotlin/text/RegexOption;", "option", "(Ljava/lang/String;Lkotlin/text/RegexOption;)V", "", "options", "(Ljava/lang/String;Ljava/util/Set;)V", "", "x", "()Ljava/lang/Object;", "Ljava/io/ObjectInputStream;", "input", "", "o", "(Ljava/io/ObjectInputStream;)V", "", "", "m", "(Ljava/lang/CharSequence;)Z", "c", "", "startIndex", "Lkotlin/text/MatchResult;", "d", "(Ljava/lang/CharSequence;I)Lkotlin/text/MatchResult;", "Lkotlin/sequences/Sequence;", "f", "(Ljava/lang/CharSequence;I)Lkotlin/sequences/Sequence;", "l", "(Ljava/lang/CharSequence;)Lkotlin/text/MatchResult;", "index", "k", "n", "(Ljava/lang/CharSequence;I)Z", "replacement", "p", "(Ljava/lang/CharSequence;Ljava/lang/String;)Ljava/lang/String;", "Lkotlin/Function1;", "transform", "q", "(Ljava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "r", "limit", "", "s", "(Ljava/lang/CharSequence;I)Ljava/util/List;", "u", "toString", "()Ljava/lang/String;", "w", "()Ljava/util/regex/Pattern;", "a", "Ljava/util/regex/Pattern;", "b", "Ljava/util/Set;", "_options", "j", "i", "()Ljava/util/Set;", "Serialized", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRegex.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Regex.kt\nkotlin/text/Regex\n+ 2 Regex.kt\nkotlin/text/RegexKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,404:1\n24#2,3:405\n1#3:408\n*S KotlinDebug\n*F\n+ 1 Regex.kt\nkotlin/text/Regex\n*L\n105#1:405,3\n*E\n"})
public final class Regex implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    public static final Companion f108761c = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Pattern f108762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private Set<? extends RegexOption> f108763b;

    /* JADX INFO: compiled from: Regex.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, d2 = {"Lkotlin/text/Regex$Companion;", "", "<init>", "()V", "", "flags", "b", "(I)I", "", "literal", "Lkotlin/text/Regex;", "e", "(Ljava/lang/String;)Lkotlin/text/Regex;", "c", "(Ljava/lang/String;)Ljava/lang/String;", "d", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int b(int i10) {
            return (i10 & 2) != 0 ? i10 | 64 : i10;
        }

        @qd.l
        public final String c(@qd.l String literal) {
            Intrinsics.p(literal, "literal");
            String strQuote = Pattern.quote(literal);
            Intrinsics.o(strQuote, "quote(...)");
            return strQuote;
        }

        @qd.l
        public final String d(@qd.l String literal) {
            Intrinsics.p(literal, "literal");
            String strQuoteReplacement = Matcher.quoteReplacement(literal);
            Intrinsics.o(strQuoteReplacement, "quoteReplacement(...)");
            return strQuoteReplacement;
        }

        @qd.l
        public final Regex e(@qd.l String literal) {
            Intrinsics.p(literal, "literal");
            return new Regex(literal, RegexOption.LITERAL);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Regex.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\n\b\u0002\u0018\u0000 \n2\u00060\u0001j\u0002`\u0002:\u0001\u0012B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0010\u001a\u0004\b\f\u0010\u0011¨\u0006\u0013"}, d2 = {"Lkotlin/text/Regex$Serialized;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "", "pattern", "", "flags", "<init>", "(Ljava/lang/String;I)V", "", "c", "()Ljava/lang/Object;", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "I", "()I", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Serialized implements Serializable {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        public static final Companion f108764c = new Companion(null);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f108765d = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final String f108766a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f108767b;

        /* JADX INFO: compiled from: Regex.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lkotlin/text/Regex$Serialized$Companion;", "", "<init>", "()V", "serialVersionUID", "", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }
        }

        public Serialized(@qd.l String pattern, int i10) {
            Intrinsics.p(pattern, "pattern");
            this.f108766a = pattern;
            this.f108767b = i10;
        }

        private final Object c() {
            Pattern patternCompile = Pattern.compile(this.f108766a, this.f108767b);
            Intrinsics.o(patternCompile, "compile(...)");
            return new Regex(patternCompile);
        }

        public final int a() {
            return this.f108767b;
        }

        @qd.l
        public final String b() {
            return this.f108766a;
        }
    }

    /* JADX INFO: compiled from: Regex.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class a extends FunctionReferenceImpl implements Function1<MatchResult, MatchResult> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f108768a = new a();

        a() {
            super(1, MatchResult.class, "next", "next()Lkotlin/text/MatchResult;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public final MatchResult invoke(MatchResult p02) {
            Intrinsics.p(p02, "p0");
            return p02.next();
        }
    }

    /* JADX INFO: compiled from: Regex.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlin/sequences/SequenceScope;", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "kotlin.text.Regex$splitToSequence$1", f = "Regex.kt", i = {0, 0, 1, 1, 1, 1, 2, 2, 2, 2}, l = {280, 288, 292}, m = "invokeSuspend", n = {"$this$sequence", "matcher", "$this$sequence", "matcher", "nextStart", "splitCount", "$this$sequence", "matcher", "nextStart", "splitCount"}, nl = {281, 289, 293}, s = {"L$0", "L$1", "L$0", "L$1", "I$0", "I$1", "L$0", "L$1", "I$0", "I$1"}, v = 2)
    static final class b extends RestrictedSuspendLambda implements Function2<SequenceScope<? super String>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f108769b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f108770c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f108771d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f108772e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private /* synthetic */ Object f108773f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ CharSequence f108775h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f108776i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(CharSequence charSequence, int i10, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f108775h = charSequence;
            this.f108776i = i10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = Regex.this.new b(this.f108775h, this.f108776i, continuation);
            bVar.f108773f = obj;
            return bVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:29:0x00a6, code lost:
        
            if (r0.a(r4, r11) != r1) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x00bc, code lost:
        
            if (r0.a(r12, r11) == r1) goto L35;
         */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0074  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0074 -> B:22:0x0075). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            int i10;
            Matcher matcher;
            int i11;
            String string;
            SequenceScope sequenceScope = (SequenceScope) this.f108773f;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i12 = this.f108772e;
            if (i12 == 0) {
                ResultKt.n(obj);
                Matcher matcher2 = Regex.this.f108762a.matcher(this.f108775h);
                if (this.f108776i != 1 && matcher2.find()) {
                    i10 = 0;
                    matcher = matcher2;
                    i11 = 0;
                    string = this.f108775h.subSequence(i10, matcher.start()).toString();
                    this.f108773f = sequenceScope;
                    this.f108769b = matcher;
                    this.f108770c = i10;
                    this.f108771d = i11;
                    this.f108772e = 2;
                    if (sequenceScope.a(string, this) != coroutineSingletons) {
                    }
                    return coroutineSingletons;
                }
                String string2 = this.f108775h.toString();
                this.f108773f = null;
                this.f108769b = null;
                this.f108772e = 1;
            } else if (i12 == 1) {
                ResultKt.n(obj);
            } else {
                if (i12 != 2) {
                    if (i12 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                    return Unit.f107790a;
                }
                int i13 = this.f108771d;
                matcher = (Matcher) this.f108769b;
                ResultKt.n(obj);
                int iEnd = matcher.end();
                int i14 = i13 + 1;
                if (i14 == this.f108776i - 1 && matcher.find()) {
                    i10 = iEnd;
                    i11 = i14;
                    string = this.f108775h.subSequence(i10, matcher.start()).toString();
                    this.f108773f = sequenceScope;
                    this.f108769b = matcher;
                    this.f108770c = i10;
                    this.f108771d = i11;
                    this.f108772e = 2;
                    if (sequenceScope.a(string, this) != coroutineSingletons) {
                        i13 = i11;
                        int iEnd2 = matcher.end();
                        int i142 = i13 + 1;
                        if (i142 == this.f108776i - 1) {
                        }
                        CharSequence charSequence = this.f108775h;
                        String string3 = charSequence.subSequence(iEnd2, charSequence.length()).toString();
                        this.f108773f = null;
                        this.f108769b = null;
                        this.f108770c = iEnd2;
                        this.f108771d = i142;
                        this.f108772e = 3;
                    }
                    return coroutineSingletons;
                }
                CharSequence charSequence2 = this.f108775h;
                String string32 = charSequence2.subSequence(iEnd2, charSequence2.length()).toString();
                this.f108773f = null;
                this.f108769b = null;
                this.f108770c = iEnd2;
                this.f108771d = i142;
                this.f108772e = 3;
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(SequenceScope<? super String> sequenceScope, Continuation<? super Unit> continuation) {
            return ((b) create(sequenceScope, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    @PublishedApi
    public Regex(@qd.l Pattern nativePattern) {
        Intrinsics.p(nativePattern, "nativePattern");
        this.f108762a = nativePattern;
    }

    public static MatchResult a(Regex regex, CharSequence charSequence, int i10) {
        return regex.d(charSequence, i10);
    }

    public static /* synthetic */ MatchResult e(Regex regex, CharSequence charSequence, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return regex.d(charSequence, i10);
    }

    public static /* synthetic */ Sequence g(Regex regex, CharSequence charSequence, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return regex.f(charSequence, i10);
    }

    private static final MatchResult h(Regex regex, CharSequence charSequence, int i10) {
        return regex.d(charSequence, i10);
    }

    private final void o(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    public static /* synthetic */ List t(Regex regex, CharSequence charSequence, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return regex.s(charSequence, i10);
    }

    public static /* synthetic */ Sequence v(Regex regex, CharSequence charSequence, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return regex.u(charSequence, i10);
    }

    private final Object x() {
        String strPattern = this.f108762a.pattern();
        Intrinsics.o(strPattern, "pattern(...)");
        return new Serialized(strPattern, this.f108762a.flags());
    }

    public final boolean c(@qd.l CharSequence input) {
        Intrinsics.p(input, "input");
        return this.f108762a.matcher(input).find();
    }

    @qd.m
    public final MatchResult d(@qd.l CharSequence input, int i10) {
        Intrinsics.p(input, "input");
        Matcher matcher = this.f108762a.matcher(input);
        Intrinsics.o(matcher, "matcher(...)");
        return RegexKt.f(matcher, i10, input);
    }

    @qd.l
    public final Sequence<MatchResult> f(@qd.l final CharSequence input, final int i10) {
        Intrinsics.p(input, "input");
        if (i10 >= 0 && i10 <= input.length()) {
            return SequencesKt.v(new Function0() { // from class: kotlin.text.g
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Regex.a(this.f108828a, input, i10);
                }
            }, a.f108768a);
        }
        StringBuilder sbA = o3.a("Start index out of bounds: ", i10, ", input length: ");
        sbA.append(input.length());
        throw new IndexOutOfBoundsException(sbA.toString());
    }

    @qd.l
    public final Set<RegexOption> i() {
        Set set = this.f108763b;
        if (set != null) {
            return set;
        }
        final int iFlags = this.f108762a.flags();
        EnumSet enumSetAllOf = EnumSet.allOf(RegexOption.class);
        Intrinsics.m(enumSetAllOf);
        CollectionsKt.S0(enumSetAllOf, new Function1<RegexOption, Boolean>() { // from class: kotlin.text.Regex$special$$inlined$fromInt$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(RegexOption regexOption) {
                RegexOption regexOption2 = regexOption;
                return Boolean.valueOf((iFlags & regexOption2.a()) == regexOption2.getValue());
            }
        });
        Set<RegexOption> setUnmodifiableSet = Collections.unmodifiableSet(enumSetAllOf);
        Intrinsics.o(setUnmodifiableSet, "unmodifiableSet(...)");
        this.f108763b = setUnmodifiableSet;
        return setUnmodifiableSet;
    }

    @qd.l
    public final String j() {
        String strPattern = this.f108762a.pattern();
        Intrinsics.o(strPattern, "pattern(...)");
        return strPattern;
    }

    @qd.m
    @SinceKotlin(version = "1.7")
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    public final MatchResult k(@qd.l CharSequence input, int i10) {
        Intrinsics.p(input, "input");
        Matcher matcherRegion = this.f108762a.matcher(input).useAnchoringBounds(false).useTransparentBounds(true).region(i10, input.length());
        if (matcherRegion.lookingAt()) {
            return new MatcherMatchResult(matcherRegion, input);
        }
        return null;
    }

    @qd.m
    public final MatchResult l(@qd.l CharSequence input) {
        Intrinsics.p(input, "input");
        Matcher matcher = this.f108762a.matcher(input);
        Intrinsics.o(matcher, "matcher(...)");
        return RegexKt.h(matcher, input);
    }

    public final boolean m(@qd.l CharSequence input) {
        Intrinsics.p(input, "input");
        return this.f108762a.matcher(input).matches();
    }

    @SinceKotlin(version = "1.7")
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    public final boolean n(@qd.l CharSequence input, int i10) {
        Intrinsics.p(input, "input");
        return this.f108762a.matcher(input).useAnchoringBounds(false).useTransparentBounds(true).region(i10, input.length()).lookingAt();
    }

    @qd.l
    public final String p(@qd.l CharSequence input, @qd.l String replacement) {
        Intrinsics.p(input, "input");
        Intrinsics.p(replacement, "replacement");
        String strReplaceAll = this.f108762a.matcher(input).replaceAll(replacement);
        Intrinsics.o(strReplaceAll, "replaceAll(...)");
        return strReplaceAll;
    }

    @qd.l
    public final String q(@qd.l CharSequence input, @qd.l Function1<? super MatchResult, ? extends CharSequence> transform) {
        Intrinsics.p(input, "input");
        Intrinsics.p(transform, "transform");
        int iA = 0;
        MatchResult matchResultD = d(input, 0);
        if (matchResultD == null) {
            return input.toString();
        }
        int length = input.length();
        StringBuilder sb2 = new StringBuilder(length);
        do {
            MatcherMatchResult matcherMatchResult = (MatcherMatchResult) matchResultD;
            sb2.append(input, iA, matcherMatchResult.d().B().intValue());
            sb2.append(transform.invoke(matchResultD));
            iA = kotlin.collections.p.a(matcherMatchResult.d(), 1);
            matchResultD = matcherMatchResult.next();
            if (iA >= length) {
                break;
            }
        } while (matchResultD != null);
        if (iA < length) {
            sb2.append(input, iA, length);
        }
        String string = sb2.toString();
        Intrinsics.o(string, "toString(...)");
        return string;
    }

    @qd.l
    public final String r(@qd.l CharSequence input, @qd.l String replacement) {
        Intrinsics.p(input, "input");
        Intrinsics.p(replacement, "replacement");
        String strReplaceFirst = this.f108762a.matcher(input).replaceFirst(replacement);
        Intrinsics.o(strReplaceFirst, "replaceFirst(...)");
        return strReplaceFirst;
    }

    @qd.l
    public final List<String> s(@qd.l CharSequence input, int i10) {
        Intrinsics.p(input, "input");
        StringsKt__StringsKt.h5(i10);
        Matcher matcher = this.f108762a.matcher(input);
        if (i10 == 1 || !matcher.find()) {
            return CollectionsKt.l(input.toString());
        }
        int i11 = 10;
        if (i10 > 0 && i10 <= 10) {
            i11 = i10;
        }
        ArrayList arrayList = new ArrayList(i11);
        int i12 = i10 - 1;
        int iEnd = 0;
        do {
            arrayList.add(input.subSequence(iEnd, matcher.start()).toString());
            iEnd = matcher.end();
            if (i12 >= 0 && arrayList.size() == i12) {
                break;
            }
        } while (matcher.find());
        arrayList.add(input.subSequence(iEnd, input.length()).toString());
        return arrayList;
    }

    @qd.l
    public String toString() {
        String string = this.f108762a.toString();
        Intrinsics.o(string, "toString(...)");
        return string;
    }

    @SinceKotlin(version = "1.6")
    @qd.l
    public final Sequence<String> u(@qd.l CharSequence input, int i10) {
        Intrinsics.p(input, "input");
        StringsKt__StringsKt.h5(i10);
        return SequencesKt.b(new b(input, i10, null));
    }

    @qd.l
    public final Pattern w() {
        return this.f108762a;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Regex(@qd.l String pattern) {
        Intrinsics.p(pattern, "pattern");
        Pattern patternCompile = Pattern.compile(pattern);
        Intrinsics.o(patternCompile, "compile(...)");
        this(patternCompile);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Regex(@qd.l String pattern, @qd.l RegexOption option) {
        Intrinsics.p(pattern, "pattern");
        Intrinsics.p(option, "option");
        Pattern patternCompile = Pattern.compile(pattern, f108761c.b(option.getValue()));
        Intrinsics.o(patternCompile, "compile(...)");
        this(patternCompile);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Regex(@qd.l String pattern, @qd.l Set<? extends RegexOption> options) {
        Intrinsics.p(pattern, "pattern");
        Intrinsics.p(options, "options");
        Pattern patternCompile = Pattern.compile(pattern, f108761c.b(RegexKt.k(options)));
        Intrinsics.o(patternCompile, "compile(...)");
        this(patternCompile);
    }
}