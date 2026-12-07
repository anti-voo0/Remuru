package androidx.window.embedding;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Binder;
import android.os.IBinder;
import android.view.WindowMetrics;
import androidx.window.embedding.e0;
import androidx.window.embedding.f0;
import androidx.window.embedding.k4;
import androidx.window.embedding.l;
import androidx.window.embedding.r0;
import androidx.window.embedding.x;
import androidx.window.embedding.z3;
import androidx.window.extensions.embedding.ActivityRule;
import androidx.window.extensions.embedding.ActivityStack;
import androidx.window.extensions.embedding.AnimationBackground;
import androidx.window.extensions.embedding.AnimationParams;
import androidx.window.extensions.embedding.DividerAttributes;
import androidx.window.extensions.embedding.EmbeddingRule;
import androidx.window.extensions.embedding.ParentContainerInfo;
import androidx.window.extensions.embedding.SplitAttributes;
import androidx.window.extensions.embedding.SplitAttributesCalculatorParams;
import androidx.window.extensions.embedding.SplitInfo;
import androidx.window.extensions.embedding.SplitPairRule;
import androidx.window.extensions.embedding.SplitPinRule;
import androidx.window.extensions.embedding.SplitPlaceholderRule;
import androidx.window.extensions.embedding.WindowAttributes;
import androidx.window.extensions.layout.WindowLayoutInfo;
import androidx.window.layout.z;
import androidx.window.reflection.JFunction2;
import androidx.window.reflection.Predicate2;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptySet;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: EmbeddingAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u0000 \u0086\u00012\u00020\u0001:\u0004vrnkB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ+\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J+\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00192\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u000fH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u000e\u001a\u00020\u001d2\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u000fH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020!H\u0003¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0003¢\u0006\u0004\b&\u0010'J\u0017\u0010+\u001a\u00020*2\u0006\u0010)\u001a\u00020(H\u0003¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020(2\u0006\u0010-\u001a\u00020*H\u0003¢\u0006\u0004\b.\u0010/J!\u00102\u001a\b\u0012\u0004\u0012\u00020\b002\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u000600¢\u0006\u0004\b2\u00103J\u0017\u00107\u001a\u0002062\u0006\u00105\u001a\u000204H\u0000¢\u0006\u0004\b7\u00108J#\u0010:\u001a\b\u0012\u0004\u0012\u000206002\f\u00109\u001a\b\u0012\u0004\u0012\u00020400H\u0000¢\u0006\u0004\b:\u00103J\u0017\u0010>\u001a\u00020=2\u0006\u0010<\u001a\u00020;H\u0000¢\u0006\u0004\b>\u0010?J\u0017\u0010C\u001a\u00020B2\u0006\u0010A\u001a\u00020@H\u0001¢\u0006\u0004\bC\u0010DJ-\u0010J\u001a\u000e\u0012\u0004\u0012\u00020I\u0012\u0004\u0012\u00020;0H2\u0012\u0010G\u001a\u000e\u0012\u0004\u0012\u00020F\u0012\u0004\u0012\u00020=0E¢\u0006\u0004\bJ\u0010KJ\u0017\u0010M\u001a\u00020F2\u0006\u0010L\u001a\u00020IH\u0007¢\u0006\u0004\bM\u0010NJ\u001d\u0010R\u001a\u00020Q2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010P\u001a\u00020O¢\u0006\u0004\bR\u0010SJ\u0015\u0010T\u001a\u00020;2\u0006\u0010<\u001a\u00020=¢\u0006\u0004\bT\u0010UJ\u000f\u0010W\u001a\u00020VH\u0000¢\u0006\u0004\bW\u0010XJ\u0015\u0010[\u001a\u00020*2\u0006\u0010Z\u001a\u00020Y¢\u0006\u0004\b[\u0010\\J)\u0010a\u001a\b\u0012\u0004\u0012\u00020`0]2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010_\u001a\b\u0012\u0004\u0012\u00020^0]¢\u0006\u0004\ba\u0010bJ\u0019\u0010f\u001a\u0004\u0018\u00010e2\u0006\u0010d\u001a\u00020cH\u0007¢\u0006\u0004\bf\u0010gJ\u0019\u0010i\u001a\u00020c2\b\u0010h\u001a\u0004\u0018\u00010eH\u0007¢\u0006\u0004\bi\u0010jR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010lR\u0018\u0010p\u001a\u00060mR\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010oR\u0018\u0010t\u001a\u00060qR\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010sR\u0018\u0010x\u001a\u00060uR\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010wR-\u0010\u0082\u0001\u001a\u0004\u0018\u00010y8\u0006@\u0006X\u0086\u000e¢\u0006\u001a\n\u0004\bz\u0010{\u0012\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0004\b|\u0010}\"\u0004\b~\u0010\u007fR\u0017\u0010\u0085\u0001\u001a\u00020*8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001¨\u0006\u0087\u0001"}, d2 = {"Landroidx/window/embedding/x;", "", "Landroidx/window/core/k;", "predicateAdapter", "<init>", "(Landroidx/window/core/k;)V", "Landroidx/window/extensions/embedding/SplitInfo;", "splitInfo", "Landroidx/window/embedding/f4;", "s", "(Landroidx/window/extensions/embedding/SplitInfo;)Landroidx/window/embedding/f4;", "Landroid/content/Context;", "context", "Landroidx/window/embedding/h4;", "rule", "Ljava/lang/Class;", "predicateClass", "Landroidx/window/extensions/embedding/SplitPairRule;", "G", "(Landroid/content/Context;Landroidx/window/embedding/h4;Ljava/lang/Class;)Landroidx/window/extensions/embedding/SplitPairRule;", "Landroidx/window/embedding/z3$d;", "splitType", "Landroidx/window/extensions/embedding/SplitAttributes$SplitType;", "Q", "(Landroidx/window/embedding/z3$d;)Landroidx/window/extensions/embedding/SplitAttributes$SplitType;", "Landroidx/window/embedding/j4;", "Landroidx/window/extensions/embedding/SplitPlaceholderRule;", "M", "(Landroid/content/Context;Landroidx/window/embedding/j4;Ljava/lang/Class;)Landroidx/window/extensions/embedding/SplitPlaceholderRule;", "Landroidx/window/embedding/g;", "Landroidx/window/extensions/embedding/ActivityRule;", "z", "(Landroidx/window/embedding/g;Ljava/lang/Class;)Landroidx/window/extensions/embedding/ActivityRule;", "Landroidx/window/embedding/e0;", "animationBackground", "Landroidx/window/extensions/embedding/AnimationBackground;", "U", "(Landroidx/window/embedding/e0;)Landroidx/window/extensions/embedding/AnimationBackground;", "R", "(Landroidx/window/extensions/embedding/AnimationBackground;)Landroidx/window/embedding/e0;", "Landroidx/window/embedding/f0$a;", "animationSpec", "", "V", "(Landroidx/window/embedding/f0$a;)I", "animationResId", "S", "(I)Landroidx/window/embedding/f0$a;", "", "splitInfoList", "t", "(Ljava/util/List;)Ljava/util/List;", "Landroidx/window/extensions/embedding/ActivityStack;", "activityStack", "Landroidx/window/embedding/h;", "v", "(Landroidx/window/extensions/embedding/ActivityStack;)Landroidx/window/embedding/h;", "activityStacks", "y", "Landroidx/window/extensions/embedding/SplitAttributes;", "splitAttributes", "Landroidx/window/embedding/z3;", "x", "(Landroidx/window/extensions/embedding/SplitAttributes;)Landroidx/window/embedding/z3;", "Landroidx/window/extensions/embedding/ParentContainerInfo;", "parentContainerInfo", "Landroidx/window/embedding/k1;", "w", "(Landroidx/window/extensions/embedding/ParentContainerInfo;)Landroidx/window/embedding/k1;", "Lkotlin/Function1;", "Landroidx/window/embedding/b4;", "calculator", "Landroidx/window/reflection/JFunction2;", "Landroidx/window/extensions/embedding/SplitAttributesCalculatorParams;", "E", "(Lkotlin/jvm/functions/Function1;)Landroidx/window/reflection/JFunction2;", "params", "r", "(Landroidx/window/extensions/embedding/SplitAttributesCalculatorParams;)Landroidx/window/embedding/b4;", "Landroidx/window/embedding/i4;", "splitPinRule", "Landroidx/window/extensions/embedding/SplitPinRule;", "K", "(Landroid/content/Context;Landroidx/window/embedding/i4;)Landroidx/window/extensions/embedding/SplitPinRule;", "D", "(Landroidx/window/embedding/z3;)Landroidx/window/extensions/embedding/SplitAttributes;", "Landroidx/window/extensions/embedding/WindowAttributes;", "X", "()Landroidx/window/extensions/embedding/WindowAttributes;", "Landroidx/window/embedding/k4$d;", "behavior", "C", "(Landroidx/window/embedding/k4$d;)I", "", "Landroidx/window/embedding/t0;", "rules", "Landroidx/window/extensions/embedding/EmbeddingRule;", "u", "(Landroid/content/Context;Ljava/util/Set;)Ljava/util/Set;", "Landroidx/window/embedding/l;", "dividerAttributes", "Landroidx/window/extensions/embedding/DividerAttributes;", "W", "(Landroidx/window/embedding/l;)Landroidx/window/extensions/embedding/DividerAttributes;", "oemDividerAttributes", "T", "(Landroidx/window/extensions/embedding/DividerAttributes;)Landroidx/window/embedding/l;", "a", "Landroidx/window/core/k;", "Landroidx/window/embedding/x$b;", "b", "Landroidx/window/embedding/x$b;", "api1Impl", "Landroidx/window/embedding/x$c;", "c", "Landroidx/window/embedding/x$c;", "api2Impl", "Landroidx/window/embedding/x$d;", "d", "Landroidx/window/embedding/x$d;", "api3Impl", "Landroidx/window/embedding/r0;", "e", "Landroidx/window/embedding/r0;", "n", "()Landroidx/window/embedding/r0;", "q", "(Landroidx/window/embedding/r0;)V", "o", "()V", "embeddingConfiguration", "p", "()I", "extensionVersion", "f", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEmbeddingAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EmbeddingAdapter.kt\nandroidx/window/embedding/EmbeddingAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,846:1\n1557#2:847\n1628#2,3:848\n1557#2:851\n1628#2,3:852\n1557#2:855\n1628#2,3:856\n1755#2,3:859\n1755#2,3:862\n1755#2,3:865\n1755#2,3:868\n1755#2,3:871\n1755#2,3:874\n*S KotlinDebug\n*F\n+ 1 EmbeddingAdapter.kt\nandroidx/window/embedding/EmbeddingAdapter\n*L\n92#1:847\n92#1:848,3\n122#1:851\n122#1:852,3\n485#1:855\n485#1:856,3\n259#1:859,3\n265#1:862,3\n420#1:865,3\n424#1:868,3\n467#1:871,3\n471#1:874,3\n*E\n"})
public final class x {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    public static final a f64655f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private static final String f64656g = ((ClassReference) Reflection.d(x.class)).V();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private static final String f64657h = "ae-gen:";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private static final Binder f64658i = new Binder();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.window.core.k f64659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final b f64660b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final c f64661c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final d f64662d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private r0 f64663e;

