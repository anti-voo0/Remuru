package androidx.compose.ui.graphics.vector;

import androidx.compose.animation.core.r1;
import androidx.compose.animation.v0;
import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.z2;
import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.graphics.n1;
import androidx.compose.ui.graphics.x1;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ImageVector.kt */
/* JADX INFO: loaded from: classes2.dex */
@z2
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b!\b\u0007\u0018\u0000 -2\u00020\u0001:\u0002\u001b\u001fB[\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\u00102\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b$\u0010\"R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b%\u0010 \u001a\u0004\b&\u0010\"R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b$\u0010 \u001a\u0004\b'\u0010\"R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b!\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u001d\u0010/\u001a\u0004\b0\u0010\u001aR\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b)\u00101\u001a\u0004\b%\u00102R\u001a\u0010\u0013\u001a\u00020\u00128\u0000X\u0080\u0004¢\u0006\f\n\u0004\b0\u0010/\u001a\u0004\b+\u0010\u001a¨\u00063"}, d2 = {"Landroidx/compose/ui/graphics/vector/d;", "", "", "name", "Landroidx/compose/ui/unit/i;", "defaultWidth", "defaultHeight", "", "viewportWidth", "viewportHeight", "Landroidx/compose/ui/graphics/vector/r;", "root", "Landroidx/compose/ui/graphics/h2;", "tintColor", "Landroidx/compose/ui/graphics/n1;", "tintBlendMode", "", "autoMirror", "", "genId", "<init>", "(Ljava/lang/String;FFFFLandroidx/compose/ui/graphics/vector/r;JIZILkotlin/jvm/internal/DefaultConstructorMarker;)V", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "a", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "b", "F", "f", "()F", "c", "e", "d", "m", "l", "Landroidx/compose/ui/graphics/vector/r;", "i", "()Landroidx/compose/ui/graphics/vector/r;", "g", "J", "k", "()J", "I", "j", "Z", "()Z", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nImageVector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageVector.kt\nandroidx/compose/ui/graphics/vector/ImageVector\n+ 2 Synchronization.android.kt\nandroidx/compose/ui/platform/Synchronization_androidKt\n*L\n1#1,705:1\n26#2:706\n*S KotlinDebug\n*F\n+ 1 ImageVector.kt\nandroidx/compose/ui/graphics/vector/ImageVector\n*L\n381#1:706\n*E\n"})
public final class d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    public static final b f33097k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f33098l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static int f33099m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private static final Object f33100n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final String f33101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f33102b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f33103c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f33104d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f33105e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final r f33106f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f33107g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f33108h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f33109i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f33110j;

    /* JADX INFO: compiled from: ImageVector.kt */
    @Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001:\u0001$BO\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011BG\b\u0017\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0018\u001a\u00020\u0017*\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019Jm\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u001a\u001a\u00020\u00072\b\b\u0002\u0010\u001b\u001a\u00020\u00072\b\b\u0002\u0010\u001c\u001a\u00020\u00072\b\b\u0002\u0010\u001d\u001a\u00020\u00072\b\b\u0002\u0010\u001e\u001a\u00020\u00072\b\b\u0002\u0010\u001f\u001a\u00020\u00072\b\b\u0002\u0010 \u001a\u00020\u00072\u000e\b\u0002\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u0000¢\u0006\u0004\b&\u0010'J¡\u0001\u00109\u001a\u00020\u00002\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\"0!2\b\b\u0002\u0010*\u001a\u00020)2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010,\u001a\u0004\u0018\u00010+2\b\b\u0002\u0010-\u001a\u00020\u00072\n\b\u0002\u0010.\u001a\u0004\u0018\u00010+2\b\b\u0002\u0010/\u001a\u00020\u00072\b\b\u0002\u00100\u001a\u00020\u00072\b\b\u0002\u00102\u001a\u0002012\b\b\u0002\u00104\u001a\u0002032\b\b\u0002\u00105\u001a\u00020\u00072\b\b\u0002\u00106\u001a\u00020\u00072\b\b\u0002\u00107\u001a\u00020\u00072\b\b\u0002\u00108\u001a\u00020\u0007¢\u0006\u0004\b9\u0010:J\r\u0010<\u001a\u00020;¢\u0006\u0004\b<\u0010=R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010>R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010@R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010@R\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010@R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010BR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010CR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010DR$\u0010I\u001a\u0012\u0012\u0004\u0012\u00020\u00160Ej\b\u0012\u0004\u0012\u00020\u0016`F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010L\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010N\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010DR\u0014\u0010P\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bG\u0010O¨\u0006Q"}, d2 = {"Landroidx/compose/ui/graphics/vector/d$a;", "", "", "name", "Landroidx/compose/ui/unit/i;", "defaultWidth", "defaultHeight", "", "viewportWidth", "viewportHeight", "Landroidx/compose/ui/graphics/h2;", "tintColor", "Landroidx/compose/ui/graphics/n1;", "tintBlendMode", "", "autoMirror", "<init>", "(Ljava/lang/String;FFFFJIZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "(Ljava/lang/String;FFFFJILkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "h", "()V", "Landroidx/compose/ui/graphics/vector/d$a$a;", "Landroidx/compose/ui/graphics/vector/r;", "e", "(Landroidx/compose/ui/graphics/vector/d$a$a;)Landroidx/compose/ui/graphics/vector/r;", "rotate", "pivotX", "pivotY", "scaleX", "scaleY", "translationX", "translationY", "", "Landroidx/compose/ui/graphics/vector/h;", "clipPathData", "a", "(Ljava/lang/String;FFFFFFFLjava/util/List;)Landroidx/compose/ui/graphics/vector/d$a;", "g", "()Landroidx/compose/ui/graphics/vector/d$a;", "pathData", "Landroidx/compose/ui/graphics/f4;", "pathFillType", "Landroidx/compose/ui/graphics/x1;", "fill", "fillAlpha", "stroke", "strokeAlpha", "strokeLineWidth", "Landroidx/compose/ui/graphics/n5;", "strokeLineCap", "Landroidx/compose/ui/graphics/o5;", "strokeLineJoin", "strokeLineMiter", "trimPathStart", "trimPathEnd", "trimPathOffset", "c", "(Ljava/util/List;ILjava/lang/String;Landroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/x1;FFIIFFFF)Landroidx/compose/ui/graphics/vector/d$a;", "Landroidx/compose/ui/graphics/vector/d;", "f", "()Landroidx/compose/ui/graphics/vector/d;", "Ljava/lang/String;", "b", "F", "d", "J", "I", "Z", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "i", "Ljava/util/ArrayList;", "nodes", "j", "Landroidx/compose/ui/graphics/vector/d$a$a;", "root", "k", "isConsumed", "()Landroidx/compose/ui/graphics/vector/d$a$a;", "currentGroup", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 0)
    @SourceDebugExtension({"SMAP\nImageVector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageVector.kt\nandroidx/compose/ui/graphics/vector/ImageVector$Builder\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,705:1\n57#2,4:706\n*S KotlinDebug\n*F\n+ 1 ImageVector.kt\nandroidx/compose/ui/graphics/vector/ImageVector$Builder\n*L\n337#1:706,4\n*E\n"})
    public static final class a {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final int f33111l = 8;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final String f33112a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final float f33113b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final float f33114c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f33115d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float f33116e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f33117f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f33118g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f33119h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @qd.l
        private final ArrayList<C0239a> f33120i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @qd.l
        private C0239a f33121j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f33122k;

        /* JADX INFO: renamed from: androidx.compose.ui.graphics.vector.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ImageVector.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b!\b\u0002\u0018\u00002\u00020\u0001Bw\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u001b\u001a\u0004\b \u0010\u001d\"\u0004\b!\u0010\u001fR\"\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u001b\u001a\u0004\b\"\u0010\u001d\"\u0004\b#\u0010\u001fR\"\u0010\b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001b\u001a\u0004\b$\u0010\u001d\"\u0004\b%\u0010\u001fR\"\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001b\u001a\u0004\b&\u0010\u001d\"\u0004\b'\u0010\u001fR\"\u0010\n\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001b\u001a\u0004\b(\u0010\u001d\"\u0004\b)\u0010\u001fR\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010\u001b\u001a\u0004\b*\u0010\u001d\"\u0004\b+\u0010\u001fR(\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010,\u001a\u0004\b\u001a\u0010-\"\u0004\b.\u0010/R(\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010,\u001a\u0004\b\u0014\u0010-\"\u0004\b0\u0010/¨\u00061"}, d2 = {"Landroidx/compose/ui/graphics/vector/d$a$a;", "", "", "name", "", "rotate", "pivotX", "pivotY", "scaleX", "scaleY", "translationX", "translationY", "", "Landroidx/compose/ui/graphics/vector/h;", "clipPathData", "", "Landroidx/compose/ui/graphics/vector/t;", "children", "<init>", "(Ljava/lang/String;FFFFFFFLjava/util/List;Ljava/util/List;)V", "a", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "m", "(Ljava/lang/String;)V", "b", "F", "f", "()F", "p", "(F)V", "d", "n", "e", "o", "g", "q", "h", "r", "i", "s", "j", "t", "Ljava/util/List;", "()Ljava/util/List;", "l", "(Ljava/util/List;)V", "k", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
        private static final class C0239a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @qd.l
            private String f33123a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private float f33124b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private float f33125c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private float f33126d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private float f33127e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private float f33128f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private float f33129g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private float f33130h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            @qd.l
            private List<? extends h> f33131i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            @qd.l
            private List<t> f33132j;

            public C0239a() {
                this(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, 1023, null);
            }

            @qd.l
            public final List<t> a() {
                return this.f33132j;
            }

            @qd.l
            public final List<h> b() {
                return this.f33131i;
            }

            @qd.l
            public final String c() {
                return this.f33123a;
            }

            public final float d() {
                return this.f33125c;
            }

            public final float e() {
                return this.f33126d;
            }

            public final float f() {
                return this.f33124b;
            }

            public final float g() {
                return this.f33127e;
            }

            public final float h() {
                return this.f33128f;
            }

            public final float i() {
                return this.f33129g;
            }

            public final float j() {
                return this.f33130h;
            }

            public final void k(@qd.l List<t> list) {
                this.f33132j = list;
            }

            public final void l(@qd.l List<? extends h> list) {
                this.f33131i = list;
            }

            public final void m(@qd.l String str) {
                this.f33123a = str;
            }

            public final void n(float f10) {
                this.f33125c = f10;
            }

            public final void o(float f10) {
                this.f33126d = f10;
            }

            public final void p(float f10) {
                this.f33124b = f10;
            }

            public final void q(float f10) {
                this.f33127e = f10;
            }

            public final void r(float f10) {
                this.f33128f = f10;
            }

            public final void s(float f10) {
                this.f33129g = f10;
            }

            public final void t(float f10) {
                this.f33130h = f10;
            }

            public C0239a(@qd.l String str, float f10, float f11, float f12, float f13, float f14, float f15, float f16, @qd.l List<? extends h> list, @qd.l List<t> list2) {
                this.f33123a = str;
                this.f33124b = f10;
                this.f33125c = f11;
                this.f33126d = f12;
                this.f33127e = f13;
                this.f33128f = f14;
                this.f33129g = f15;
                this.f33130h = f16;
                this.f33131i = list;
                this.f33132j = list2;
            }

            public /* synthetic */ C0239a(String str, float f10, float f11, float f12, float f13, float f14, float f15, float f16, List list, List list2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? 0.0f : f10, (i10 & 4) != 0 ? 0.0f : f11, (i10 & 8) != 0 ? 0.0f : f12, (i10 & 16) != 0 ? 1.0f : f13, (i10 & 32) != 0 ? 1.0f : f14, (i10 & 64) != 0 ? 0.0f : f15, (i10 & 128) != 0 ? 0.0f : f16, (i10 & 256) != 0 ? s.h() : list, (i10 & 512) != 0 ? new ArrayList() : list2);
            }
        }

        private a(String str, float f10, float f11, float f12, float f13, long j10, int i10) {
            this(str, f10, f11, f12, f13, j10, i10, false);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ a b(a aVar, String str, float f10, float f11, float f12, float f13, float f14, float f15, float f16, List list, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = "";
            }
            if ((i10 & 2) != 0) {
                f10 = 0.0f;
            }
            if ((i10 & 4) != 0) {
                f11 = 0.0f;
            }
            if ((i10 & 8) != 0) {
                f12 = 0.0f;
            }
            if ((i10 & 16) != 0) {
                f13 = 1.0f;
            }
            if ((i10 & 32) != 0) {
                f14 = 1.0f;
            }
            if ((i10 & 64) != 0) {
                f15 = 0.0f;
            }
            if ((i10 & 128) != 0) {
                f16 = 0.0f;
            }
            if ((i10 & 256) != 0) {
                list = s.h();
            }
            float f17 = f16;
            List list2 = list;
            float f18 = f15;
            float f19 = f13;
            float f20 = f11;
            String str2 = str;
            aVar.a(str2, f10, f20, f12, f19, f14, f18, f17, list2);
            return aVar;
        }

        public static /* synthetic */ a d(a aVar, List list, int i10, String str, x1 x1Var, float f10, x1 x1Var2, float f11, float f12, int i11, int i12, float f13, float f14, float f15, float f16, int i13, Object obj) {
            aVar.c(list, (i13 & 2) != 0 ? s.c() : i10, (i13 & 4) != 0 ? "" : str, (i13 & 8) != 0 ? null : x1Var, (i13 & 16) != 0 ? 1.0f : f10, (i13 & 32) == 0 ? x1Var2 : null, (i13 & 64) != 0 ? 1.0f : f11, (i13 & 128) != 0 ? 0.0f : f12, (i13 & 256) != 0 ? s.d() : i11, (i13 & 512) != 0 ? s.e() : i12, (i13 & 1024) != 0 ? 4.0f : f13, (i13 & 2048) != 0 ? 0.0f : f14, (i13 & 4096) == 0 ? f15 : 1.0f, (i13 & 8192) != 0 ? 0.0f : f16);
            return aVar;
        }

        private final r e(C0239a c0239a) {
            return new r(c0239a.c(), c0239a.f(), c0239a.d(), c0239a.e(), c0239a.g(), c0239a.h(), c0239a.i(), c0239a.j(), c0239a.b(), c0239a.a());
        }

        private final void h() {
            if (this.f33122k) {
                u0.a.i("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
            }
        }

        private final C0239a i() {
            return (C0239a) e.h(this.f33120i);
        }

        @qd.l
        public final a a(@qd.l String str, float f10, float f11, float f12, float f13, float f14, float f15, float f16, @qd.l List<? extends h> list) {
            h();
            this.f33120i.add(new C0239a(str, f10, f11, f12, f13, f14, f15, f16, list, null, 512, null));
            return this;
        }

        @qd.l
        public final a c(@qd.l List<? extends h> list, int i10, @qd.l String str, @qd.m x1 x1Var, float f10, @qd.m x1 x1Var2, float f11, float f12, int i11, int i12, float f13, float f14, float f15, float f16) {
            h();
            i().a().add(new w(str, list, i10, x1Var, f10, x1Var2, f11, f12, i11, i12, f13, f14, f15, f16, null));
            return this;
        }

        @qd.l
        public final d f() {
            h();
            while (this.f33120i.size() > 1) {
                g();
            }
            d dVar = new d(this.f33112a, this.f33113b, this.f33114c, this.f33115d, this.f33116e, e(this.f33121j), this.f33117f, this.f33118g, this.f33119h, 0, 512, null);
            this.f33122k = true;
            return dVar;
        }

        @qd.l
        public final a g() {
            h();
            i().a().add(e((C0239a) e.i(this.f33120i)));
            return this;
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "Replace with ImageVector.Builder that consumes an optional auto mirror parameter", replaceWith = @ReplaceWith(expression = "Builder(name, defaultWidth, defaultHeight, viewportWidth, viewportHeight, tintColor, tintBlendMode, false)", imports = {"androidx.compose.ui.graphics.vector"}))
        public a(String str, float f10, float f11, float f12, float f13, long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, f10, f11, f12, f13, j10, i10, false);
        }

        public /* synthetic */ a(String str, float f10, float f11, float f12, float f13, long j10, int i10, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, f10, f11, f12, f13, j10, i10, z10);
        }

        private a(String str, float f10, float f11, float f12, float f13, long j10, int i10, boolean z10) {
            this.f33112a = str;
            this.f33113b = f10;
            this.f33114c = f11;
            this.f33115d = f12;
            this.f33116e = f13;
            this.f33117f = j10;
            this.f33118g = i10;
            this.f33119h = z10;
            ArrayList<C0239a> arrayList = new ArrayList<>();
            this.f33120i = arrayList;
            C0239a c0239a = new C0239a(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, 1023, null);
            this.f33121j = c0239a;
            arrayList.add(c0239a);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public a(String str, float f10, float f11, float f12, float f13, long j10, int i10, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            str = (i11 & 1) != 0 ? "" : str;
            if ((i11 & 32) != 0) {
                h2.f32494b.getClass();
                j10 = h2.f32507o;
            }
            if ((i11 & 64) != 0) {
                n1.f32781b.getClass();
                i10 = n1.f32787h;
            }
            this(str, f10, f11, f12, f13, j10, i10, (i11 & 128) != 0 ? false : z10);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public a(String str, float f10, float f11, float f12, float f13, long j10, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            long j11;
            int i12;
            String str2 = (i11 & 1) != 0 ? "" : str;
            if ((i11 & 32) != 0) {
                h2.f32494b.getClass();
                j11 = h2.f32507o;
            } else {
                j11 = j10;
            }
            if ((i11 & 64) != 0) {
                n1.f32781b.getClass();
                i12 = n1.f32787h;
            } else {
                i12 = i10;
            }
            this(str2, f10, f11, f12, f13, j11, i12, false);
        }
    }

    /* JADX INFO: compiled from: ImageVector.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\u0007\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0018\u0010\n\u001a\u00060\u0001j\u0002`\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/compose/ui/graphics/vector/d$b;", "", "<init>", "()V", "", "a", "()I", "imageVectorCount", "I", "Landroidx/compose/ui/platform/SynchronizedObject;", "lock", "Ljava/lang/Object;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nImageVector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageVector.kt\nandroidx/compose/ui/graphics/vector/ImageVector$Companion\n+ 2 Synchronization.android.kt\nandroidx/compose/ui/platform/Synchronization_androidKt\n*L\n1#1,705:1\n32#2:706\n*S KotlinDebug\n*F\n+ 1 ImageVector.kt\nandroidx/compose/ui/graphics/vector/ImageVector$Companion\n*L\n384#1:706\n*E\n"})
    public static final class b {
        private b() {
        }

        public final int a() {
            int i10;
            synchronized (d.f33100n) {
                i10 = d.f33099m;
                d.f33099m = i10 + 1;
            }
            return i10;
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        b bVar = new b();
        f33097k = bVar;
        f33100n = bVar;
    }

    public /* synthetic */ d(String str, float f10, float f11, float f12, float f13, r rVar, long j10, int i10, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, f10, f11, f12, f13, rVar, j10, i10, z10, i11);
    }

    public final boolean d() {
        return this.f33109i;
    }

    public final float e() {
        return this.f33103c;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.g(this.f33101a, dVar.f33101a) && androidx.compose.ui.unit.i.l(this.f33102b, dVar.f33102b) && androidx.compose.ui.unit.i.l(this.f33103c, dVar.f33103c) && this.f33104d == dVar.f33104d && this.f33105e == dVar.f33105e && Intrinsics.g(this.f33106f, dVar.f33106f) && h2.y(this.f33107g, dVar.f33107g) && this.f33108h == dVar.f33108h && this.f33109i == dVar.f33109i;
    }

    public final float f() {
        return this.f33102b;
    }

    public final int g() {
        return this.f33110j;
    }

    @qd.l
    public final String h() {
        return this.f33101a;
    }

    public int hashCode() {
        return Boolean.hashCode(this.f33109i) + r1.a(this.f33108h, (h2.K(this.f33107g) + ((this.f33106f.hashCode() + v0.a(this.f33105e, v0.a(this.f33104d, v0.a(this.f33103c, v0.a(this.f33102b, this.f33101a.hashCode() * 31, 31), 31), 31), 31)) * 31)) * 31, 31);
    }

    @qd.l
    public final r i() {
        return this.f33106f;
    }

    public final int j() {
        return this.f33108h;
    }

    public final long k() {
        return this.f33107g;
    }

    public final float l() {
        return this.f33105e;
    }

    public final float m() {
        return this.f33104d;
    }

    private d(String str, float f10, float f11, float f12, float f13, r rVar, long j10, int i10, boolean z10, int i11) {
        this.f33101a = str;
        this.f33102b = f10;
        this.f33103c = f11;
        this.f33104d = f12;
        this.f33105e = f13;
        this.f33106f = rVar;
        this.f33107g = j10;
        this.f33108h = i10;
        this.f33109i = z10;
        this.f33110j = i11;
    }

    public /* synthetic */ d(String str, float f10, float f11, float f12, float f13, r rVar, long j10, int i10, boolean z10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, f10, f11, f12, f13, rVar, j10, i10, z10, (i12 & 512) != 0 ? f33097k.a() : i11);
    }
}