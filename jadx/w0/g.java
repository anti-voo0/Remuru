package w0;

import android.content.res.Resources;
import android.util.TypedValue;
import androidx.annotation.v;
import androidx.collection.a2;
import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;

/* JADX INFO: compiled from: Resources.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\u0003R\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000e¨\u0006\u0010"}, d2 = {"Lw0/g;", "", "<init>", "()V", "Landroid/content/res/Resources;", "res", "", "id", "Landroid/util/TypedValue;", "b", "(Landroid/content/res/Resources;I)Landroid/util/TypedValue;", "", "a", "Landroidx/collection/a2;", "Landroidx/collection/a2;", "resIdPathMap", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nResources.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Resources.android.kt\nandroidx/compose/ui/res/ResourceIdCache\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,49:1\n1#2:50\n*E\n"})
public final class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f119299b = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final a2<TypedValue> f119300a = new a2<>(0, 1, null);

    public final void a() {
        synchronized (this) {
            this.f119300a.P();
            Unit unit = Unit.f107790a;
        }
    }

    @l
    public final TypedValue b(@l Resources resources, @v int i10) {
        TypedValue typedValueN;
        synchronized (this) {
            typedValueN = this.f119300a.n(i10);
            if (typedValueN == null) {
                typedValueN = new TypedValue();
                resources.getValue(i10, typedValueN, true);
                this.f119300a.c0(i10, typedValueN);
            }
        }
        return typedValueN;
    }
}