package androidx.constraintlayout.compose;

import androidx.compose.foundation.layout.f7;
import androidx.compose.runtime.a9;
import androidx.constraintlayout.compose.m0;
import androidx.constraintlayout.compose.t;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: ConstrainScope.kt */
/* JADX INFO: loaded from: classes2.dex */
@a9
@f7
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b7\b\u0007\u0018\u00002\u00020\u0001:\u00038+)B\u0019\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006JR\u0010\u0012\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\n2\b\b\u0003\u0010\u0010\u001a\u00020\u000fø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013JR\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\n2\b\b\u0002\u0010\u0018\u001a\u00020\n2\b\b\u0002\u0010\u0019\u001a\u00020\n2\b\b\u0002\u0010\u001a\u001a\u00020\n2\b\b\u0003\u0010\u0010\u001a\u00020\u000fø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u0094\u0001\u0010\u001f\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00142\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0017\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u0018\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u0019\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\n2\b\b\u0002\u0010\u001a\u001a\u00020\n2\b\b\u0003\u0010\u001d\u001a\u00020\u000f2\b\b\u0003\u0010\u001e\u001a\u00020\u000fø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010#\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u001f\u0010%\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020!2\b\b\u0003\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b%\u0010&J\u001f\u0010'\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020!2\b\b\u0003\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b'\u0010&J\u0015\u0010)\u001a\u00020\u00112\u0006\u0010(\u001a\u00020\u0007¢\u0006\u0004\b)\u0010*J\u0015\u0010+\u001a\u00020\u00112\u0006\u0010(\u001a\u00020\u0014¢\u0006\u0004\b+\u0010,J(\u0010/\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020!2\u0006\u0010-\u001a\u00020\u000f2\u0006\u0010.\u001a\u00020\nø\u0001\u0000¢\u0006\u0004\b/\u00100J\r\u00101\u001a\u00020\u0011¢\u0006\u0004\b1\u00102J\r\u00103\u001a\u00020\u0011¢\u0006\u0004\b3\u00102J\r\u00104\u001a\u00020\u0011¢\u0006\u0004\b4\u00102J\r\u00105\u001a\u00020\u0011¢\u0006\u0004\b5\u00102J\r\u00106\u001a\u00020\u0011¢\u0006\u0004\b6\u00102J\u0014\u00108\u001a\u000207*\u00020\nø\u0001\u0000¢\u0006\u0004\b8\u00109R\u001a\u0010\u0002\u001a\u00020\u00018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b8\u0010:\u001a\u0004\b;\u0010<R\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b+\u0010=\u001a\u0004\b>\u0010?R\u0017\u0010C\u001a\u00020!8\u0006¢\u0006\f\n\u0004\b)\u0010@\u001a\u0004\bA\u0010BR\u0017\u0010\b\u001a\u00020D8\u0006¢\u0006\f\n\u0004\b%\u0010E\u001a\u0004\bF\u0010GR\u0017\u0010J\u001a\u00020D8\u0006¢\u0006\f\n\u0004\bH\u0010E\u001a\u0004\bI\u0010GR\u0017\u0010\u0015\u001a\u00020K8\u0006¢\u0006\f\n\u0004\b#\u0010L\u001a\u0004\bM\u0010NR\u0017\u0010\t\u001a\u00020D8\u0006¢\u0006\f\n\u0004\b'\u0010E\u001a\u0004\bO\u0010GR\u0017\u0010R\u001a\u00020D8\u0006¢\u0006\f\n\u0004\bP\u0010E\u001a\u0004\bQ\u0010GR\u0017\u0010\u0016\u001a\u00020K8\u0006¢\u0006\f\n\u0004\b/\u0010L\u001a\u0004\bS\u0010NR\u0017\u0010X\u001a\u00020T8\u0006¢\u0006\f\n\u0004\b4\u0010U\u001a\u0004\bV\u0010WR+\u0010_\u001a\u0002072\u0006\u0010Y\u001a\u0002078F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b1\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R+\u0010b\u001a\u0002072\u0006\u0010Y\u001a\u0002078F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b3\u0010Z\u001a\u0004\b`\u0010\\\"\u0004\ba\u0010^R+\u0010i\u001a\u00020c2\u0006\u0010Y\u001a\u00020c8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bI\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR*\u0010o\u001a\u00020\u000f2\u0006\u0010j\u001a\u00020\u000f8\u0006@FX\u0087\u000e¢\u0006\u0012\n\u0004\bQ\u0010F\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR+\u0010s\u001a\u00020\u000f2\u0006\u0010Y\u001a\u00020\u000f8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bk\u0010p\u001a\u0004\bq\u0010l\"\u0004\br\u0010nR+\u0010v\u001a\u00020\u000f2\u0006\u0010Y\u001a\u00020\u000f8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bV\u0010p\u001a\u0004\bt\u0010l\"\u0004\bu\u0010nR+\u0010y\u001a\u00020\u000f2\u0006\u0010Y\u001a\u00020\u000f8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bS\u0010p\u001a\u0004\bw\u0010l\"\u0004\bx\u0010nR+\u0010|\u001a\u00020\u000f2\u0006\u0010Y\u001a\u00020\u000f8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b>\u0010p\u001a\u0004\bz\u0010l\"\u0004\b{\u0010nR+\u0010\u007f\u001a\u00020\u000f2\u0006\u0010Y\u001a\u00020\u000f8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bO\u0010p\u001a\u0004\b}\u0010l\"\u0004\b~\u0010nR5\u0010\u0083\u0001\u001a\u00020\n2\u0006\u0010Y\u001a\u00020\n8F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0015\n\u0005\b`\u0010\u0080\u0001\u001a\u0005\b\u0081\u0001\u0010l\"\u0005\b\u0082\u0001\u0010nR6\u0010\u0087\u0001\u001a\u00020\n2\u0006\u0010Y\u001a\u00020\n8F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0016\n\u0006\b\u0084\u0001\u0010\u0080\u0001\u001a\u0005\b\u0085\u0001\u0010l\"\u0005\b\u0086\u0001\u0010nR6\u0010\u008b\u0001\u001a\u00020\n2\u0006\u0010Y\u001a\u00020\n8F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0016\n\u0006\b\u0088\u0001\u0010\u0080\u0001\u001a\u0005\b\u0089\u0001\u0010l\"\u0005\b\u008a\u0001\u0010nR.\u0010\u008e\u0001\u001a\u00020\u000f2\u0006\u0010Y\u001a\u00020\u000f8F@FX\u0086\u008e\u0002¢\u0006\u0014\n\u0004\b;\u0010p\u001a\u0005\b\u008c\u0001\u0010l\"\u0005\b\u008d\u0001\u0010nR.\u0010\u0091\u0001\u001a\u00020\u000f2\u0006\u0010Y\u001a\u00020\u000f8F@FX\u0086\u008e\u0002¢\u0006\u0014\n\u0004\bA\u0010p\u001a\u0005\b\u008f\u0001\u0010l\"\u0005\b\u0090\u0001\u0010nR/\u0010\u0093\u0001\u001a\u00020\u000f2\u0006\u0010Y\u001a\u00020\u000f8F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u008c\u0001\u0010p\u001a\u0005\b\u0088\u0001\u0010l\"\u0005\b\u0092\u0001\u0010nR/\u0010\u0096\u0001\u001a\u00020\u000f2\u0006\u0010Y\u001a\u00020\u000f8F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u008f\u0001\u0010p\u001a\u0005\b\u0094\u0001\u0010l\"\u0005\b\u0095\u0001\u0010nR,\u0010\u001d\u001a\u00020\u000f2\u0006\u0010j\u001a\u00020\u000f8\u0006@FX\u0087\u000e¢\u0006\u0014\n\u0004\bw\u0010F\u001a\u0005\b\u0084\u0001\u0010l\"\u0005\b\u0097\u0001\u0010nR,\u0010\u001e\u001a\u00020\u000f2\u0006\u0010j\u001a\u00020\u000f8\u0006@FX\u0087\u000e¢\u0006\u0014\n\u0004\bz\u0010F\u001a\u0005\b\u0098\u0001\u0010l\"\u0005\b\u0099\u0001\u0010n\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u009a\u0001"}, d2 = {"Landroidx/constraintlayout/compose/p;", "", "id", "Landroidx/constraintlayout/core/parser/h;", "containerObject", "<init>", "(Ljava/lang/Object;Landroidx/constraintlayout/core/parser/h;)V", "Landroidx/constraintlayout/compose/t$c;", "start", "end", "Landroidx/compose/ui/unit/i;", "startMargin", "endMargin", "startGoneMargin", "endGoneMargin", "", "bias", "", "P", "(Landroidx/constraintlayout/compose/t$c;Landroidx/constraintlayout/compose/t$c;FFFFF)V", "Landroidx/constraintlayout/compose/t$b;", "top", "bottom", "topMargin", "bottomMargin", "topGoneMargin", "bottomGoneMargin", "O", "(Landroidx/constraintlayout/compose/t$b;Landroidx/constraintlayout/compose/t$b;FFFFF)V", "horizontalBias", "verticalBias", "S", "(Landroidx/constraintlayout/compose/t$c;Landroidx/constraintlayout/compose/t$b;Landroidx/constraintlayout/compose/t$c;Landroidx/constraintlayout/compose/t$b;FFFFFFFFFF)V", "Landroidx/constraintlayout/compose/q;", "other", "f", "(Landroidx/constraintlayout/compose/q;)V", "d", "(Landroidx/constraintlayout/compose/q;F)V", "g", "anchor", "c", "(Landroidx/constraintlayout/compose/t$c;)V", "b", "(Landroidx/constraintlayout/compose/t$b;)V", "angle", "distance", "i", "(Landroidx/constraintlayout/compose/q;FF)V", "k", "()V", "l", "j", "U", "V", "Landroidx/constraintlayout/compose/m0;", "a", "(F)Landroidx/constraintlayout/compose/m0;", "Ljava/lang/Object;", "w", "()Ljava/lang/Object;", "Landroidx/constraintlayout/core/parser/h;", "r", "()Landroidx/constraintlayout/core/parser/h;", "Landroidx/constraintlayout/compose/q;", "x", "()Landroidx/constraintlayout/compose/q;", "parent", "Landroidx/constraintlayout/compose/k3;", "Landroidx/constraintlayout/compose/k3;", "F", "()Landroidx/constraintlayout/compose/k3;", "e", "m", "absoluteLeft", "Landroidx/constraintlayout/compose/z0;", "Landroidx/constraintlayout/compose/z0;", "G", "()Landroidx/constraintlayout/compose/z0;", "s", "h", "n", "absoluteRight", "q", "Landroidx/constraintlayout/compose/i;", "Landroidx/constraintlayout/compose/i;", "p", "()Landroidx/constraintlayout/compose/i;", "baseline", "<set-?>", "Landroidx/constraintlayout/compose/p$a;", "N", "()Landroidx/constraintlayout/compose/m0;", "n0", "(Landroidx/constraintlayout/compose/m0;)V", "width", "t", "X", "height", "Landroidx/constraintlayout/compose/n3;", "Landroidx/constraintlayout/compose/p$d;", "M", "()Landroidx/constraintlayout/compose/n3;", "m0", "(Landroidx/constraintlayout/compose/n3;)V", "visibility", "value", "o", "()F", "W", "(F)V", "alpha", "Landroidx/constraintlayout/compose/p$c;", "D", "f0", "scaleX", "E", "g0", "scaleY", "A", "c0", "rotationX", "B", "d0", "rotationY", "C", "e0", "rotationZ", "Landroidx/constraintlayout/compose/p$b;", "H", "h0", "translationX", "u", "I", "i0", "translationY", "v", "J", "j0", "translationZ", "y", "a0", "pivotX", "z", "b0", "pivotY", "Z", "horizontalChainWeight", "L", "l0", "verticalChainWeight", "Y", "K", "k0", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConstrainScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConstrainScope.kt\nandroidx/constraintlayout/compose/ConstrainScope\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,482:1\n149#2:483\n149#2:484\n149#2:485\n149#2:486\n149#2:487\n149#2:488\n149#2:489\n149#2:490\n149#2:491\n149#2:492\n149#2:493\n149#2:494\n149#2:495\n149#2:496\n149#2:497\n149#2:498\n149#2:499\n149#2:500\n149#2:501\n*S KotlinDebug\n*F\n+ 1 ConstrainScope.kt\nandroidx/constraintlayout/compose/ConstrainScope\n*L\n119#1:483\n122#1:484\n125#1:485\n193#1:486\n194#1:487\n195#1:488\n196#1:489\n214#1:490\n215#1:491\n216#1:492\n217#1:493\n238#1:494\n239#1:495\n240#1:496\n241#1:497\n242#1:498\n243#1:499\n244#1:500\n245#1:501\n*E\n"})
public final class p {
    static final /* synthetic */ KProperty<Object>[] C = {f.a(p.class, "width", "getWidth()Landroidx/constraintlayout/compose/Dimension;", 0), f.a(p.class, "height", "getHeight()Landroidx/constraintlayout/compose/Dimension;", 0), f.a(p.class, "visibility", "getVisibility()Landroidx/constraintlayout/compose/Visibility;", 0), f.a(p.class, "scaleX", "getScaleX()F", 0), f.a(p.class, "scaleY", "getScaleY()F", 0), f.a(p.class, "rotationX", "getRotationX()F", 0), f.a(p.class, "rotationY", "getRotationY()F", 0), f.a(p.class, "rotationZ", "getRotationZ()F", 0), f.a(p.class, "translationX", "getTranslationX-D9Ej5fM()F", 0), f.a(p.class, "translationY", "getTranslationY-D9Ej5fM()F", 0), f.a(p.class, "translationZ", "getTranslationZ-D9Ej5fM()F", 0), f.a(p.class, "pivotX", "getPivotX()F", 0), f.a(p.class, "pivotY", "getPivotY()F", 0), f.a(p.class, "horizontalChainWeight", "getHorizontalChainWeight()F", 0), f.a(p.class, "verticalChainWeight", "getVerticalChainWeight()F", 0)};
    public static final int D = 0;

