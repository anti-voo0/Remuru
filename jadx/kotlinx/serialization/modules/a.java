package kotlinx.serialization.modules;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: SerializersModule.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\u0007\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00052\u0010\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004H¦\u0002¢\u0006\u0004\b\u0007\u0010\b\u0082\u0001\u0002\n\u000b¨\u0006\f"}, d2 = {"Lkotlinx/serialization/modules/a;", "", "<init>", "()V", "", "Lkotlinx/serialization/j;", "typeArgumentsSerializers", "a", "(Ljava/util/List;)Lkotlinx/serialization/j;", "b", "Lkotlinx/serialization/modules/a$a;", "Lkotlinx/serialization/modules/a$b;", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class a {

    /* JADX INFO: renamed from: kotlinx.serialization.modules.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SerializersModule.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J&\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u00022\u0010\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0006H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lkotlinx/serialization/modules/a$a;", "Lkotlinx/serialization/modules/a;", "Lkotlinx/serialization/j;", "serializer", "<init>", "(Lkotlinx/serialization/j;)V", "", "typeArgumentsSerializers", "a", "(Ljava/util/List;)Lkotlinx/serialization/j;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Lkotlinx/serialization/j;", "b", "()Lkotlinx/serialization/j;", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class C1206a extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @l
        private final kotlinx.serialization.j<?> f111122a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1206a(@l kotlinx.serialization.j<?> serializer) {
            super(null);
            Intrinsics.p(serializer, "serializer");
            this.f111122a = serializer;
        }

        @Override // kotlinx.serialization.modules.a
        @l
        public kotlinx.serialization.j<?> a(@l List<? extends kotlinx.serialization.j<?>> typeArgumentsSerializers) {
            Intrinsics.p(typeArgumentsSerializers, "typeArgumentsSerializers");
            return this.f111122a;
        }

        @l
        public final kotlinx.serialization.j<?> b() {
            return this.f111122a;
        }

        public boolean equals(@m Object obj) {
            return (obj instanceof C1206a) && Intrinsics.g(((C1206a) obj).f111122a, this.f111122a);
        }

        public int hashCode() {
            return this.f111122a.hashCode();
        }
    }

    /* JADX INFO: compiled from: SerializersModule.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B8\u0012/\u0010\b\u001a+\u0012\u001d\u0012\u001b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0002¢\u0006\u0004\b\t\u0010\nJ&\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\u00042\u0010\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fR@\u0010\b\u001a+\u0012\u001d\u0012\u001b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lkotlinx/serialization/modules/a$b;", "Lkotlinx/serialization/modules/a;", "Lkotlin/Function1;", "", "Lkotlinx/serialization/j;", "Lkotlin/ParameterName;", "name", "typeArgumentsSerializers", "provider", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "a", "(Ljava/util/List;)Lkotlinx/serialization/j;", "Lkotlin/jvm/functions/Function1;", "b", "()Lkotlin/jvm/functions/Function1;", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @l
        private final Function1<List<? extends kotlinx.serialization.j<?>>, kotlinx.serialization.j<?>> f111123a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(@l Function1<? super List<? extends kotlinx.serialization.j<?>>, ? extends kotlinx.serialization.j<?>> provider) {
            super(null);
            Intrinsics.p(provider, "provider");
            this.f111123a = provider;
        }

        @Override // kotlinx.serialization.modules.a
        @l
        public kotlinx.serialization.j<?> a(@l List<? extends kotlinx.serialization.j<?>> typeArgumentsSerializers) {
            Intrinsics.p(typeArgumentsSerializers, "typeArgumentsSerializers");
            return (kotlinx.serialization.j) this.f111123a.invoke(typeArgumentsSerializers);
        }

        @l
        public final Function1<List<? extends kotlinx.serialization.j<?>>, kotlinx.serialization.j<?>> b() {
            return this.f111123a;
        }
    }

    public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @l
    public abstract kotlinx.serialization.j<?> a(@l List<? extends kotlinx.serialization.j<?>> list);

    private a() {
    }
}