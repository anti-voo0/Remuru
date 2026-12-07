package s0;

import android.view.MotionEvent;
import androidx.compose.runtime.internal.y0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;

/* JADX INFO: compiled from: AndroidIndirectPointerEvent.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0001\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0012\u001a\u0004\b\r\u0010\u0013R\u001a\u0010\n\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, d2 = {"Ls0/a;", "Ls0/h;", "", "Ls0/f;", "changes", "Ls0/e;", "type", "Ls0/d;", "primaryDirectionalMotionAxis", "Landroid/view/MotionEvent;", "nativeEvent", "<init>", "(Ljava/util/List;IILandroid/view/MotionEvent;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "Ljava/util/List;", "c", "()Ljava/util/List;", "b", "I", "()I", "d", "Landroid/view/MotionEvent;", "()Landroid/view/MotionEvent;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nAndroidIndirectPointerEvent.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidIndirectPointerEvent.android.kt\nandroidx/compose/ui/input/indirect/AndroidIndirectPointerEvent\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,183:1\n1#2:184\n*E\n"})
public final class a implements h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f118505e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final List<f> f118506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f118507b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f118508c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private final MotionEvent f118509d;

    public /* synthetic */ a(List list, int i10, int i11, MotionEvent motionEvent, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, i10, i11, motionEvent);
    }

    @Override // s0.c
    public int a() {
        return this.f118508c;
    }

    @Override // s0.c
    public int b() {
        return this.f118507b;
    }

    @Override // s0.c
    @l
    public List<f> c() {
        return this.f118506a;
    }

    @l
    public final MotionEvent d() {
        return this.f118509d;
    }

    private a(List<f> list, int i10, int i11, MotionEvent motionEvent) {
        this.f118506a = list;
        this.f118507b = i10;
        this.f118508c = i11;
        this.f118509d = motionEvent;
        if (list.isEmpty()) {
            throw new IllegalArgumentException("changes cannot be empty");
        }
    }
}