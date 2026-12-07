package androidx.graphics.path;

import android.graphics.PointF;
import androidx.graphics.path.e;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;

/* JADX INFO: compiled from: PathSegment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0007\"\u0017\u0010\u0005\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004\"\u0017\u0010\u0006\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0002\u001a\u0004\b\u0001\u0010\u0004¨\u0006\u0007"}, d2 = {"Landroidx/graphics/path/e;", "a", "Landroidx/graphics/path/e;", "b", "()Landroidx/graphics/path/e;", "DoneSegment", "CloseSegment", "graphics-path_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@JvmName(name = "PathSegmentUtilities")
@SourceDebugExtension({"SMAP\nPathSegment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathSegment.kt\nandroidx/graphics/path/PathSegmentUtilities\n+ 2 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n*L\n1#1,138:1\n26#2:139\n26#2:140\n*S KotlinDebug\n*F\n+ 1 PathSegment.kt\nandroidx/graphics/path/PathSegmentUtilities\n*L\n130#1:139\n137#1:140\n*E\n"})
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private static final e f46482a = new e(e.a.Done, new PointF[0], 0.0f);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private static final e f46483b = new e(e.a.Close, new PointF[0], 0.0f);

    @l
    public static final e a() {
        return f46483b;
    }

    @l
    public static final e b() {
        return f46482a;
    }
}