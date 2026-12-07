package androidx.navigation;

import android.content.Context;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import androidx.annotation.c1;
import androidx.collection.s3;
import androidx.navigation.g;
import androidx.navigation.q1;
import d3.a;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: NavDestination.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u000b\b\u0016\u0018\u0000 \u0081\u00012\u00020\u0001:\u0003RBVB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0002¢\u0006\u0004\b\u001a\u0010\u0005J\u0015\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\u001f\u001a\u00020\u0002H\u0007¢\u0006\u0004\b!\u0010\"J\u0019\u0010$\u001a\u0004\u0018\u00010 2\u0006\u0010#\u001a\u00020\u0015H\u0017¢\u0006\u0004\b$\u0010%J\u001b\u0010(\u001a\u00020'2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b(\u0010)J'\u0010-\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u00022\u000e\u0010,\u001a\n\u0018\u00010*j\u0004\u0018\u0001`+H\u0007¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0012H\u0017¢\u0006\u0004\b/\u00100J\u0019\u00104\u001a\u0004\u0018\u0001032\b\b\u0001\u00102\u001a\u000201¢\u0006\u0004\b4\u00105J!\u00108\u001a\u00020\r2\b\b\u0001\u00106\u001a\u0002012\b\b\u0001\u00107\u001a\u000201¢\u0006\u0004\b8\u00109J\u001f\u0010;\u001a\u00020\r2\b\b\u0001\u00106\u001a\u0002012\u0006\u0010:\u001a\u000203¢\u0006\u0004\b;\u0010<J\u0017\u0010=\u001a\u00020\r2\b\b\u0001\u00106\u001a\u000201¢\u0006\u0004\b=\u0010>J\u001d\u0010B\u001a\u00020\r2\u0006\u0010?\u001a\u00020\u00022\u0006\u0010A\u001a\u00020@¢\u0006\u0004\bB\u0010CJ\u0015\u0010D\u001a\u00020\r2\u0006\u0010?\u001a\u00020\u0002¢\u0006\u0004\bD\u0010\u0005J'\u0010F\u001a\n\u0018\u00010*j\u0004\u0018\u0001`+2\u000e\u0010E\u001a\n\u0018\u00010*j\u0004\u0018\u0001`+H\u0007¢\u0006\u0004\bF\u0010GJ'\u0010I\u001a\u0004\u0018\u00010\u00022\u0006\u0010\n\u001a\u00020\t2\u000e\u0010H\u001a\n\u0018\u00010*j\u0004\u0018\u0001`+¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020\u0002H\u0016¢\u0006\u0004\bK\u0010LJ\u001a\u0010N\u001a\u00020\u00122\b\u0010M\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u000201H\u0016¢\u0006\u0004\bP\u0010QR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010LR\u0014\u0010X\u001a\u00020U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR.\u0010`\u001a\u0004\u0018\u00010Y2\b\u0010Z\u001a\u0004\u0018\u00010Y8\u0006@GX\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R$\u0010h\u001a\u0004\u0018\u00010a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\u001a\u0010k\u001a\b\u0012\u0004\u0012\u0002030i8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010jR/\u0010q\u001a\u0004\u0018\u00010\u00022\b\u0010l\u001a\u0004\u0018\u00010\u00028B@BX\u0082\u008e\u0002¢\u0006\u0012\u001a\u0004\bm\u0010L\"\u0004\bn\u0010\u0005*\u0004\bo\u0010pR!\u0010v\u001a\b\u0012\u0004\u0012\u00020\u001b0r8BX\u0082\u0084\u0002¢\u0006\f\u001a\u0004\bs\u0010t*\u0004\bu\u0010pR\u001d\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020@0w8F¢\u0006\u0006\u001a\u0004\bx\u0010yR&\u00102\u001a\u0002012\b\b\u0001\u0010Z\u001a\u0002018G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bz\u0010Q\"\u0004\b{\u0010>R/\u0010\u001f\u001a\u0004\u0018\u00010\u00022\b\u0010l\u001a\u0004\u0018\u00010\u00028F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\b|\u0010L\"\u0004\b}\u0010\u0005*\u0004\b~\u0010pR\u0015\u0010\u0080\u0001\u001a\u00020\u00028WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u007f\u0010L¨\u0006\u0082\u0001"}, d2 = {"Landroidx/navigation/a2;", "", "", "navigatorName", "<init>", "(Ljava/lang/String;)V", "Landroidx/navigation/t3;", "navigator", "(Landroidx/navigation/t3;)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "e0", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/net/Uri;", "deepLink", "", "S", "(Landroid/net/Uri;)Z", "Landroidx/navigation/y1;", "deepLinkRequest", "U", "(Landroidx/navigation/y1;)Z", "uriPattern", "i", "Landroidx/navigation/q1;", "navDeepLink", "e", "(Landroidx/navigation/q1;)V", "route", "Landroidx/navigation/a2$c;", "c0", "(Ljava/lang/String;)Landroidx/navigation/a2$c;", "navDeepLinkRequest", "a0", "(Landroidx/navigation/y1;)Landroidx/navigation/a2$c;", "previousDestination", "", "m", "(Landroidx/navigation/a2;)[I", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "arguments", "Y", "(Ljava/lang/String;Landroid/os/Bundle;)Z", "u0", "()Z", "", "id", "Landroidx/navigation/f0;", "q", "(I)Landroidx/navigation/f0;", "actionId", "destId", "j0", "(II)V", "action", "l0", "(ILandroidx/navigation/f0;)V", "m0", "(I)V", "argumentName", "Landroidx/navigation/k0;", "argument", "c", "(Ljava/lang/String;Landroidx/navigation/k0;)V", "n0", "args", "j", "(Landroid/os/Bundle;)Landroid/os/Bundle;", "bundle", "o", "(Landroid/content/Context;Landroid/os/Bundle;)Ljava/lang/String;", "toString", "()Ljava/lang/String;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "a", "Ljava/lang/String;", "J", "Landroidx/navigation/internal/c0;", "b", "Landroidx/navigation/internal/c0;", "impl", "Landroidx/navigation/g2;", "value", "Landroidx/navigation/g2;", "M", "()Landroidx/navigation/g2;", "r0", "(Landroidx/navigation/g2;)V", "parent", "", "d", "Ljava/lang/CharSequence;", "I", "()Ljava/lang/CharSequence;", "q0", "(Ljava/lang/CharSequence;)V", "label", "Landroidx/collection/q3;", "Landroidx/collection/q3;", "actions", "<set-?>", "F", "p0", "getIdName$delegate", "(Landroidx/navigation/a2;)Ljava/lang/Object;", "idName", "", "t", "()Ljava/util/List;", "getDeepLinks$delegate", "deepLinks", "", "s", "()Ljava/util/Map;", "E", "o0", "O", "s0", "getRoute$delegate", "x", "displayName", "f", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavDestination.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavDestination.android.kt\nandroidx/navigation/NavDestination\n+ 2 TypedArray.kt\nandroidx/core/content/res/TypedArrayKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n+ 6 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 7 Iterators.kt\nkotlin/collections/CollectionsKt__IteratorsKt\n*L\n1#1,515:1\n233#2,3:516\n1557#3:519\n1628#3,3:520\n1863#3,2:529\n1863#3,2:534\n1#4:523\n90#5:524\n90#5:532\n1228#6,2:525\n1228#6,2:527\n32#7:531\n33#7:533\n*S KotlinDebug\n*F\n+ 1 NavDestination.android.kt\nandroidx/navigation/NavDestination\n*L\n138#1:516,3\n224#1:519\n224#1:520,3\n402#1:529,2\n412#1:534,2\n331#1:524\n410#1:532\n383#1:525,2\n387#1:527,2\n407#1:531\n407#1:533\n*E\n"})
public class a2 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    public static final b f58648f = new b();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final Map<String, Class<?>> f58649g = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final String f58650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.navigation.internal.c0 f58651b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private g2 f58652c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private CharSequence f58653d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final androidx.collection.q3<f0> f58654e;

    /* JADX INFO: compiled from: NavDestination.android.kt */
    @Target({ElementType.TYPE, ElementType.ANNOTATION_TYPE})
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0015\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0006¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/navigation/a2$a;", "", "Lkotlin/reflect/KClass;", "value", "<init>", "(Lkotlin/reflect/KClass;)V", "()Ljava/lang/Class;", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @kotlin.annotation.Target(allowedTargets = {AnnotationTarget.ANNOTATION_CLASS, AnnotationTarget.CLASS})
    @Retention(RetentionPolicy.CLASS)
    @kotlin.annotation.Retention(AnnotationRetention.BINARY)
    public @interface a {
        Class<?> value();
    }

    /* JADX INFO: compiled from: NavDestination.android.kt */
    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\u000b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u00000\t\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0010\u0010\n\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u00000\tH\u0005¢\u0006\u0004\b\u000b\u0010\fJA\u0010\r\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u00000\t\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0010\u0010\n\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u00000\tH\u0007¢\u0006\u0004\b\r\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J \u0010\u0019\u001a\u00020\u0018\"\n\b\u0000\u0010\u0016\u0018\u0001*\u00020\u0001*\u00020\u0017H\u0087\b¢\u0006\u0004\b\u0019\u0010\u001aJ+\u0010\u001c\u001a\u00020\u0018\"\b\b\u0000\u0010\u0016*\u00020\u0001*\u00020\u00172\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u001bH\u0007¢\u0006\u0004\b\u001c\u0010\u001dR$\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00170\u001e*\u00020\u00178FX\u0087\u0004¢\u0006\f\u0012\u0004\b!\u0010\"\u001a\u0004\b\u001f\u0010 R$\u0010%\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006'"}, d2 = {"Landroidx/navigation/a2$b;", "", "<init>", "()V", "C", "Landroid/content/Context;", "context", "", "name", "Ljava/lang/Class;", "expectedClassType", "i", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Class;", "j", "Landroidx/navigation/internal/h;", "", "id", "d", "(Landroidx/navigation/internal/h;I)Ljava/lang/String;", "route", "c", "(Ljava/lang/String;)Ljava/lang/String;", "T", "Landroidx/navigation/a2;", "", "g", "(Landroidx/navigation/a2;)Z", "Lkotlin/reflect/KClass;", "h", "(Landroidx/navigation/a2;Lkotlin/reflect/KClass;)Z", "Lkotlin/sequences/Sequence;", "e", "(Landroidx/navigation/a2;)Lkotlin/sequences/Sequence;", "f", "(Landroidx/navigation/a2;)V", "hierarchy", "", "classes", "Ljava/util/Map;", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final a2 b(a2 it) {
            Intrinsics.p(it, "it");
            return it.M();
        }

        @JvmStatic
        public static /* synthetic */ void f(a2 a2Var) {
        }

        @qd.l
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        public final String c(@qd.m String str) {
            return str != null ? "android-app://androidx.navigation/".concat(str) : "";
        }

        @JvmStatic
        @qd.l
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        public final String d(@qd.l androidx.navigation.internal.h context, int i10) {
            Intrinsics.p(context, "context");
            return i10 <= 16777215 ? String.valueOf(i10) : context.c(i10);
        }

        @qd.l
        public final Sequence<a2> e(@qd.l a2 a2Var) {
            Intrinsics.p(a2Var, "<this>");
            return SequencesKt.t(a2Var, new b2());
        }

        @JvmStatic
        public final <T> boolean g(a2 a2Var) {
            Intrinsics.p(a2Var, "<this>");
            Intrinsics.P();
            throw null;
        }

        @JvmStatic
        public final <T> boolean h(@qd.l a2 a2Var, @qd.l KClass<T> route) {
            Intrinsics.p(a2Var, "<this>");
            Intrinsics.p(route, "route");
            return androidx.navigation.serialization.p.k(kotlinx.serialization.k0.i(route)) == a2Var.E();
        }

        @JvmStatic
        @qd.l
        protected final <C> Class<? extends C> i(@qd.l Context context, @qd.l String name, @qd.l Class<? extends C> expectedClassType) {
            String str;
            Intrinsics.p(context, "context");
            Intrinsics.p(name, "name");
            Intrinsics.p(expectedClassType, "expectedClassType");
            if (name.charAt(0) == '.') {
                str = context.getPackageName() + name;
            } else {
                str = name;
            }
            Class<? extends C> cls = (Class) a2.f58649g.get(str);
            if (cls == null) {
                try {
                    cls = (Class<? extends C>) Class.forName(str, true, context.getClassLoader());
                    a2.f58649g.put(name, cls);
                } catch (ClassNotFoundException e10) {
                    throw new IllegalArgumentException(e10);
                }
            }
            Intrinsics.m(cls);
            if (expectedClassType.isAssignableFrom(cls)) {
                return cls;
            }
            throw new IllegalArgumentException((str + " must be a subclass of " + expectedClassType).toString());
        }

        @JvmStatic
        @qd.l
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        public final <C> Class<? extends C> j(@qd.l Context context, @qd.l String name, @qd.l Class<? extends C> expectedClassType) {
            Intrinsics.p(context, "context");
            Intrinsics.p(name, "name");
            Intrinsics.p(expectedClassType, "expectedClassType");
            return a2.h0(context, name, expectedClassType);
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: NavDestination.android.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0016\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0013\u001a\u00020\u00072\u000e\u0010\u0012\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u0005¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001f\u0010\u0006\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001cR\u0014\u0010\u000b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001c¨\u0006\u001f"}, d2 = {"Landroidx/navigation/a2$c;", "", "Landroidx/navigation/a2;", "destination", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "matchingArgs", "", "isExactDeepLink", "", "matchingPathSegments", "hasMatchingAction", "mimeTypeMatchLevel", "<init>", "(Landroidx/navigation/a2;Landroid/os/Bundle;ZIZI)V", "other", "a", "(Landroidx/navigation/a2$c;)I", "arguments", "d", "(Landroid/os/Bundle;)Z", "Landroidx/navigation/a2;", "b", "()Landroidx/navigation/a2;", "Landroid/os/Bundle;", "c", "()Landroid/os/Bundle;", "Z", "I", "e", "f", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @SourceDebugExtension({"SMAP\nNavDestination.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavDestination.android.kt\nandroidx/navigation/NavDestination$DeepLinkMatch\n+ 2 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,515:1\n90#2:516\n90#2:518\n1863#3:517\n1864#3:519\n*S KotlinDebug\n*F\n+ 1 NavDestination.android.kt\nandroidx/navigation/NavDestination$DeepLinkMatch\n*L\n80#1:516\n100#1:518\n98#1:517\n98#1:519\n*E\n"})
    public static final class c implements Comparable<c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final a2 f58655a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.m
        private final Bundle f58656b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f58657c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f58658d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f58659e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f58660f;

        public c(@qd.l a2 destination, @qd.m Bundle bundle, boolean z10, int i10, boolean z11, int i11) {
            Intrinsics.p(destination, "destination");
            this.f58655a = destination;
            this.f58656b = bundle;
            this.f58657c = z10;
            this.f58658d = i10;
            this.f58659e = z11;
            this.f58660f = i11;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(@qd.l c other) {
            Intrinsics.p(other, "other");
            boolean z10 = this.f58657c;
            if (z10 && !other.f58657c) {
                return 1;
            }
            if (!z10 && other.f58657c) {
                return -1;
            }
            int i10 = this.f58658d - other.f58658d;
            if (i10 > 0) {
                return 1;
            }
            if (i10 < 0) {
                return -1;
            }
            Bundle source = this.f58656b;
            if (source != null && other.f58656b == null) {
                return 1;
            }
            if (source == null && other.f58656b != null) {
                return -1;
            }
            if (source != null) {
                Intrinsics.p(source, "source");
                int size = source.size();
                Bundle bundle = other.f58656b;
                Intrinsics.m(bundle);
                int size2 = size - bundle.size();
                if (size2 > 0) {
                    return 1;
                }
                if (size2 < 0) {
                    return -1;
                }
            }
            boolean z11 = this.f58659e;
            if (z11 && !other.f58659e) {
                return 1;
            }
            if (z11 || !other.f58659e) {
                return this.f58660f - other.f58660f;
            }
            return -1;
        }

        @qd.l
        public final a2 b() {
            return this.f58655a;
        }

        @qd.m
        public final Bundle c() {
            return this.f58656b;
        }

        public final boolean d(@qd.m Bundle bundle) {
            Bundle bundle2;
            if (bundle == null || (bundle2 = this.f58656b) == null) {
                return false;
            }
            Set<String> setKeySet = bundle2.keySet();
            Intrinsics.o(setKeySet, "keySet(...)");
            for (String str : setKeySet) {
                Intrinsics.m(str);
                if (!bundle.containsKey(str)) {
                    return false;
                }
                k0 k0Var = this.f58655a.s().get(str);
                g3<Object> g3VarB = k0Var != null ? k0Var.b() : null;
                Object objB = g3VarB != null ? g3VarB.b(this.f58656b, str) : null;
                Object objB2 = g3VarB != null ? g3VarB.b(bundle, str) : null;
                if (g3VarB != null && !g3VarB.m(objB, objB2)) {
                    return false;
                }
            }
            return true;
        }
    }

    public a2(@qd.l String navigatorName) {
        Intrinsics.p(navigatorName, "navigatorName");
        this.f58650a = navigatorName;
        this.f58651b = new androidx.navigation.internal.c0(this);
        this.f58654e = new androidx.collection.q3<>(0, 1, null);
    }

    @qd.l
    public static final Sequence<a2> B(@qd.l a2 a2Var) {
        return f58648f.e(a2Var);
    }

    private final String F() {
        return this.f58651b.o();
    }

    private static Object G(a2 a2Var) {
        return Reflection.j(new MutablePropertyReference0Impl(a2Var.f58651b, androidx.navigation.internal.c0.class, "idName", "getIdName$navigation_common_release()Ljava/lang/String;", 0));
    }

    private static Object Q(a2 a2Var) {
        return Reflection.j(new MutablePropertyReference0Impl(a2Var.f58651b, androidx.navigation.internal.c0.class, "route", "getRoute$navigation_common_release()Ljava/lang/String;", 0));
    }

    @JvmStatic
    public static final <T> boolean X(@qd.l a2 a2Var, @qd.l KClass<T> kClass) {
        return f58648f.h(a2Var, kClass);
    }

    @JvmStatic
    @qd.l
    protected static final <C> Class<? extends C> h0(@qd.l Context context, @qd.l String str, @qd.l Class<? extends C> cls) {
        return f58648f.i(context, str, cls);
    }

    @JvmStatic
    @qd.l
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public static final <C> Class<? extends C> i0(@qd.l Context context, @qd.l String str, @qd.l Class<? extends C> cls) {
        return f58648f.j(context, str, cls);
    }

    public static /* synthetic */ int[] n(a2 a2Var, a2 a2Var2, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: buildDeepLinkIds");
        }
        if ((i10 & 1) != 0) {
            a2Var2 = null;
        }
        return a2Var.m(a2Var2);
    }

    private final void p0(String str) {
        this.f58651b.y(str);
    }

    private final List<q1> t() {
        return this.f58651b.l();
    }

    private static Object w(a2 a2Var) {
        return Reflection.t(new PropertyReference0Impl(a2Var.f58651b, androidx.navigation.internal.c0.class, "deepLinks", "getDeepLinks$navigation_common_release()Ljava/util/List;", 0));
    }

    @JvmStatic
    @qd.l
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public static final String z(@qd.l androidx.navigation.internal.h hVar, int i10) {
        return f58648f.d(hVar, i10);
    }

    @androidx.annotation.d0
    public final int E() {
        return this.f58651b.n();
    }

    @qd.m
    public final CharSequence I() {
        return this.f58653d;
    }

    @qd.l
    public final String J() {
        return this.f58650a;
    }

    @qd.m
    public final g2 M() {
        return this.f58652c;
    }

    @qd.m
    public final String O() {
        return this.f58651b.p();
    }

    public boolean S(@qd.l Uri deepLink) {
        Intrinsics.p(deepLink, "deepLink");
        return U(new y1(deepLink, null, null));
    }

    public boolean U(@qd.l y1 deepLinkRequest) {
        Intrinsics.p(deepLinkRequest, "deepLinkRequest");
        return a0(deepLinkRequest) != null;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final boolean Y(@qd.l String route, @qd.m Bundle bundle) {
        Intrinsics.p(route, "route");
        return this.f58651b.s(route, bundle);
    }

    @qd.m
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public c a0(@qd.l y1 navDeepLinkRequest) {
        Intrinsics.p(navDeepLinkRequest, "navDeepLinkRequest");
        return this.f58651b.t(navDeepLinkRequest);
    }

    public final void c(@qd.l String argumentName, @qd.l k0 argument) {
        Intrinsics.p(argumentName, "argumentName");
        Intrinsics.p(argument, "argument");
        this.f58651b.g(argumentName, argument);
    }

    @qd.m
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final c c0(@qd.l String route) {
        Intrinsics.p(route, "route");
        return this.f58651b.u(route);
    }

    public final void e(@qd.l q1 navDeepLink) {
        Intrinsics.p(navDeepLink, "navDeepLink");
        this.f58651b.i(navDeepLink);
    }

    @androidx.annotation.i
    public void e0(@qd.l Context context, @qd.l AttributeSet attrs) {
        Intrinsics.p(context, "context");
        Intrinsics.p(attrs, "attrs");
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attrs, a.b.f96412y);
        Intrinsics.o(typedArrayObtainAttributes, "obtainAttributes(...)");
        s0(typedArrayObtainAttributes.getString(a.b.B));
        if (typedArrayObtainAttributes.hasValue(a.b.A)) {
            o0(typedArrayObtainAttributes.getResourceId(a.b.A, 0));
            p0(f58648f.d(new androidx.navigation.internal.h(context), this.f58651b.n()));
        }
        this.f58653d = typedArrayObtainAttributes.getText(a.b.f96413z);
        Unit unit = Unit.f107790a;
        typedArrayObtainAttributes.recycle();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b4 A[EDGE_INSN: B:31:0x00b4->B:32:0x00b5 BREAK  A[LOOP:1: B:23:0x0081->B:47:?]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(@qd.m Object obj) {
        boolean z10;
        boolean z11;
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof a2)) {
            a2 a2Var = (a2) obj;
            boolean zG = Intrinsics.g(this.f58651b.l(), a2Var.f58651b.l());
            if (this.f58654e.x() == a2Var.f58654e.x()) {
                Iterator it = SequencesKt.j(androidx.collection.s3.g(this.f58654e)).iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    if (!Intrinsics.g(this.f58654e.g(iIntValue), a2Var.f58654e.g(iIntValue))) {
                        z10 = false;
                        break;
                    }
                }
                z10 = true;
                if (s().size() != a2Var.s().size()) {
                    for (Map.Entry entry : (CollectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1) MapsKt.T0(s())) {
                        if (!a2Var.s().containsKey(entry.getKey()) || !Intrinsics.g(a2Var.s().get(entry.getKey()), entry.getValue())) {
                            z11 = false;
                            break;
                        }
                    }
                    z11 = true;
                    if (this.f58651b.n() != a2Var.f58651b.n() && Intrinsics.g(this.f58651b.p(), a2Var.f58651b.p()) && zG && z10 && z11) {
                        return true;
                    }
                } else {
                    z11 = false;
                    if (this.f58651b.n() != a2Var.f58651b.n()) {
                    }
                }
            } else {
                z10 = false;
                if (s().size() != a2Var.s().size()) {
                }
            }
        }
        return false;
    }

    public int hashCode() {
        int iN = this.f58651b.n() * 31;
        String strP = this.f58651b.p();
        int iHashCode = iN + (strP != null ? strP.hashCode() : 0);
        for (q1 q1Var : this.f58651b.l()) {
            int i10 = iHashCode * 31;
            String strG = q1Var.G();
            int iHashCode2 = (i10 + (strG != null ? strG.hashCode() : 0)) * 31;
            String strP2 = q1Var.p();
            int iHashCode3 = (iHashCode2 + (strP2 != null ? strP2.hashCode() : 0)) * 31;
            String strB = q1Var.B();
            iHashCode = iHashCode3 + (strB != null ? strB.hashCode() : 0);
        }
        Iterator itK = androidx.collection.s3.k(this.f58654e);
        while (true) {
            s3.b bVar = (s3.b) itK;
            if (!bVar.hasNext()) {
                break;
            }
            f0 f0Var = (f0) bVar.next();
            int iB = (f0Var.b() + (iHashCode * 31)) * 31;
            y2 y2VarC = f0Var.c();
            int iHashCode4 = iB + (y2VarC != null ? y2VarC.hashCode() : 0);
            Bundle bundleA = f0Var.a();
            iHashCode = bundleA != null ? androidx.savedstate.f.e(bundleA) + (iHashCode4 * 31) : iHashCode4;
        }
        for (String str : s().keySet()) {
            int iA = androidx.compose.foundation.text.modifiers.k0.a(str, iHashCode * 31, 31);
            k0 k0Var = s().get(str);
            iHashCode = iA + (k0Var != null ? k0Var.hashCode() : 0);
        }
        return iHashCode;
    }

    public final void i(@qd.l String uriPattern) {
        Intrinsics.p(uriPattern, "uriPattern");
        q1.a aVar = new q1.a();
        aVar.g(uriPattern);
        e(aVar.a());
    }

    @qd.m
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final Bundle j(@qd.m Bundle bundle) {
        return this.f58651b.j(bundle);
    }

    public final void j0(@androidx.annotation.d0 int i10, @androidx.annotation.d0 int i11) {
        l0(i10, new f0(i11, null, null, 6, null));
    }

    @JvmOverloads
    @qd.l
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final int[] l() {
        return n(this, null, 1, null);
    }

    public final void l0(@androidx.annotation.d0 int i10, @qd.l f0 action) {
        Intrinsics.p(action, "action");
        if (u0()) {
            if (i10 == 0) {
                throw new IllegalArgumentException("Cannot have an action with actionId 0");
            }
            this.f58654e.n(i10, action);
        } else {
            throw new UnsupportedOperationException("Cannot add action " + i10 + " to " + this + " as it does not support actions, indicating that it is a terminal destination in your navigation graph and will never trigger actions.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    @JvmOverloads
    @qd.l
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int[] m(@qd.m a2 a2Var) {
        ArrayDeque arrayDeque = new ArrayDeque();
        a2 a2Var2 = this;
        while (true) {
            g2 g2Var = a2Var2.f58652c;
            if ((a2Var != null ? a2Var.f58652c : null) != null) {
                g2 g2Var2 = a2Var.f58652c;
                Intrinsics.m(g2Var2);
                if (g2Var2.A0(a2Var2.f58651b.n()) != a2Var2) {
                    if (g2Var == null || g2Var.P0() != a2Var2.f58651b.n()) {
                        arrayDeque.addFirst(a2Var2);
                    }
                    if (Intrinsics.g(g2Var, a2Var) || g2Var == null) {
                        break;
                    }
                    a2Var2 = g2Var;
                } else {
                    arrayDeque.addFirst(a2Var2);
                    break;
                }
            }
        }
        List listA6 = CollectionsKt.a6(arrayDeque);
        ArrayList arrayList = new ArrayList(CollectionsKt.d0(listA6, 10));
        Iterator it = listA6.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((a2) it.next()).f58651b.n()));
        }
        return CollectionsKt.Z5(arrayList);
    }

    public final void m0(@androidx.annotation.d0 int i10) {
        this.f58654e.q(i10);
    }

    public final void n0(@qd.l String argumentName) {
        Intrinsics.p(argumentName, "argumentName");
        this.f58651b.v(argumentName);
    }

    @qd.m
    public final String o(@qd.l Context context, @qd.m Bundle bundle) {
        String strValueOf;
        Intrinsics.p(context, "context");
        CharSequence charSequence = this.f58653d;
        if (charSequence == null) {
            return null;
        }
        Matcher matcher = Pattern.compile("\\{(.+?)\\}").matcher(charSequence);
        StringBuffer stringBuffer = new StringBuffer();
        Map<String, Object> mapE0 = bundle != null ? androidx.savedstate.f.E0(bundle) : MapsKt.z();
        while (matcher.find()) {
            String strGroup = matcher.group(1);
            if (strGroup == null || !mapE0.containsKey(strGroup)) {
                throw new IllegalArgumentException(("Could not find \"" + strGroup + "\" in " + bundle + " to fill label \"" + ((Object) charSequence) + '\"').toString());
            }
            matcher.appendReplacement(stringBuffer, "");
            k0 k0Var = s().get(strGroup);
            g3<Object> g3VarB = k0Var != null ? k0Var.b() : null;
            g3<Integer> g3Var = g3.f59071e;
            if (Intrinsics.g(g3VarB, g3Var)) {
                Intrinsics.m(bundle);
                Integer numB = g3Var.b(bundle, strGroup);
                Intrinsics.n(numB, "null cannot be cast to non-null type kotlin.Int");
                strValueOf = context.getString(numB.intValue());
            } else {
                Intrinsics.m(g3VarB);
                Intrinsics.m(bundle);
                strValueOf = String.valueOf(g3VarB.b(bundle, strGroup));
            }
            Intrinsics.m(strValueOf);
            stringBuffer.append(strValueOf);
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    public final void o0(@androidx.annotation.d0 int i10) {
        this.f58651b.x(i10);
    }

    @qd.m
    public final f0 q(@androidx.annotation.d0 int i10) {
        f0 f0Var = this.f58654e.l() ? null : (f0) this.f58654e.g(i10);
        if (f0Var != null) {
            return f0Var;
        }
        g2 g2Var = this.f58652c;
        if (g2Var != null) {
            return g2Var.q(i10);
        }
        return null;
    }

    public final void q0(@qd.m CharSequence charSequence) {
        this.f58653d = charSequence;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final void r0(@qd.m g2 g2Var) {
        this.f58652c = g2Var;
    }

    @qd.l
    public final Map<String, k0> s() {
        return MapsKt.D0(this.f58651b.k());
    }

    public final void s0(@qd.m String str) {
        this.f58651b.z(str);
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName());
        sb2.append("(");
        if (this.f58651b.o() == null) {
            sb2.append("0x");
            sb2.append(Integer.toHexString(this.f58651b.n()));
        } else {
            sb2.append(this.f58651b.o());
        }
        sb2.append(")");
        String strP = this.f58651b.p();
        if (strP != null && !StringsKt.O3(strP)) {
            sb2.append(" route=");
            sb2.append(this.f58651b.p());
        }
        if (this.f58653d != null) {
            sb2.append(" label=");
            sb2.append(this.f58653d);
        }
        String string = sb2.toString();
        Intrinsics.o(string, "toString(...)");
        return string;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public boolean u0() {
        return !(this instanceof g.b);
    }

    @qd.l
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public String x() {
        String strO = this.f58651b.o();
        return strO == null ? String.valueOf(this.f58651b.n()) : strO;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public a2(@qd.l t3<? extends a2> navigator) {
        this(u3.f59369b.a(navigator.getClass()));
        Intrinsics.p(navigator, "navigator");
    }
}