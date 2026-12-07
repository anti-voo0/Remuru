package androidx.compose.ui.graphics;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Interpolatable.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\bf\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007J#\u0010\u0005\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Landroidx/compose/ui/graphics/p3;", "", "other", "", "t", "b", "(Ljava/lang/Object;F)Ljava/lang/Object;", "a", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface p3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a f32825a = a.f32826a;

    /* JADX INFO: compiled from: Interpolatable.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u0004\u001a\u0004\u0018\u00010\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00012\b\u0010\u0005\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/graphics/p3$a;", "", "<init>", "()V", "a", "b", "", "t", "(Ljava/lang/Object;Ljava/lang/Object;F)Ljava/lang/Object;", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f32826a = new a();

        private a() {
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x0030 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0031 A[RETURN] */
        @qd.m
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object a(@qd.m Object obj, @qd.m Object obj2, float f10) {
            if (Intrinsics.g(obj, obj2)) {
                return f10 < 0.5f ? obj : obj2;
            }
            Object objB = obj instanceof p3 ? ((p3) obj).b(obj2, f10) : null;
            if (objB == null && (obj2 instanceof p3)) {
                objB = ((p3) obj2).b(obj, 1 - f10);
            }
            if (objB != null) {
                return objB;
            }
            if (f10 < 0.5f) {
            }
        }
    }

    @qd.m
    Object b(@qd.m Object obj, float f10);
}