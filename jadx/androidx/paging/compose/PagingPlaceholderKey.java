package androidx.paging.compose;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.collection.j0;
import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: PagingPlaceholderKey.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0081\b\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u0007J\u001a\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0007J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001a¨\u0006\u001b"}, d2 = {"Landroidx/paging/compose/PagingPlaceholderKey;", "Landroid/os/Parcelable;", "", "index", "<init>", "(I)V", "a", "()I", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "b", "(I)Landroidx/paging/compose/PagingPlaceholderKey;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "paging-compose"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"BanParcelableUsage"})
@y0(parameters = 1)
public final class PagingPlaceholderKey implements Parcelable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f59835c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f59836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    public static final b f59834b = new b();

    @l
    @JvmField
    public static final Parcelable.Creator<PagingPlaceholderKey> CREATOR = new a();

    /* JADX INFO: compiled from: PagingPlaceholderKey.android.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"androidx/paging/compose/PagingPlaceholderKey$a", "Landroid/os/Parcelable$Creator;", "Landroidx/paging/compose/PagingPlaceholderKey;", "Landroid/os/Parcel;", "parcel", "a", "(Landroid/os/Parcel;)Landroidx/paging/compose/PagingPlaceholderKey;", "", "size", "", "b", "(I)[Landroidx/paging/compose/PagingPlaceholderKey;", "paging-compose"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<PagingPlaceholderKey> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PagingPlaceholderKey createFromParcel(Parcel parcel) {
            return new PagingPlaceholderKey(parcel.readInt());
        }

        public PagingPlaceholderKey[] b(int i10) {
            return new PagingPlaceholderKey[i10];
        }

        @Override // android.os.Parcelable.Creator
        public PagingPlaceholderKey[] newArray(int i10) {
            return new PagingPlaceholderKey[i10];
        }
    }

    /* JADX INFO: compiled from: PagingPlaceholderKey.android.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u0012\u0004\b\b\u0010\u0003¨\u0006\t"}, d2 = {"Landroidx/paging/compose/PagingPlaceholderKey$b;", "", "<init>", "()V", "Landroid/os/Parcelable$Creator;", "Landroidx/paging/compose/PagingPlaceholderKey;", "CREATOR", "Landroid/os/Parcelable$Creator;", "a", "paging-compose"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        public static /* synthetic */ void a() {
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public PagingPlaceholderKey(int i10) {
        this.f59836a = i10;
    }

    private final int a() {
        return this.f59836a;
    }

    public static PagingPlaceholderKey c(PagingPlaceholderKey pagingPlaceholderKey, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = pagingPlaceholderKey.f59836a;
        }
        pagingPlaceholderKey.getClass();
        return new PagingPlaceholderKey(i10);
    }

    @l
    public final PagingPlaceholderKey b(int i10) {
        return new PagingPlaceholderKey(i10);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@m Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PagingPlaceholderKey) && this.f59836a == ((PagingPlaceholderKey) obj).f59836a;
    }

    public int hashCode() {
        return Integer.hashCode(this.f59836a);
    }

    @l
    public String toString() {
        return j0.a(new StringBuilder("PagingPlaceholderKey(index="), this.f59836a, ')');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@l Parcel parcel, int i10) {
        parcel.writeInt(this.f59836a);
    }
}