    @androidx.annotation.x(from = 0.0d, to = 1.0d)
    private float A;

    @androidx.annotation.x(from = 0.0d, to = 1.0d)
    private float B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Object f38220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.constraintlayout.core.parser.h f38221b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final q f38222c = new q("parent");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final k3 f38223d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final k3 f38224e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final z0 f38225f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final k3 f38226g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final k3 f38227h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final z0 f38228i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final i f38229j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final a f38230k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final a f38231l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private final d f38232m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @androidx.annotation.x(from = 0.0d, to = 1.0d)
    private float f38233n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private final c f38234o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private final c f38235p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private final c f38236q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private final c f38237r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private final c f38238s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private final b f38239t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    private final b f38240u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.l
    private final b f38241v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.l
    private final c f38242w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.l
    private final c f38243x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.l
    private final c f38244y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @qd.l
    private final c f38245z;

    /* JADX INFO: compiled from: ConstrainScope.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\u000b\u001a\u00020\n2\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/constraintlayout/compose/p$a;", "Lkotlin/properties/ObservableProperty;", "Landroidx/constraintlayout/compose/m0;", "initialValue", "<init>", "(Landroidx/constraintlayout/compose/p;Landroidx/constraintlayout/compose/m0;)V", "Lkotlin/reflect/KProperty;", "property", "oldValue", "newValue", "", "e", "(Lkotlin/reflect/KProperty;Landroidx/constraintlayout/compose/m0;Landroidx/constraintlayout/compose/m0;)V", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private final class a extends ObservableProperty<m0> {
        public a(@qd.l m0 m0Var) {
            super(m0Var);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // kotlin.properties.ObservableProperty
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void c(@qd.l KProperty<?> kProperty, @qd.l m0 m0Var, @qd.l m0 m0Var2) {
            androidx.constraintlayout.core.parser.h hVarR = p.this.r();
            String name = kProperty.getName();
            Intrinsics.n(m0Var2, "null cannot be cast to non-null type androidx.constraintlayout.compose.DimensionDescription");
            hVarR.x0(name, ((n0) m0Var2).a());
        }
    }

    /* JADX INFO: compiled from: ConstrainScope.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J.\u0010\r\u001a\u00020\f2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\b2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0002H\u0014ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0011"}, d2 = {"Landroidx/constraintlayout/compose/p$b;", "Lkotlin/properties/ObservableProperty;", "Landroidx/compose/ui/unit/i;", "initialValue", "", "nameOverride", "<init>", "(Landroidx/constraintlayout/compose/p;FLjava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lkotlin/reflect/KProperty;", "property", "oldValue", "newValue", "", "e", "(Lkotlin/reflect/KProperty;FF)V", "b", "Ljava/lang/String;", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private final class b extends ObservableProperty<androidx.compose.ui.unit.i> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.m
        private final String f38247b;

        public /* synthetic */ b(p pVar, float f10, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(f10, (i10 & 2) != 0 ? null : str);
        }

