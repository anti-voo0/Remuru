package kotlin.collections.builders;

import androidx.compose.animation.core.z;
import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.commons.io.j;
import qd.l;

/* JADX INFO: compiled from: ListBuilder.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 \u00182\u00020\u0001:\u0001\u0019B\u001b\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\t\b\u0016¢\u0006\u0004\b\u0006\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lkotlin/collections/builders/SerializedCollection;", "Ljava/io/Externalizable;", "", "collection", "", "tag", "<init>", "(Ljava/util/Collection;I)V", "()V", "", "a", "()Ljava/lang/Object;", "Ljava/io/ObjectOutput;", "output", "", "writeExternal", "(Ljava/io/ObjectOutput;)V", "Ljava/io/ObjectInput;", "input", "readExternal", "(Ljava/io/ObjectInput;)V", "Ljava/util/Collection;", "b", "I", "c", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nListBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListBuilder.kt\nkotlin/collections/builders/SerializedCollection\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,722:1\n1#2:723\n*E\n"})
public final class SerializedCollection implements Externalizable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    public static final Companion f107950c = new Companion(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f107951d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f107952e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f107953f = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private Collection<?> f107954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f107955b;

    /* JADX INFO: compiled from: ListBuilder.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lkotlin/collections/builders/SerializedCollection$Companion;", "", "<init>", "()V", "serialVersionUID", "", "tagList", "", "tagSet", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public SerializedCollection() {
        this(EmptyList.f107855a, 0);
    }

    private final Object a() {
        return this.f107954a;
    }

    @Override // java.io.Externalizable
    public void readExternal(@l ObjectInput input) throws IOException {
        Collection<?> collectionB;
        Intrinsics.p(input, "input");
        byte b10 = input.readByte();
        int i10 = b10 & 1;
        if ((b10 & (-2)) != 0) {
            throw new InvalidObjectException(z.a("Unsupported flags value: ", b10, j.f116242a));
        }
        int i11 = input.readInt();
        if (i11 < 0) {
            throw new InvalidObjectException(z.a("Illegal size value: ", i11, j.f116242a));
        }
        int i12 = 0;
        if (i10 == 0) {
            ListBuilder listBuilder = new ListBuilder(i11);
            while (i12 < i11) {
                listBuilder.add(input.readObject());
                i12++;
            }
            collectionB = CollectionsKt.b(listBuilder);
        } else {
            if (i10 != 1) {
                throw new InvalidObjectException(z.a("Unsupported collection type tag: ", i10, j.f116242a));
            }
            SetBuilder setBuilder = new SetBuilder(i11);
            while (i12 < i11) {
                setBuilder.add(input.readObject());
                i12++;
            }
            collectionB = SetsKt.a(setBuilder);
        }
        this.f107954a = collectionB;
    }

    @Override // java.io.Externalizable
    public void writeExternal(@l ObjectOutput output) throws IOException {
        Intrinsics.p(output, "output");
        output.writeByte(this.f107955b);
        output.writeInt(this.f107954a.size());
        Iterator<?> it = this.f107954a.iterator();
        while (it.hasNext()) {
            output.writeObject(it.next());
        }
    }

    public SerializedCollection(@l Collection<?> collection, int i10) {
        Intrinsics.p(collection, "collection");
        this.f107954a = collection;
        this.f107955b = i10;
    }
}