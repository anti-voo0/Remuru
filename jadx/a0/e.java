package a0;

import androidx.collection.j0;
import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import qd.l;

/* JADX INFO: compiled from: TextContextMenuData.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B:\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0011\u0010\u0016R(\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019¨\u0006\u001a"}, d2 = {"La0/e;", "La0/b;", "", "key", "", "label", "", "leadingIcon", "Lkotlin/Function1;", "La0/h;", "", "Lkotlin/ExtensionFunctionType;", "onClick", "<init>", "(Ljava/lang/Object;Ljava/lang/String;ILkotlin/jvm/functions/Function1;)V", "toString", "()Ljava/lang/String;", "c", "Ljava/lang/String;", "b", "d", "I", "()I", "e", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class e extends b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f15f = 8;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private final String f16c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f17d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l
    private final Function1<h, Unit> f18e;

    /* JADX WARN: Multi-variable type inference failed */
    public e(@l Object obj, @l String str, int i10, @l Function1<? super h, Unit> function1) {
        super(obj);
        this.f16c = str;
        this.f17d = i10;
        this.f18e = function1;
    }

    @l
    public final String b() {
        return this.f16c;
    }

    public final int c() {
        return this.f17d;
    }

    @l
    public final Function1<h, Unit> d() {
        return this.f18e;
    }

    @l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("TextContextMenuItem(key=");
        sb2.append(a());
        sb2.append(", label=\"");
        sb2.append(this.f16c);
        sb2.append("\", leadingIcon=");
        return j0.a(sb2, this.f17d, ')');
    }

    public /* synthetic */ e(Object obj, String str, int i10, Function1 function1, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, str, (i11 & 4) != 0 ? 0 : i10, function1);
    }
}