    /* JADX INFO: compiled from: EmbeddingAdapter.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u00068\u0006X\u0086D¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u000e¨\u0006\u0017"}, d2 = {"Landroidx/window/embedding/x$a;", "", "<init>", "()V", "Landroidx/window/embedding/t0;", "rule", "", "a", "(Landroidx/window/embedding/t0;)Ljava/lang/String;", "tag", "", "d", "(Ljava/lang/String;)Z", "RULE_TAG_PREFIX", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "Landroid/os/Binder;", "INVALID_SPLIT_INFO_TOKEN", "Landroid/os/Binder;", "b", "()Landroid/os/Binder;", "TAG", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @qd.l
        public final String a(@qd.l t0 rule) {
            Intrinsics.p(rule, "rule");
            return x.f64657h + Integer.toHexString(rule.hashCode());
        }

        @qd.l
        public final Binder b() {
            return x.f64658i;
        }

        @qd.l
        public final String c() {
            return x.f64657h;
        }

        public final boolean d(@qd.l String tag) {
            Intrinsics.p(tag, "tag");
            String strX4 = StringsKt.x4(tag, x.f64657h);
            return (strX4.equals(tag) || StringsKt.q1(strX4, 16) == null) ? false : true;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: EmbeddingAdapter.kt */
    @Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000e\u001a\u00020\u00012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0010\u001a\u00020\u00012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u001b\u0010\u0012\u001a\u00020\u0011*\u00020\u00112\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00152\u0006\u0010\u0014\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001f\u001a\u00020\u00012\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u000bH\u0003¢\u0006\u0004\b\u001f\u0010\u000fJ\u001d\u0010 \u001a\u00020\u00012\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u000bH\u0003¢\u0006\u0004\b \u0010\u000fJ\u001f\u0010%\u001a\u00020\u00012\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0003¢\u0006\u0004\b%\u0010&J\u0015\u0010)\u001a\u00020\u00072\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J!\u00100\u001a\u00020/2\u0006\u0010,\u001a\u00020+2\n\u0010.\u001a\u0006\u0012\u0002\b\u00030-¢\u0006\u0004\b0\u00101J)\u00104\u001a\u0002032\u0006\u0010\"\u001a\u00020!2\u0006\u0010,\u001a\u0002022\n\u0010.\u001a\u0006\u0012\u0002\b\u00030-¢\u0006\u0004\b4\u00105J)\u00108\u001a\u0002072\u0006\u0010\"\u001a\u00020!2\u0006\u0010,\u001a\u0002062\n\u0010.\u001a\u0006\u0012\u0002\b\u00030-¢\u0006\u0004\b8\u00109J\u0015\u0010;\u001a\u00020:2\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b;\u0010<J\u0015\u0010@\u001a\u00020?2\u0006\u0010>\u001a\u00020=¢\u0006\u0004\b@\u0010AR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E¨\u0006F"}, d2 = {"Landroidx/window/embedding/x$b;", "", "Landroidx/window/core/k;", "predicateAdapter", "<init>", "(Landroidx/window/embedding/x;Landroidx/window/core/k;)V", "Landroidx/window/extensions/embedding/SplitPlaceholderRule$Builder;", "Landroidx/window/embedding/z3;", "defaultAttrs", "j", "(Landroidx/window/extensions/embedding/SplitPlaceholderRule$Builder;Landroidx/window/embedding/z3;)Landroidx/window/extensions/embedding/SplitPlaceholderRule$Builder;", "", "Landroidx/window/embedding/g4;", "splitPairFilters", "m", "(Ljava/util/Set;)Ljava/lang/Object;", "k", "Landroidx/window/extensions/embedding/SplitPairRule$Builder;", "i", "(Landroidx/window/extensions/embedding/SplitPairRule$Builder;Landroidx/window/embedding/z3;)Landroidx/window/extensions/embedding/SplitPairRule$Builder;", "attrs", "Lkotlin/Pair;", "", "", "x", "(Landroidx/window/embedding/z3;)Lkotlin/Pair;", "", "h", "(Landroidx/window/embedding/z3;)Z", "Landroidx/window/embedding/f;", "activityFilters", "o", "t", "Landroid/content/Context;", "context", "Landroidx/window/embedding/k4;", "splitRule", "v", "(Landroid/content/Context;Landroidx/window/embedding/k4;)Ljava/lang/Object;", "Landroidx/window/extensions/embedding/SplitInfo;", "splitInfo", "g", "(Landroidx/window/extensions/embedding/SplitInfo;)Landroidx/window/embedding/z3;", "Landroidx/window/embedding/g;", "rule", "Ljava/lang/Class;", "predicateClass", "Landroidx/window/extensions/embedding/ActivityRule;", "q", "(Landroidx/window/embedding/g;Ljava/lang/Class;)Landroidx/window/extensions/embedding/ActivityRule;", "Landroidx/window/embedding/j4;", "Landroidx/window/extensions/embedding/SplitPlaceholderRule;", "z", "(Landroid/content/Context;Landroidx/window/embedding/j4;Ljava/lang/Class;)Landroidx/window/extensions/embedding/SplitPlaceholderRule;", "Landroidx/window/embedding/h4;", "Landroidx/window/extensions/embedding/SplitPairRule;", "y", "(Landroid/content/Context;Landroidx/window/embedding/h4;Ljava/lang/Class;)Landroidx/window/extensions/embedding/SplitPairRule;", "Landroidx/window/embedding/f4;", "s", "(Landroidx/window/extensions/embedding/SplitInfo;)Landroidx/window/embedding/f4;", "Landroidx/window/extensions/embedding/ActivityStack;", "activityStack", "Landroidx/window/embedding/h;", "r", "(Landroidx/window/extensions/embedding/ActivityStack;)Landroidx/window/embedding/h;", "a", "Landroidx/window/core/k;", "f", "()Landroidx/window/core/k;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEmbeddingAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EmbeddingAdapter.kt\nandroidx/window/embedding/EmbeddingAdapter$VendorApiLevel1Impl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,846:1\n1755#2,3:847\n1755#2,3:850\n1755#2,3:853\n1755#2,3:856\n*S KotlinDebug\n*F\n+ 1 EmbeddingAdapter.kt\nandroidx/window/embedding/EmbeddingAdapter$VendorApiLevel1Impl\n*L\n741#1:847,3\n750#1:850,3\n798#1:853,3\n805#1:856,3\n*E\n"})
    final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final androidx.window.core.k f64664a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ x f64665b;

        public b(@qd.l x xVar, androidx.window.core.k predicateAdapter) {
            Intrinsics.p(predicateAdapter, "predicateAdapter");
            this.f64665b = xVar;
            this.f64664a = predicateAdapter;
        }

        private final boolean h(z3 z3Var) {
            double dB = z3Var.e().b();
            return 0.0d <= dB && dB <= 1.0d && z3Var.e().b() != 1.0f && ArraysKt.B8(new z3.c[]{z3.c.f64696e, z3.c.f64697f, z3.c.f64695d}, z3Var.d());
        }

        private final SplitPairRule.Builder i(SplitPairRule.Builder builder, z3 z3Var) {
            Pair<Float, Integer> pairX = x(z3Var);
            float fFloatValue = pairX.a().floatValue();
            int iIntValue = pairX.b().intValue();
            builder.setSplitRatio(fFloatValue);
            builder.setLayoutDirection(iIntValue);
            return builder;
        }

        private final SplitPlaceholderRule.Builder j(SplitPlaceholderRule.Builder builder, z3 z3Var) {
            Pair<Float, Integer> pairX = x(z3Var);
            float fFloatValue = pairX.a().floatValue();
            int iIntValue = pairX.b().intValue();
            builder.setSplitRatio(fFloatValue);
            builder.setLayoutDirection(iIntValue);
            return builder;
        }

        @SuppressLint({"NewApi"})
        private final Object k(final Set<g4> set) {
            return this.f64664a.a(Reflection.d(Activity.class), Reflection.d(Intent.class), new Function2() { // from class: androidx.window.embedding.b0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Boolean.valueOf(x.b.l(set, (Activity) obj, (Intent) obj2));
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean l(Set set, Activity first, Intent second) {
            Intrinsics.p(first, "first");
            Intrinsics.p(second, "second");
            Set set2 = set;
            if ((set2 instanceof Collection) && set2.isEmpty()) {
                return false;
            }
            Iterator it = set2.iterator();
            while (it.hasNext()) {
                if (((g4) it.next()).d(first, second)) {
                    return true;
                }
            }
            return false;
        }

        @SuppressLint({"NewApi"})
        private final Object m(final Set<g4> set) {
            return this.f64664a.a(Reflection.d(Activity.class), Reflection.d(Activity.class), new Function2() { // from class: androidx.window.embedding.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Boolean.valueOf(x.b.n(set, (Activity) obj, (Activity) obj2));
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean n(Set set, Activity first, Activity second) {
            Intrinsics.p(first, "first");
            Intrinsics.p(second, "second");
            Set set2 = set;
            if ((set2 instanceof Collection) && set2.isEmpty()) {
                return false;
            }
            Iterator it = set2.iterator();
            while (it.hasNext()) {
                if (((g4) it.next()).e(first, second)) {
                    return true;
                }
            }
            return false;
        }

        @SuppressLint({"NewApi"})
        private final Object o(final Set<f> set) {
            return this.f64664a.b(Reflection.d(Activity.class), new Function1() { // from class: androidx.window.embedding.d0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(x.b.p(set, (Activity) obj));
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean p(Set set, Activity activity) {
            Intrinsics.p(activity, "activity");
            Set set2 = set;
            if ((set2 instanceof Collection) && set2.isEmpty()) {
                return false;
            }
            Iterator it = set2.iterator();
            while (it.hasNext()) {
                if (((f) it.next()).d(activity)) {
                    return true;
                }
            }
            return false;
        }

        @SuppressLint({"NewApi"})
        private final Object t(final Set<f> set) {
            return this.f64664a.b(Reflection.d(Intent.class), new Function1() { // from class: androidx.window.embedding.z
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(x.b.u(set, (Intent) obj));
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean u(Set set, Intent intent) {
            Intrinsics.p(intent, "intent");
            Set set2 = set;
            if ((set2 instanceof Collection) && set2.isEmpty()) {
                return false;
            }
            Iterator it = set2.iterator();
            while (it.hasNext()) {
                if (((f) it.next()).e(intent)) {
                    return true;
                }
            }
            return false;
        }

        @SuppressLint({"NewApi"})
        private final Object v(final Context context, final k4 k4Var) {
            return this.f64664a.b(Reflection.d(y.a()), new Function1() { // from class: androidx.window.embedding.a0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(x.b.w(k4Var, context, (WindowMetrics) obj));
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean w(k4 k4Var, Context context, WindowMetrics windowMetrics) {
            Intrinsics.p(windowMetrics, "windowMetrics");
            return k4Var.c(context, windowMetrics);
        }

        private final Pair<Float, Integer> x(z3 z3Var) {
            int i10 = 3;
            if (!h(z3Var)) {
                return new Pair<>(Float.valueOf(0.0f), 3);
            }
            Float fValueOf = Float.valueOf(z3Var.e().b());
            z3.c cVarD = z3Var.d();
            if (!Intrinsics.g(cVarD, z3.c.f64695d)) {
                if (Intrinsics.g(cVarD, z3.c.f64696e)) {
                    i10 = 0;
                } else {
                    if (!Intrinsics.g(cVarD, z3.c.f64697f)) {
                        throw new IllegalStateException("Unsupported layout direction must be covered in @isSplitAttributesSupported!");
                    }
                    i10 = 1;
                }
            }
            return new Pair<>(fValueOf, Integer.valueOf(i10));
        }

        @qd.l
        public final androidx.window.core.k f() {
            return this.f64664a;
        }

        @qd.l
        public final z3 g(@qd.l SplitInfo splitInfo) {
            Intrinsics.p(splitInfo, "splitInfo");
            z3.a aVar = new z3.a();
            aVar.e(z3.d.f64702c.b(splitInfo.getSplitRatio()));
            aVar.d(z3.c.f64695d);
            return aVar.a();
        }

        @qd.l
        public final ActivityRule q(@qd.l g rule, @qd.l Class<?> predicateClass) {
            Intrinsics.p(rule, "rule");
            Intrinsics.p(predicateClass, "predicateClass");
            ActivityRule activityRuleBuild = ((ActivityRule.Builder) ActivityRule.Builder.class.getConstructor(predicateClass, predicateClass).newInstance(o(rule.c()), t(rule.c()))).setShouldAlwaysExpand(rule.b()).build();
            Intrinsics.o(activityRuleBuild, "build(...)");
            return activityRuleBuild;
        }

        @qd.l
        public final h r(@qd.l ActivityStack activityStack) {
            Intrinsics.p(activityStack, "activityStack");
            List activities = activityStack.getActivities();
            Intrinsics.o(activities, "getActivities(...)");
            return new h(activities, activityStack.isEmpty());
        }

        @qd.l
        public final f4 s(@qd.l SplitInfo splitInfo) {
            Intrinsics.p(splitInfo, "splitInfo");
            ActivityStack primaryActivityStack = splitInfo.getPrimaryActivityStack();
            Intrinsics.o(primaryActivityStack, "getPrimaryActivityStack(...)");
            h hVarR = r(primaryActivityStack);
            ActivityStack secondaryActivityStack = splitInfo.getSecondaryActivityStack();
            Intrinsics.o(secondaryActivityStack, "getSecondaryActivityStack(...)");
            return new f4(hVarR, r(secondaryActivityStack), g(splitInfo));
        }

        @qd.l
        public final SplitPairRule y(@qd.l Context context, @qd.l h4 rule, @qd.l Class<?> predicateClass) throws IllegalAccessException, InstantiationException, InvocationTargetException {
            Intrinsics.p(context, "context");
            Intrinsics.p(rule, "rule");
            Intrinsics.p(predicateClass, "predicateClass");
            Object objNewInstance = SplitPairRule.Builder.class.getConstructor(predicateClass, predicateClass, predicateClass).newInstance(m(rule.l()), k(rule.l()), v(context, rule));
            Intrinsics.o(objNewInstance, "newInstance(...)");
            SplitPairRule.Builder builder = (SplitPairRule.Builder) objNewInstance;
            i(builder, rule.e());
            SplitPairRule splitPairRuleBuild = builder.setShouldClearTop(rule.k()).setFinishPrimaryWithSecondary(this.f64665b.C(rule.m())).setFinishSecondaryWithPrimary(this.f64665b.C(rule.n())).build();
            Intrinsics.o(splitPairRuleBuild, "build(...)");
            return splitPairRuleBuild;
        }

        @qd.l
        public final SplitPlaceholderRule z(@qd.l Context context, @qd.l j4 rule, @qd.l Class<?> predicateClass) {
            Intrinsics.p(context, "context");
            Intrinsics.p(rule, "rule");
            Intrinsics.p(predicateClass, "predicateClass");
            SplitPlaceholderRule.Builder finishPrimaryWithSecondary = ((SplitPlaceholderRule.Builder) SplitPlaceholderRule.Builder.class.getConstructor(Intent.class, predicateClass, predicateClass, predicateClass).newInstance(rule.m(), o(rule.k()), t(rule.k()), v(context, rule))).setSticky(rule.n()).setFinishPrimaryWithSecondary(this.f64665b.C(rule.l()));
            Intrinsics.o(finishPrimaryWithSecondary, "setFinishPrimaryWithSecondary(...)");
            j(finishPrimaryWithSecondary, rule.e());
            SplitPlaceholderRule splitPlaceholderRuleBuild = finishPrimaryWithSecondary.build();
            Intrinsics.o(splitPlaceholderRuleBuild, "build(...)");
            return splitPlaceholderRuleBuild;
        }
    }

    /* JADX INFO: compiled from: EmbeddingAdapter.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/window/embedding/x$c;", "", "<init>", "(Landroidx/window/embedding/x;)V", "Landroidx/window/extensions/embedding/SplitInfo;", "splitInfo", "Landroidx/window/embedding/f4;", "a", "(Landroidx/window/extensions/embedding/SplitInfo;)Landroidx/window/embedding/f4;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private final class c {
        public c() {
        }

        @qd.l
        public final f4 a(@qd.l SplitInfo splitInfo) {
            Intrinsics.p(splitInfo, "splitInfo");
            b bVar = x.this.f64660b;
            ActivityStack primaryActivityStack = splitInfo.getPrimaryActivityStack();
            Intrinsics.o(primaryActivityStack, "getPrimaryActivityStack(...)");
            h hVarR = bVar.r(primaryActivityStack);
            b bVar2 = x.this.f64660b;
            ActivityStack secondaryActivityStack = splitInfo.getSecondaryActivityStack();
            Intrinsics.o(secondaryActivityStack, "getSecondaryActivityStack(...)");
            h hVarR2 = bVar2.r(secondaryActivityStack);
            x xVar = x.this;
            SplitAttributes splitAttributes = splitInfo.getSplitAttributes();
            Intrinsics.o(splitAttributes, "getSplitAttributes(...)");
            return new f4(hVarR, hVarR2, xVar.x(splitAttributes));
        }
    }

    /* JADX INFO: compiled from: EmbeddingAdapter.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/window/embedding/x$d;", "", "<init>", "(Landroidx/window/embedding/x;)V", "Landroidx/window/extensions/embedding/SplitInfo;", "splitInfo", "Landroidx/window/embedding/f4;", "a", "(Landroidx/window/extensions/embedding/SplitInfo;)Landroidx/window/embedding/f4;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private final class d {
        public d() {
        }

        @qd.l
        public final f4 a(@qd.l SplitInfo splitInfo) {
            Intrinsics.p(splitInfo, "splitInfo");
            b bVar = x.this.f64660b;
            ActivityStack primaryActivityStack = splitInfo.getPrimaryActivityStack();
            Intrinsics.o(primaryActivityStack, "getPrimaryActivityStack(...)");
            h hVarR = bVar.r(primaryActivityStack);
            b bVar2 = x.this.f64660b;
            ActivityStack secondaryActivityStack = splitInfo.getSecondaryActivityStack();
            Intrinsics.o(secondaryActivityStack, "getSecondaryActivityStack(...)");
            h hVarR2 = bVar2.r(secondaryActivityStack);
            x xVar = x.this;
            SplitAttributes splitAttributes = splitInfo.getSplitAttributes();
            Intrinsics.o(splitAttributes, "getSplitAttributes(...)");
            z3 z3VarX = xVar.x(splitAttributes);
            IBinder token = splitInfo.getToken();
            Intrinsics.o(token, "getToken(...)");
            return new f4(hVarR, hVarR2, z3VarX, token);
        }
    }

    public x(@qd.l androidx.window.core.k predicateAdapter) {
        Intrinsics.p(predicateAdapter, "predicateAdapter");
        this.f64659a = predicateAdapter;
        this.f64660b = new b(this, predicateAdapter);
        this.f64661c = new c();
        this.f64662d = new d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean A(g gVar, Activity activity) {
        Intrinsics.p(activity, "activity");
        Set setC = gVar.c();
        if ((setC instanceof Collection) && setC.isEmpty()) {
            return false;
        }
        Iterator it = setC.iterator();
        while (it.hasNext()) {
            if (((f) it.next()).d(activity)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean B(g gVar, Intent intent) {
        Intrinsics.p(intent, "intent");
        Set setC = gVar.c();
        if ((setC instanceof Collection) && setC.isEmpty()) {
            return false;
        }
        Iterator it = setC.iterator();
        while (it.hasNext()) {
            if (((f) it.next()).e(intent)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SplitAttributes F(x xVar, Function1 function1, SplitAttributesCalculatorParams oemParams) {
        Intrinsics.p(oemParams, "oemParams");
        return xVar.D((z3) function1.invoke(xVar.r(oemParams)));
    }

    private final SplitPairRule G(final Context context, final h4 h4Var, Class<?> cls) {
        if (p() < 2) {
            return this.f64660b.y(context, h4Var, cls);
        }
        Predicate2 predicate2 = new Predicate2() { // from class: androidx.window.embedding.s
            @Override // androidx.window.reflection.Predicate2
            public final boolean test(Object obj) {
                return x.H(h4Var, (android.util.Pair) obj);
            }
        };
        Predicate2 predicate22 = new Predicate2() { // from class: androidx.window.embedding.t
            @Override // androidx.window.reflection.Predicate2
            public final boolean test(Object obj) {
                return x.I(h4Var, (android.util.Pair) obj);
            }
        };
        Predicate2 predicate23 = new Predicate2() { // from class: androidx.window.embedding.u
            @Override // androidx.window.reflection.Predicate2
            public final boolean test(Object obj) {
                return x.J(h4Var, context, (WindowMetrics) obj);
            }
        };
        String strA = h4Var.a();
        SplitPairRule.Builder shouldClearTop = new SplitPairRule.Builder(predicate2, predicate22, predicate23).setDefaultSplitAttributes(D(h4Var.e())).setFinishPrimaryWithSecondary(C(h4Var.m())).setFinishSecondaryWithPrimary(C(h4Var.n())).setShouldClearTop(h4Var.k());
        Intrinsics.o(shouldClearTop, "setShouldClearTop(...)");
        if (strA == null) {
            strA = f64655f.a(h4Var);
        }
        shouldClearTop.setTag(strA);
        SplitPairRule splitPairRuleBuild = shouldClearTop.build();
        Intrinsics.o(splitPairRuleBuild, "build(...)");
        return splitPairRuleBuild;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean H(h4 h4Var, android.util.Pair activitiesPair) {
        Intrinsics.p(activitiesPair, "activitiesPair");
        Set<g4> setL = h4Var.l();
        if ((setL instanceof Collection) && setL.isEmpty()) {
            return false;
        }
        for (g4 g4Var : setL) {
            Object first = activitiesPair.first;
            Intrinsics.o(first, "first");
            Object second = activitiesPair.second;
            Intrinsics.o(second, "second");
            if (g4Var.e((Activity) first, (Activity) second)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean I(h4 h4Var, android.util.Pair activityIntentPair) {
        Intrinsics.p(activityIntentPair, "activityIntentPair");
        Set<g4> setL = h4Var.l();
        if ((setL instanceof Collection) && setL.isEmpty()) {
            return false;
        }
        for (g4 g4Var : setL) {
            Object first = activityIntentPair.first;
            Intrinsics.o(first, "first");
            Object second = activityIntentPair.second;
            Intrinsics.o(second, "second");
            if (g4Var.d((Activity) first, (Intent) second)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean J(h4 h4Var, Context context, WindowMetrics windowMetrics) {
        Intrinsics.p(windowMetrics, "windowMetrics");
        return h4Var.c(context, windowMetrics);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean L(i4 i4Var, Context context, WindowMetrics windowMetrics) {
        Intrinsics.p(windowMetrics, "windowMetrics");
        return i4Var.c(context, windowMetrics);
    }

    private final SplitPlaceholderRule M(final Context context, final j4 j4Var, Class<?> cls) {
        if (p() < 2) {
            return this.f64660b.z(context, j4Var, cls);
        }
        Predicate2 predicate2 = new Predicate2() { // from class: androidx.window.embedding.p
            @Override // androidx.window.reflection.Predicate2
            public final boolean test(Object obj) {
                return x.N(j4Var, (Activity) obj);
            }
        };
        Predicate2 predicate22 = new Predicate2() { // from class: androidx.window.embedding.q
            @Override // androidx.window.reflection.Predicate2
            public final boolean test(Object obj) {
                return x.O(j4Var, (Intent) obj);
            }
        };
        Predicate2 predicate23 = new Predicate2() { // from class: androidx.window.embedding.r
            @Override // androidx.window.reflection.Predicate2
            public final boolean test(Object obj) {
                return x.P(j4Var, context, (WindowMetrics) obj);
            }
        };
        String strA = j4Var.a();
        SplitPlaceholderRule.Builder finishPrimaryWithPlaceholder = new SplitPlaceholderRule.Builder(j4Var.m(), predicate2, predicate22, predicate23).setSticky(j4Var.n()).setDefaultSplitAttributes(D(j4Var.e())).setFinishPrimaryWithPlaceholder(C(j4Var.l()));
        Intrinsics.o(finishPrimaryWithPlaceholder, "setFinishPrimaryWithPlaceholder(...)");
        if (strA == null) {
            strA = f64655f.a(j4Var);
        }
        finishPrimaryWithPlaceholder.setTag(strA);
        SplitPlaceholderRule splitPlaceholderRuleBuild = finishPrimaryWithPlaceholder.build();
        Intrinsics.o(splitPlaceholderRuleBuild, "build(...)");
        return splitPlaceholderRuleBuild;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean N(j4 j4Var, Activity activity) {
        Intrinsics.p(activity, "activity");
        Set<f> setK = j4Var.k();
        if ((setK instanceof Collection) && setK.isEmpty()) {
            return false;
        }
        Iterator<T> it = setK.iterator();
        while (it.hasNext()) {
            if (((f) it.next()).d(activity)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean O(j4 j4Var, Intent intent) {
        Intrinsics.p(intent, "intent");
        Set<f> setK = j4Var.k();
        if ((setK instanceof Collection) && setK.isEmpty()) {
            return false;
        }
        Iterator<T> it = setK.iterator();
        while (it.hasNext()) {
            if (((f) it.next()).e(intent)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean P(j4 j4Var, Context context, WindowMetrics windowMetrics) {
        Intrinsics.p(windowMetrics, "windowMetrics");
        return j4Var.c(context, windowMetrics);
    }

    private final SplitAttributes.SplitType Q(z3.d dVar) {
        if (p() < 2) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (Intrinsics.g(dVar, z3.d.f64705f)) {
            return new SplitAttributes.SplitType.HingeSplitType(Q(z3.d.f64704e));
        }
        if (Intrinsics.g(dVar, z3.d.f64703d)) {
            return new SplitAttributes.SplitType.ExpandContainersSplitType();
        }
        float fB = dVar.b();
        double d10 = fB;
        if (d10 > 0.0d && d10 < 1.0d) {
            return new SplitAttributes.SplitType.RatioSplitType(fB);
        }
        throw new IllegalArgumentException("Unsupported SplitType: " + dVar + " with value: " + dVar.b());
    }

    @androidx.window.c(version = 5)
    private final e0 R(AnimationBackground animationBackground) {
        androidx.window.h.f64717b.a().e(5);
        if (!(animationBackground instanceof AnimationBackground.ColorBackground)) {
            return e0.f64390b;
        }
        e0.b bVar = e0.f64389a;
        int color = ((AnimationBackground.ColorBackground) animationBackground).getColor();
        bVar.getClass();
        return new e0.a(color);
    }

    @androidx.window.c(version = 7)
    private final f0.a S(int i10) {
        androidx.window.h.f64717b.a().e(7);
        return i10 == 0 ? f0.a.f64404d : f0.a.f64403c;
    }

    @androidx.window.c(version = 5)
    private final AnimationBackground U(e0 e0Var) {
        androidx.window.h.f64717b.a().e(5);
        if (e0Var instanceof e0.a) {
            AnimationBackground animationBackgroundCreateColorBackground = AnimationBackground.createColorBackground(((e0.a) e0Var).b());
            Intrinsics.m(animationBackgroundCreateColorBackground);
            return animationBackgroundCreateColorBackground;
        }
        AnimationBackground animationBackground = AnimationBackground.ANIMATION_BACKGROUND_DEFAULT;
        Intrinsics.m(animationBackground);
        return animationBackground;
    }

    @androidx.window.c(version = 7)
    private final int V(f0.a aVar) {
        androidx.window.h.f64717b.a().e(7);
        return Intrinsics.g(aVar, f0.a.f64404d) ? 0 : -1;
    }

    public static /* synthetic */ void o() {
    }

    private final int p() {
        return androidx.window.h.f64717b.a().c();
    }

    private final f4 s(SplitInfo splitInfo) {
        int iP = p();
        if (iP == 1) {
            return this.f64660b.s(splitInfo);
        }
        if (iP == 2) {
            return this.f64661c.a(splitInfo);
        }
        if (3 <= iP && iP < 5) {
            return this.f64662d.a(splitInfo);
        }
        ActivityStack primaryActivityStack = splitInfo.getPrimaryActivityStack();
        Intrinsics.o(primaryActivityStack, "getPrimaryActivityStack(...)");
        h hVarV = v(primaryActivityStack);
        ActivityStack secondaryActivityStack = splitInfo.getSecondaryActivityStack();
        Intrinsics.o(secondaryActivityStack, "getSecondaryActivityStack(...)");
        h hVarV2 = v(secondaryActivityStack);
        SplitAttributes splitAttributes = splitInfo.getSplitAttributes();
        Intrinsics.o(splitAttributes, "getSplitAttributes(...)");
        z3 z3VarX = x(splitAttributes);
        SplitInfo.Token splitInfoToken = splitInfo.getSplitInfoToken();
        Intrinsics.o(splitInfoToken, "getSplitInfoToken(...)");
        return new f4(hVarV, hVarV2, z3VarX, splitInfoToken);
    }

    private final ActivityRule z(final g gVar, Class<?> cls) {
        if (p() < 2) {
            return this.f64660b.q(gVar, cls);
        }
        ActivityRule.Builder shouldAlwaysExpand = new ActivityRule.Builder(new Predicate2() { // from class: androidx.window.embedding.v
            @Override // androidx.window.reflection.Predicate2
            public final boolean test(Object obj) {
                return x.A(gVar, (Activity) obj);
            }
        }, new Predicate2() { // from class: androidx.window.embedding.w
            @Override // androidx.window.reflection.Predicate2
            public final boolean test(Object obj) {
                return x.B(gVar, (Intent) obj);
            }
        }).setShouldAlwaysExpand(gVar.b());
        Intrinsics.o(shouldAlwaysExpand, "setShouldAlwaysExpand(...)");
        String strA = gVar.a();
        if (strA == null) {
            strA = f64655f.a(gVar);
        }
        shouldAlwaysExpand.setTag(strA);
        ActivityRule activityRuleBuild = shouldAlwaysExpand.build();
        Intrinsics.o(activityRuleBuild, "build(...)");
        return activityRuleBuild;
    }

    public final int C(@qd.l k4.d behavior) {
        Intrinsics.p(behavior, "behavior");
        if (behavior.equals(k4.d.f64526d)) {
            return 0;
        }
        if (behavior.equals(k4.d.f64527e)) {
            return 1;
        }
        if (behavior.equals(k4.d.f64528f)) {
            return 2;
        }
        throw new IllegalArgumentException("Unknown finish behavior:" + behavior);
    }

    @qd.l
    public final SplitAttributes D(@qd.l z3 splitAttributes) {
        int i10;
        Intrinsics.p(splitAttributes, "splitAttributes");
        if (p() < 2) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        SplitAttributes.Builder splitType = new SplitAttributes.Builder().setSplitType(Q(splitAttributes.e()));
        z3.c cVarD = splitAttributes.d();
        if (Intrinsics.g(cVarD, z3.c.f64695d)) {
            i10 = 3;
        } else if (Intrinsics.g(cVarD, z3.c.f64696e)) {
            i10 = 0;
        } else if (Intrinsics.g(cVarD, z3.c.f64697f)) {
            i10 = 1;
        } else if (Intrinsics.g(cVarD, z3.c.f64698g)) {
            i10 = 4;
        } else {
            if (!Intrinsics.g(cVarD, z3.c.f64699h)) {
                throw new IllegalArgumentException("Unsupported layoutDirection:" + splitAttributes + ".layoutDirection");
            }
            i10 = 5;
        }
        SplitAttributes.Builder layoutDirection = splitType.setLayoutDirection(i10);
        Intrinsics.o(layoutDirection, "setLayoutDirection(...)");
        if (p() >= 5) {
            layoutDirection.setWindowAttributes(X());
        }
        int iP = p();
        if (5 <= iP && iP < 7) {
            layoutDirection.setAnimationBackground(U(splitAttributes.b().a()));
        }
        if (p() >= 7) {
            AnimationParams animationParamsBuild = new AnimationParams.Builder().setAnimationBackground(U(splitAttributes.b().a())).setOpenAnimationResId(V(splitAttributes.b().d())).setCloseAnimationResId(V(splitAttributes.b().c())).setChangeAnimationResId(V(splitAttributes.b().b())).build();
            Intrinsics.o(animationParamsBuild, "build(...)");
            layoutDirection.setAnimationParams(animationParamsBuild);
        }
        if (p() >= 6) {
            layoutDirection.setDividerAttributes(W(splitAttributes.c()));
        }
        SplitAttributes splitAttributesBuild = layoutDirection.build();
        Intrinsics.o(splitAttributesBuild, "build(...)");
        return splitAttributesBuild;
    }

    @qd.l
    public final JFunction2<SplitAttributesCalculatorParams, SplitAttributes> E(@qd.l final Function1<? super b4, z3> calculator) {
        Intrinsics.p(calculator, "calculator");
        return new JFunction2() { // from class: androidx.window.embedding.o
            @Override // androidx.window.reflection.JFunction2
            public final Object apply(Object obj) {
                return x.F(this.f64587a, calculator, (SplitAttributesCalculatorParams) obj);
            }
        };
    }

    @qd.l
    public final SplitPinRule K(@qd.l final Context context, @qd.l final i4 splitPinRule) {
        Intrinsics.p(context, "context");
        Intrinsics.p(splitPinRule, "splitPinRule");
        androidx.window.h.f64717b.a().e(5);
        SplitPinRule.Builder builder = new SplitPinRule.Builder(D(splitPinRule.e()), new Predicate2() { // from class: androidx.window.embedding.n
            @Override // androidx.window.reflection.Predicate2
            public final boolean test(Object obj) {
                return x.L(splitPinRule, context, (WindowMetrics) obj);
            }
        });
        builder.setSticky(splitPinRule.k());
        String strA = splitPinRule.a();
        if (strA == null) {
            strA = f64655f.a(splitPinRule);
        }
        builder.setTag(strA);
        SplitPinRule splitPinRuleBuild = builder.build();
        Intrinsics.o(splitPinRuleBuild, "build(...)");
        return splitPinRuleBuild;
    }

    @androidx.window.c(version = 6)
    @qd.l
    public final l T(@qd.m DividerAttributes dividerAttributes) {
        androidx.window.h.f64717b.a().e(6);
        if (dividerAttributes == null) {
            return l.f64533e;
        }
        int dividerType = dividerAttributes.getDividerType();
        if (dividerType == 1) {
            l.e.a aVar = new l.e.a();
            aVar.c(dividerAttributes.getWidthDp());
            aVar.b(dividerAttributes.getDividerColor());
            return aVar.a();
        }
        if (dividerType != 2) {
            dividerAttributes.toString();
            l.e.a aVar2 = new l.e.a();
            aVar2.c(dividerAttributes.getWidthDp());
            aVar2.b(dividerAttributes.getDividerColor());
            return aVar2.a();
        }
        l.d.a aVar3 = new l.d.a();
        aVar3.e(dividerAttributes.getWidthDp());
        aVar3.b(dividerAttributes.getDividerColor());
        aVar3.c((dividerAttributes.getPrimaryMinRatio() == -1.0f && dividerAttributes.getPrimaryMaxRatio() == -1.0f) ? l.c.f64541b : new l.c.C0631c(dividerAttributes.getPrimaryMinRatio(), dividerAttributes.getPrimaryMaxRatio()));
        aVar3.d(p() >= 7 && dividerAttributes.isDraggingToFullscreenAllowed());
        return aVar3.a();
    }

    @androidx.window.c(version = 6)
    @qd.m
    public final DividerAttributes W(@qd.l l dividerAttributes) {
        int i10;
        Intrinsics.p(dividerAttributes, "dividerAttributes");
        androidx.window.h.f64717b.a().e(6);
        if (dividerAttributes == l.f64533e) {
            return null;
        }
        if (dividerAttributes instanceof l.e) {
            i10 = 1;
        } else {
            if (!(dividerAttributes instanceof l.d)) {
                throw new IllegalArgumentException("Unknown divider attributes " + dividerAttributes);
            }
            i10 = 2;
        }
        DividerAttributes.Builder widthDp = new DividerAttributes.Builder(i10).setDividerColor(dividerAttributes.a()).setWidthDp(dividerAttributes.b());
        Intrinsics.o(widthDp, "setWidthDp(...)");
        if (dividerAttributes instanceof l.d) {
            l.d dVar = (l.d) dividerAttributes;
            if (dVar.c() instanceof l.c.C0631c) {
                widthDp.setPrimaryMinRatio(((l.c.C0631c) dVar.c()).b()).setPrimaryMaxRatio(((l.c.C0631c) dVar.c()).a());
            }
            if (p() >= 7) {
                widthDp.setDraggingToFullscreenAllowed(dVar.d());
            }
        }
        if (p() == 7 && dividerAttributes.b() == 0) {
            widthDp.setWidthDp(1);
        }
        return widthDp.build();
    }

    @qd.l
    public final WindowAttributes X() {
        androidx.window.h.f64717b.a().e(5);
        r0 r0Var = this.f64663e;
        return new WindowAttributes(Intrinsics.g(r0Var != null ? r0Var.a() : null, r0.b.f64615d) ? 1 : 2);
    }

    @qd.m
    public final r0 n() {
        return this.f64663e;
    }

    public final void q(@qd.m r0 r0Var) {
        this.f64663e = r0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0049  */
    @qd.l
    @SuppressLint({"NewApi"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final b4 r(@qd.l SplitAttributesCalculatorParams params) {
        String splitRuleTag;
        Intrinsics.p(params, "params");
        WindowMetrics parentWindowMetrics = params.getParentWindowMetrics();
        Intrinsics.o(parentWindowMetrics, "getParentWindowMetrics(...)");
        Configuration parentConfiguration = params.getParentConfiguration();
        Intrinsics.o(parentConfiguration, "getParentConfiguration(...)");
        WindowLayoutInfo parentWindowLayoutInfo = params.getParentWindowLayoutInfo();
        Intrinsics.o(parentWindowLayoutInfo, "getParentWindowLayoutInfo(...)");
        SplitAttributes defaultSplitAttributes = params.getDefaultSplitAttributes();
        Intrinsics.o(defaultSplitAttributes, "getDefaultSplitAttributes(...)");
        boolean zAreDefaultConstraintsSatisfied = params.areDefaultConstraintsSatisfied();
        if (params.getSplitRuleTag() != null) {
            a aVar = f64655f;
            String splitRuleTag2 = params.getSplitRuleTag();
            Intrinsics.m(splitRuleTag2);
            splitRuleTag = aVar.d(splitRuleTag2) ? null : params.getSplitRuleTag();
        }
        String str = splitRuleTag;
        androidx.window.layout.w wVarI = androidx.window.layout.z.f64861a.i(parentWindowMetrics, androidx.window.layout.util.l.f64847a.a().b(parentConfiguration, parentWindowMetrics));
        return new b4(wVarI, parentConfiguration, androidx.window.layout.adapter.extensions.h.f64738a.c(wVarI, parentWindowLayoutInfo), x(defaultSplitAttributes), zAreDefaultConstraintsSatisfied, str);
    }

    @qd.l
    public final List<f4> t(@qd.l List<? extends SplitInfo> splitInfoList) {
        Intrinsics.p(splitInfoList, "splitInfoList");
        List<? extends SplitInfo> list = splitInfoList;
        ArrayList arrayList = new ArrayList(CollectionsKt.d0(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(s((SplitInfo) it.next()));
        }
        return arrayList;
    }

    @qd.l
    public final Set<EmbeddingRule> u(@qd.l Context context, @qd.l Set<? extends t0> rules) {
        SplitPairRule splitPairRuleZ;
        Intrinsics.p(context, "context");
        Intrinsics.p(rules, "rules");
        Class clsC = this.f64659a.c();
        if (clsC == null) {
            return EmptySet.f107857a;
        }
        Set<? extends t0> set = rules;
        ArrayList arrayList = new ArrayList(CollectionsKt.d0(set, 10));
        for (t0 t0Var : set) {
            if (t0Var instanceof h4) {
                splitPairRuleZ = G(context, (h4) t0Var, clsC);
            } else if (t0Var instanceof j4) {
                splitPairRuleZ = M(context, (j4) t0Var, clsC);
            } else {
                if (!(t0Var instanceof g)) {
                    throw new IllegalArgumentException("Unsupported rule type");
                }
                splitPairRuleZ = z((g) t0Var, clsC);
            }
            arrayList.add((EmbeddingRule) splitPairRuleZ);
        }
        return CollectionsKt.f6(arrayList);
    }

    @qd.l
    public final h v(@qd.l ActivityStack activityStack) {
        Intrinsics.p(activityStack, "activityStack");
        int iP = p();
        if (1 <= iP && iP < 5) {
            return this.f64660b.r(activityStack);
        }
        List activities = activityStack.getActivities();
        Intrinsics.o(activities, "getActivities(...)");
        return new h(activities, activityStack.isEmpty(), activityStack.getActivityStackToken());
    }

    @androidx.window.c(version = 8)
    @qd.l
    @SuppressLint({"NewApi"})
    public final k1 w(@qd.l ParentContainerInfo parentContainerInfo) {
        Intrinsics.p(parentContainerInfo, "parentContainerInfo");
        Configuration configuration = parentContainerInfo.getConfiguration();
        Intrinsics.o(configuration, "getConfiguration(...)");
        androidx.window.layout.util.l lVarA = androidx.window.layout.util.l.f64847a.a();
        Configuration configuration2 = parentContainerInfo.getConfiguration();
        Intrinsics.o(configuration2, "getConfiguration(...)");
        WindowMetrics windowMetrics = parentContainerInfo.getWindowMetrics();
        Intrinsics.o(windowMetrics, "getWindowMetrics(...)");
        float fB = lVarA.b(configuration2, windowMetrics);
        z.a aVar = androidx.window.layout.z.f64861a;
        WindowMetrics windowMetrics2 = parentContainerInfo.getWindowMetrics();
        Intrinsics.o(windowMetrics2, "getWindowMetrics(...)");
        androidx.window.layout.w wVarI = aVar.i(windowMetrics2, fB);
        androidx.window.core.c cVar = new androidx.window.core.c(wVarI.a());
        androidx.window.layout.adapter.extensions.h hVar = androidx.window.layout.adapter.extensions.h.f64738a;
        WindowLayoutInfo windowLayoutInfo = parentContainerInfo.getWindowLayoutInfo();
        Intrinsics.o(windowLayoutInfo, "getWindowLayoutInfo(...)");
        return new k1(cVar, hVar.c(wVarI, windowLayoutInfo), configuration, fB);
    }

    @qd.l
    public final z3 x(@qd.l SplitAttributes splitAttributes) {
        z3.d dVarC;
        z3.c cVar;
        Intrinsics.p(splitAttributes, "splitAttributes");
        z3.a aVar = new z3.a();
        SplitAttributes.SplitType.RatioSplitType splitType = splitAttributes.getSplitType();
        Intrinsics.o(splitType, "getSplitType(...)");
        if (splitType instanceof SplitAttributes.SplitType.HingeSplitType) {
            dVarC = z3.d.f64705f;
        } else if (splitType instanceof SplitAttributes.SplitType.ExpandContainersSplitType) {
            dVarC = z3.d.f64703d;
        } else {
            if (!(splitType instanceof SplitAttributes.SplitType.RatioSplitType)) {
                throw new IllegalArgumentException("Unknown split type: " + splitType);
            }
            dVarC = z3.d.f64702c.c(splitType.getRatio());
        }
        aVar.e(dVarC);
        int layoutDirection = splitAttributes.getLayoutDirection();
        if (layoutDirection == 0) {
            cVar = z3.c.f64696e;
        } else if (layoutDirection == 1) {
            cVar = z3.c.f64697f;
        } else if (layoutDirection == 3) {
            cVar = z3.c.f64695d;
        } else if (layoutDirection == 4) {
            cVar = z3.c.f64698g;
        } else {
            if (layoutDirection != 5) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("Unknown layout direction: ", layoutDirection));
            }
            cVar = z3.c.f64699h;
        }
        aVar.d(cVar);
        int iP = p();
        if (5 <= iP && iP < 7) {
            f0.b bVar = new f0.b();
            AnimationBackground animationBackground = splitAttributes.getAnimationBackground();
            Intrinsics.o(animationBackground, "getAnimationBackground(...)");
            bVar.b(R(animationBackground));
            aVar.b(bVar.a());
        }
        if (p() >= 7) {
            f0.b bVar2 = new f0.b();
            AnimationBackground animationBackground2 = splitAttributes.getAnimationParams().getAnimationBackground();
            Intrinsics.o(animationBackground2, "getAnimationBackground(...)");
            bVar2.b(R(animationBackground2));
            bVar2.e(S(splitAttributes.getAnimationParams().getOpenAnimationResId()));
            bVar2.d(S(splitAttributes.getAnimationParams().getCloseAnimationResId()));
            bVar2.c(S(splitAttributes.getAnimationParams().getChangeAnimationResId()));
            aVar.b(bVar2.a());
        }
        if (p() >= 6) {
            aVar.c(T(splitAttributes.getDividerAttributes()));
        }
        return aVar.a();
    }

    @qd.l
    public final List<h> y(@qd.l List<? extends ActivityStack> activityStacks) {
        Intrinsics.p(activityStacks, "activityStacks");
        List<? extends ActivityStack> list = activityStacks;
        ArrayList arrayList = new ArrayList(CollectionsKt.d0(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(v((ActivityStack) it.next()));
        }
        return arrayList;
    }
}