        @Override // kotlin.properties.ObservableProperty
        public /* bridge */ /* synthetic */ void c(KProperty kProperty, androidx.compose.ui.unit.i iVar, androidx.compose.ui.unit.i iVar2) {
            e(kProperty, iVar.u(), iVar2.u());
        }

        protected void e(@qd.l KProperty<?> kProperty, float f10, float f11) {
            if (Float.isNaN(f11)) {
                return;
            }
            androidx.constraintlayout.core.parser.h hVarR = p.this.r();
            String name = this.f38247b;
            if (name == null) {
                name = kProperty.getName();
            }
            hVarR.y0(name, f11);
        }

        public /* synthetic */ b(p pVar, float f10, String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(f10, str);
        }

        private b(float f10, String str) {
            super(androidx.compose.ui.unit.i.d(f10));
            this.f38247b = str;
        }
    }

    /* JADX INFO: compiled from: ConstrainScope.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J+\u0010\b\u001a\u00020\u00072\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"androidx/constraintlayout/compose/p$d", "Lkotlin/properties/ObservableProperty;", "Landroidx/constraintlayout/compose/n3;", "Lkotlin/reflect/KProperty;", "property", "oldValue", "newValue", "", "e", "(Lkotlin/reflect/KProperty;Landroidx/constraintlayout/compose/n3;Landroidx/constraintlayout/compose/n3;)V", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class d extends ObservableProperty<n3> {
        d(n3 n3Var) {
            super(n3Var);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // kotlin.properties.ObservableProperty
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void c(KProperty<?> kProperty, n3 n3Var, n3 n3Var2) {
            p.this.r().z0(kProperty.getName(), n3Var2.d());
        }
    }

    public p(@qd.l Object obj, @qd.l androidx.constraintlayout.core.parser.h hVar) {
        this.f38220a = obj;
        this.f38221b = hVar;
        this.f38223d = new f0(hVar, -2);
        this.f38224e = new f0(hVar, 0);
        this.f38225f = new s(hVar, 0);
        this.f38226g = new f0(hVar, -1);
        this.f38227h = new f0(hVar, 1);
        this.f38228i = new s(hVar, 1);
        this.f38229j = new r(hVar);
        m0.b bVar = m0.f38148a;
        this.f38230k = new a(bVar.d());
        this.f38231l = new a(bVar.d());
        n3.f38194b.getClass();
        this.f38232m = new d(n3.f38196d);
        this.f38233n = 1.0f;
        this.f38234o = new c(this, 1.0f, null, 2, null);
        int i10 = 2;
        DefaultConstructorMarker defaultConstructorMarker = null;
        String str = null;
        this.f38235p = new c(this, 1.0f, str, i10, defaultConstructorMarker);
        float f10 = 0.0f;
        this.f38236q = new c(this, f10, str, i10, defaultConstructorMarker);
        this.f38237r = new c(this, f10, str, i10, defaultConstructorMarker);
        this.f38238s = new c(this, f10, str, i10, defaultConstructorMarker);
        float f11 = 0;
        this.f38239t = new b(this, f11, null, 2, null);
        this.f38240u = new b(this, f11, null, 2, null);
        int i11 = 2;
        DefaultConstructorMarker defaultConstructorMarker2 = null;
        String str2 = null;
        this.f38241v = new b(this, f11, str2, i11, defaultConstructorMarker2);
        float f12 = 0.5f;
        this.f38242w = new c(this, f12, str2, i11, defaultConstructorMarker2);
        this.f38243x = new c(this, f12, str2, i11, defaultConstructorMarker2);
        this.f38244y = new c(Float.NaN, "hWeight");
        this.f38245z = new c(Float.NaN, "vWeight");
        this.A = 0.5f;
        this.B = 0.5f;
    }

    public static void Q(p pVar, t.b bVar, t.b bVar2, float f10, float f11, float f12, float f13, float f14, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            f10 = 0;
        }
        float f15 = f10;
        if ((i10 & 8) != 0) {
            f11 = 0;
        }
        float f16 = f11;
        if ((i10 & 16) != 0) {
            f12 = 0;
        }
        pVar.O(bVar, bVar2, f15, f16, f12, (i10 & 32) != 0 ? 0 : f13, (i10 & 64) != 0 ? 0.5f : f14);
    }

    public static void R(p pVar, t.c cVar, t.c cVar2, float f10, float f11, float f12, float f13, float f14, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            f10 = 0;
        }
        float f15 = f10;
        if ((i10 & 8) != 0) {
            f11 = 0;
        }
        float f16 = f11;
        if ((i10 & 16) != 0) {
            f12 = 0;
        }
        pVar.P(cVar, cVar2, f15, f16, f12, (i10 & 32) != 0 ? 0 : f13, (i10 & 64) != 0 ? 0.5f : f14);
    }

    public static void T(p pVar, t.c cVar, t.b bVar, t.c cVar2, t.b bVar2, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, int i10, Object obj) {
        pVar.S(cVar, bVar, cVar2, bVar2, (i10 & 16) != 0 ? 0 : f10, (i10 & 32) != 0 ? 0 : f11, (i10 & 64) != 0 ? 0 : f12, (i10 & 128) != 0 ? 0 : f13, (i10 & 256) != 0 ? 0 : f14, (i10 & 512) != 0 ? 0 : f15, (i10 & 1024) != 0 ? 0 : f16, (i10 & 2048) != 0 ? 0 : f17, (i10 & 4096) != 0 ? 0.5f : f18, (i10 & 8192) != 0 ? 0.5f : f19);
    }

    public static /* synthetic */ void e(p pVar, q qVar, float f10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f10 = 0.5f;
        }
        pVar.d(qVar, f10);
    }

    public static /* synthetic */ void h(p pVar, q qVar, float f10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f10 = 0.5f;
        }
        pVar.g(qVar, f10);
    }

    public final float A() {
        return this.f38236q.a(this, C[5]).floatValue();
    }

    public final float B() {
        return this.f38237r.a(this, C[6]).floatValue();
    }

    public final float C() {
        return this.f38238s.a(this, C[7]).floatValue();
    }

    public final float D() {
        return this.f38234o.a(this, C[3]).floatValue();
    }

    public final float E() {
        return this.f38235p.a(this, C[4]).floatValue();
    }

    @qd.l
    public final k3 F() {
        return this.f38223d;
    }

    @qd.l
    public final z0 G() {
        return this.f38225f;
    }

    public final float H() {
        return this.f38239t.a(this, C[8]).u();
    }

    public final float I() {
        return this.f38240u.a(this, C[9]).u();
    }

    public final float J() {
        return this.f38241v.a(this, C[10]).u();
    }

    public final float K() {
        return this.B;
    }

    public final float L() {
        return this.f38245z.a(this, C[14]).floatValue();
    }

    @qd.l
    public final n3 M() {
        return this.f38232m.a(this, C[2]);
    }

    @qd.l
    public final m0 N() {
        return this.f38230k.a(this, C[0]);
    }

    public final void O(@qd.l t.b bVar, @qd.l t.b bVar2, float f10, float f11, float f12, float f13, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f14) {
        this.f38225f.b(bVar, f10, f12);
        this.f38228i.b(bVar2, f11, f13);
        this.f38221b.y0("vBias", f14);
    }

    public final void P(@qd.l t.c cVar, @qd.l t.c cVar2, float f10, float f11, float f12, float f13, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f14) {
        this.f38223d.a(cVar, f10, f12);
        this.f38226g.a(cVar2, f11, f13);
        this.f38221b.y0("hRtlBias", f14);
    }

    public final void S(@qd.l t.c cVar, @qd.l t.b bVar, @qd.l t.c cVar2, @qd.l t.b bVar2, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f18, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f19) {
        P(cVar, cVar2, f10, f12, f14, f16, f18);
        O(bVar, bVar2, f11, f13, f15, f17, f19);
    }

    public final void U() {
        m0.b bVar = m0.f38148a;
        n0(bVar.d());
        X(bVar.d());
    }

    public final void V() {
        this.f38221b.A0("alpha");
        this.f38221b.A0("scaleX");
        this.f38221b.A0("scaleY");
        this.f38221b.A0("rotationX");
        this.f38221b.A0("rotationY");
        this.f38221b.A0("rotationZ");
        this.f38221b.A0("translationX");
        this.f38221b.A0("translationY");
        this.f38221b.A0("translationZ");
        this.f38221b.A0("pivotX");
        this.f38221b.A0("pivotY");
    }

    public final void W(float f10) {
        this.f38233n = f10;
        if (Float.isNaN(f10)) {
            return;
        }
        this.f38221b.y0("alpha", f10);
    }

    public final void X(@qd.l m0 m0Var) {
        this.f38231l.b(this, C[1], m0Var);
    }

    public final void Y(float f10) {
        this.A = f10;
        if (Float.isNaN(f10)) {
            return;
        }
        this.f38221b.y0("hBias", f10);
    }

    public final void Z(float f10) {
        this.f38244y.b(this, C[13], Float.valueOf(f10));
    }

    @qd.l
    public final m0 a(float f10) {
        return m0.f38148a.h(f10);
    }

    public final void a0(float f10) {
        this.f38242w.b(this, C[11], Float.valueOf(f10));
    }

    public final void b(@qd.l t.b bVar) {
        Q(this, bVar, bVar, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, org.objectweb.asm.w.f117690k2, null);
    }

    public final void b0(float f10) {
        this.f38243x.b(this, C[12], Float.valueOf(f10));
    }

    public final void c(@qd.l t.c cVar) {
        R(this, cVar, cVar, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, org.objectweb.asm.w.f117690k2, null);
    }

    public final void c0(float f10) {
        this.f38236q.b(this, C[5], Float.valueOf(f10));
    }

    public final void d(@qd.l q qVar, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f10) {
        R(this, qVar.o(), qVar.m(), 0.0f, 0.0f, 0.0f, 0.0f, f10, 60, null);
    }

    public final void d0(float f10) {
        this.f38237r.b(this, C[6], Float.valueOf(f10));
    }

    public final void e0(float f10) {
        this.f38238s.b(this, C[7], Float.valueOf(f10));
    }

    public final void f(@qd.l q qVar) {
        T(this, qVar.o(), qVar.q(), qVar.m(), qVar.k(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 16368, null);
    }

    public final void f0(float f10) {
        this.f38234o.b(this, C[3], Float.valueOf(f10));
    }

    public final void g(@qd.l q qVar, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f10) {
        Q(this, qVar.q(), qVar.k(), 0.0f, 0.0f, 0.0f, 0.0f, f10, 60, null);
    }

    public final void g0(float f10) {
        this.f38235p.b(this, C[4], Float.valueOf(f10));
    }

    public final void h0(float f10) {
        this.f38239t.b(this, C[8], androidx.compose.ui.unit.i.d(f10));
    }

    public final void i(@qd.l q qVar, float f10, float f11) {
        androidx.constraintlayout.core.parser.a aVar = new androidx.constraintlayout.core.parser.a(new char[0]);
        aVar.Q(androidx.constraintlayout.core.parser.j.S(qVar.c().toString()));
        aVar.Q(new androidx.constraintlayout.core.parser.g(f10));
        aVar.Q(new androidx.constraintlayout.core.parser.g(f11));
        this.f38221b.x0("circular", aVar);
    }

    public final void i0(float f10) {
        this.f38240u.b(this, C[9], androidx.compose.ui.unit.i.d(f10));
    }

    public final void j() {
        k();
        l();
        this.f38221b.A0("circular");
    }

    public final void j0(float f10) {
        this.f38241v.b(this, C[10], androidx.compose.ui.unit.i.d(f10));
    }

    public final void k() {
        this.f38221b.A0("left");
        this.f38221b.A0("right");
        this.f38221b.A0("start");
        this.f38221b.A0("end");
    }

    public final void k0(float f10) {
        this.B = f10;
        if (Float.isNaN(f10)) {
            return;
        }
        this.f38221b.y0("vBias", f10);
    }

    public final void l() {
        this.f38221b.A0("top");
        this.f38221b.A0("bottom");
        this.f38221b.A0("baseline");
    }

    public final void l0(float f10) {
        this.f38245z.b(this, C[14], Float.valueOf(f10));
    }

    @qd.l
    public final k3 m() {
        return this.f38224e;
    }

    public final void m0(@qd.l n3 n3Var) {
        this.f38232m.b(this, C[2], n3Var);
    }

    @qd.l
    public final k3 n() {
        return this.f38227h;
    }

    public final void n0(@qd.l m0 m0Var) {
        this.f38230k.b(this, C[0], m0Var);
    }

    public final float o() {
        return this.f38233n;
    }

    @qd.l
    public final i p() {
        return this.f38229j;
    }

    @qd.l
    public final z0 q() {
        return this.f38228i;
    }

    @qd.l
    public final androidx.constraintlayout.core.parser.h r() {
        return this.f38221b;
    }

    @qd.l
    public final k3 s() {
        return this.f38226g;
    }

    @qd.l
    public final m0 t() {
        return this.f38231l.a(this, C[1]);
    }

    public final float u() {
        return this.A;
    }

    public final float v() {
        return this.f38244y.a(this, C[13]).floatValue();
    }

    @qd.l
    public final Object w() {
        return this.f38220a;
    }

    @qd.l
    public final q x() {
        return this.f38222c;
    }

    public final float y() {
        return this.f38242w.a(this, C[11]).floatValue();
    }

    public final float z() {
        return this.f38243x.a(this, C[12]).floatValue();
    }

    /* JADX INFO: compiled from: ConstrainScope.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\r\u001a\u00020\f2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\b2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Landroidx/constraintlayout/compose/p$c;", "Lkotlin/properties/ObservableProperty;", "", "initialValue", "", "nameOverride", "<init>", "(Landroidx/constraintlayout/compose/p;FLjava/lang/String;)V", "Lkotlin/reflect/KProperty;", "property", "oldValue", "newValue", "", "e", "(Lkotlin/reflect/KProperty;FF)V", "b", "Ljava/lang/String;", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private final class c extends ObservableProperty<Float> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.m
        private final String f38249b;

        public c(float f10, @qd.m String str) {
            super(Float.valueOf(f10));
            this.f38249b = str;
        }

        @Override // kotlin.properties.ObservableProperty
        public /* bridge */ /* synthetic */ void c(KProperty kProperty, Float f10, Float f11) {
            e(kProperty, f10.floatValue(), f11.floatValue());
        }

        protected void e(@qd.l KProperty<?> kProperty, float f10, float f11) {
            if (Float.isNaN(f11)) {
                return;
            }
            androidx.constraintlayout.core.parser.h hVarR = p.this.r();
            String name = this.f38249b;
            if (name == null) {
                name = kProperty.getName();
            }
            hVarR.y0(name, f11);
        }

        public /* synthetic */ c(p pVar, float f10, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(f10, (i10 & 2) != 0 ? null : str);
        }
    }
}