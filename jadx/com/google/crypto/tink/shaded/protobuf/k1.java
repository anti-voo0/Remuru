package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.a;
import com.google.crypto.tink.shaded.protobuf.e1;
import com.google.crypto.tink.shaded.protobuf.k1;
import com.google.crypto.tink.shaded.protobuf.k1.b;
import com.google.crypto.tink.shaded.protobuf.l;
import com.google.crypto.tink.shaded.protobuf.o2;
import com.google.crypto.tink.shaded.protobuf.r1;
import com.google.crypto.tink.shaded.protobuf.w4;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: GeneratedMessageLite.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class k1<MessageType extends k1<MessageType, BuilderType>, BuilderType extends b<MessageType, BuilderType>> extends com.google.crypto.tink.shaded.protobuf.a<MessageType, BuilderType> {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, k1<?, ?>> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize = -1;
    protected o4 unknownFields = o4.c();

    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f86863a;

        static {
            int[] iArr = new int[w4.c.values().length];
            f86863a = iArr;
            try {
                iArr[w4.c.MESSAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f86863a[w4.c.ENUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static abstract class b<MessageType extends k1<MessageType, BuilderType>, BuilderType extends b<MessageType, BuilderType>> extends a.AbstractC0915a<MessageType, BuilderType> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final MessageType f86864a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected MessageType f86865b;

        protected b(MessageType messagetype) {
            this.f86864a = messagetype;
            if (messagetype.d9()) {
                throw new IllegalArgumentException("Default instance must be immutable.");
            }
            this.f86865b = (MessageType) messagetype.r9();
        }

        private static <MessageType> void o9(MessageType dest, MessageType src) {
            i3.a().j(dest).a(dest, src);
        }

        private MessageType p9() {
            return (MessageType) this.f86864a.r9();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.p2
        public final boolean b0() {
            return k1.c9(this.f86865b, false);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o2.a
        /* JADX INFO: renamed from: c9, reason: merged with bridge method [inline-methods] */
        public final MessageType build() {
            MessageType messagetype = (MessageType) J1();
            messagetype.getClass();
            if (k1.c9(messagetype, true)) {
                return messagetype;
            }
            throw new UninitializedMessageException(messagetype);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o2.a
        public /* bridge */ /* synthetic */ o2.a clear() {
            e9();
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o2.a
        /* JADX INFO: renamed from: d9, reason: merged with bridge method [inline-methods] */
        public MessageType J1() {
            if (!this.f86865b.d9()) {
                return this.f86865b;
            }
            this.f86865b.e9();
            return this.f86865b;
        }

        public final BuilderType e9() {
            if (this.f86864a.d9()) {
                throw new IllegalArgumentException("Default instance must be immutable.");
            }
            this.f86865b = (MessageType) this.f86864a.r9();
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a
        /* JADX INFO: renamed from: f9, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public BuilderType mo4clone() {
            BuilderType buildertype = (BuilderType) U0().N1();
            buildertype.f86865b = (MessageType) J1();
            return buildertype;
        }

        protected final void g9() {
            if (this.f86865b.d9()) {
                return;
            }
            h9();
        }

        protected void h9() {
            MessageType messagetype = (MessageType) this.f86864a.r9();
            o9(messagetype, this.f86865b);
            this.f86865b = messagetype;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.p2
        /* JADX INFO: renamed from: i9, reason: merged with bridge method [inline-methods] */
        public MessageType U0() {
            return this.f86864a;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a
        /* JADX INFO: renamed from: j9, reason: merged with bridge method [inline-methods] */
        public BuilderType P8(MessageType messagetype) {
            return (BuilderType) l9(messagetype);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
        /* JADX INFO: renamed from: k9, reason: merged with bridge method [inline-methods] */
        public BuilderType r7(z input, u0 extensionRegistry) throws IOException {
            g9();
            try {
                i3.a().j(this.f86865b).g(this.f86865b, a0.U(input), extensionRegistry);
                return this;
            } catch (RuntimeException e10) {
                if (e10.getCause() instanceof IOException) {
                    throw ((IOException) e10.getCause());
                }
                throw e10;
            }
        }

        public BuilderType l9(MessageType message) {
            if (U0().equals(message)) {
                return this;
            }
            g9();
            o9(this.f86865b, message);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
        /* JADX INFO: renamed from: m9, reason: merged with bridge method [inline-methods] */
        public BuilderType k2(byte[] bArr, int i10, int i11) throws InvalidProtocolBufferException {
            return (BuilderType) I4(bArr, i10, i11, u0.d());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a
        /* JADX INFO: renamed from: n9, reason: merged with bridge method [inline-methods] */
        public BuilderType I4(byte[] input, int offset, int length, u0 extensionRegistry) throws InvalidProtocolBufferException {
            g9();
            try {
                i3.a().j(this.f86865b).f(this.f86865b, input, offset, offset + length, new l.b(extensionRegistry));
                return this;
            } catch (InvalidProtocolBufferException e10) {
                throw e10;
            } catch (IOException e11) {
                throw new RuntimeException("Reading from byte array should not throw IOException.", e11);
            } catch (IndexOutOfBoundsException unused) {
                throw InvalidProtocolBufferException.n();
            }
        }
    }

    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    protected static class c<T extends k1<T, ?>> extends com.google.crypto.tink.shaded.protobuf.b<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final T f86866b;

        public c(T defaultInstance) {
            this.f86866b = defaultInstance;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.f3
        /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
        public T u(z zVar, u0 u0Var) throws InvalidProtocolBufferException {
            return (T) k1.J9(this.f86866b, zVar, u0Var);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.b, com.google.crypto.tink.shaded.protobuf.f3
        /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public T t(byte[] bArr, int i10, int i11, u0 u0Var) throws InvalidProtocolBufferException {
            return (T) k1.K9(this.f86866b, bArr, i10, i11, u0Var);
        }
    }

    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static abstract class d<MessageType extends e<MessageType, BuilderType>, BuilderType extends d<MessageType, BuilderType>> extends b<MessageType, BuilderType> implements f<MessageType, BuilderType> {
        protected d(MessageType defaultInstance) {
            super(defaultInstance);
        }

        private e1<g> t9() {
            e1<g> e1Var = ((e) this.f86865b).extensions;
            if (!e1Var.D()) {
                return e1Var;
            }
            e1 e1VarK = e1Var.clone();
            ((e) this.f86865b).extensions = e1VarK;
            return e1VarK;
        }

        private void x9(final h<MessageType, ?> extension) {
            if (extension.h() != U0()) {
                throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.f
        public final <Type> int I7(final s0<MessageType, List<Type>> extension) {
            return ((e) this.f86865b).I7(extension);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.f
        public final <Type> Type N3(s0<MessageType, List<Type>> s0Var, int i10) {
            return (Type) ((e) this.f86865b).N3(s0Var, i10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.f
        public final <Type> Type f3(s0<MessageType, Type> s0Var) {
            return (Type) ((e) this.f86865b).f3(s0Var);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.b
        protected void h9() {
            super.h9();
            if (((e) this.f86865b).extensions != e1.s()) {
                MessageType messagetype = this.f86865b;
                ((e) messagetype).extensions = ((e) messagetype).extensions.clone();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.f
        public final <Type> boolean n4(final s0<MessageType, Type> extension) {
            return ((e) this.f86865b).n4(extension);
        }

        public final <Type> BuilderType q9(final s0<MessageType, List<Type>> extension, final Type value) {
            h<MessageType, ?> hVarL3 = k1.L3(extension);
            x9(hVarL3);
            g9();
            t9().h(hVarL3.f86879d, hVarL3.j(value));
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.b
        /* JADX INFO: renamed from: r9, reason: merged with bridge method [inline-methods] */
        public final MessageType J1() {
            if (!((e) this.f86865b).d9()) {
                return (MessageType) this.f86865b;
            }
            ((e) this.f86865b).extensions.J();
            return (MessageType) super.J1();
        }

        public final BuilderType s9(final s0<MessageType, ?> extension) {
            h<MessageType, ?> hVarL3 = k1.L3(extension);
            x9(hVarL3);
            g9();
            t9().j(hVarL3.f86879d);
            return this;
        }

        void u9(e1<g> extensions) {
            g9();
            ((e) this.f86865b).extensions = extensions;
        }

        public final <Type> BuilderType v9(final s0<MessageType, List<Type>> extension, final int index, final Type value) {
            h<MessageType, ?> hVarL3 = k1.L3(extension);
            x9(hVarL3);
            g9();
            t9().Q(hVarL3.f86879d, index, hVarL3.j(value));
            return this;
        }

        public final <Type> BuilderType w9(final s0<MessageType, Type> extension, final Type value) {
            h<MessageType, ?> hVarL3 = k1.L3(extension);
            x9(hVarL3);
            g9();
            t9().P(hVarL3.f86879d, hVarL3.k(value));
            return this;
        }
    }

    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static abstract class e<MessageType extends e<MessageType, BuilderType>, BuilderType extends d<MessageType, BuilderType>> extends k1<MessageType, BuilderType> implements f<MessageType, BuilderType> {
        protected e1<g> extensions = e1.s();

        /* JADX INFO: compiled from: GeneratedMessageLite.java */
        protected class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Iterator<Map.Entry<g, Object>> f86867a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private Map.Entry<g, Object> f86868b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final boolean f86869c;

            /* synthetic */ a(e eVar, boolean z10, a aVar) {
                this(z10);
            }

            public void a(final int end, final CodedOutputStream output) throws IOException {
                while (true) {
                    Map.Entry<g, Object> entry = this.f86868b;
                    if (entry == null || entry.getKey().f86872b >= end) {
                        return;
                    }
                    g key = this.f86868b.getKey();
                    if (this.f86869c && key.f86873c.a() == w4.c.MESSAGE && !key.f86874d) {
                        output.P1(key.f86872b, (o2) this.f86868b.getValue());
                    } else {
                        e1.U(key, this.f86868b.getValue(), output);
                    }
                    if (this.f86867a.hasNext()) {
                        this.f86868b = this.f86867a.next();
                    } else {
                        this.f86868b = null;
                    }
                }
            }

            private a(boolean messageSetWireFormat) {
                Iterator itI = e.this.extensions.I();
                this.f86867a = itI;
                if (itI.hasNext()) {
                    this.f86868b = (Map.Entry) itI.next();
                }
                this.f86869c = messageSetWireFormat;
            }
        }

        private void P9(z input, h<?, ?> extension, u0 extensionRegistry, int typeId) throws IOException {
            Z9(input, extensionRegistry, extension, (typeId << 3) | 2, typeId);
        }

        private void V9(u rawBytes, u0 extensionRegistry, h<?, ?> extension) throws IOException {
            o2 o2Var = (o2) this.extensions.u(extension.f86879d);
            o2.a aVarU1 = o2Var != null ? o2Var.u1() : null;
            if (aVarU1 == null) {
                aVarU1 = extension.c().N1();
            }
            aVarU1.v5(rawBytes, extensionRegistry);
            Q9().P(extension.f86879d, extension.j(aVarU1.build()));
        }

        private <MessageType extends o2> void W9(MessageType defaultInstance, z input, u0 extensionRegistry) throws IOException {
            int iA0 = 0;
            u uVarY = null;
            h<?, ?> hVarC = null;
            while (true) {
                int iZ = input.Z();
                if (iZ == 0) {
                    break;
                }
                if (iZ == w4.f87188s) {
                    iA0 = input.a0();
                    if (iA0 != 0) {
                        hVarC = extensionRegistry.c(defaultInstance, iA0);
                    }
                } else if (iZ == w4.f87189t) {
                    if (iA0 == 0 || hVarC == null) {
                        uVarY = input.y();
                    } else {
                        P9(input, hVarC, extensionRegistry, iA0);
                        uVarY = null;
                    }
                } else if (!input.h0(iZ)) {
                    break;
                }
            }
            input.a(w4.f87187r);
            if (uVarY == null || iA0 == 0) {
                return;
            }
            if (hVarC != null) {
                V9(uVarY, extensionRegistry, hVarC);
            } else {
                g9(iA0, uVarY);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:4:0x0007  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private boolean Z9(z input, u0 extensionRegistry, h<?, ?> extension, int tag, int fieldNumber) throws IOException {
            boolean z10;
            boolean z11;
            Object objBuild;
            o2 o2Var;
            int i10 = tag & 7;
            if (extension != null) {
                if (i10 == e1.A(extension.f86879d.f86873c, false)) {
                    z10 = false;
                    z11 = false;
                } else {
                    g gVar = extension.f86879d;
                    if (gVar.f86874d && gVar.f86873c.c()) {
                        w4.b bVar = extension.f86879d.f86873c;
                        if (i10 == 2) {
                            z10 = false;
                            z11 = true;
                        }
                    } else {
                        z11 = false;
                        z10 = true;
                    }
                }
            }
            if (z10) {
                return L9(tag, input);
            }
            Q9();
            if (z11) {
                int iU = input.u(input.O());
                if (extension.f86879d.f86873c == w4.b.ENUM) {
                    while (input.g() > 0) {
                        r1.c cVarA = extension.f86879d.f86871a.a(input.A());
                        if (cVarA == null) {
                            return true;
                        }
                        this.extensions.h(extension.f86879d, extension.j(cVarA));
                    }
                } else {
                    while (input.g() > 0) {
                        this.extensions.h(extension.f86879d, e1.O(input, extension.f86879d.f86873c, false));
                    }
                }
                input.t(iU);
                return true;
            }
            int i11 = a.f86863a[extension.f86879d.f86873c.a().ordinal()];
            if (i11 == 1) {
                g gVar2 = extension.f86879d;
                o2.a aVarU1 = (gVar2.f86874d || (o2Var = (o2) this.extensions.u(gVar2)) == null) ? null : o2Var.u1();
                if (aVarU1 == null) {
                    aVarU1 = extension.c().N1();
                }
                if (extension.f86879d.f86873c == w4.b.GROUP) {
                    input.F(extension.d(), aVarU1, extensionRegistry);
                } else {
                    input.J(aVarU1, extensionRegistry);
                }
                objBuild = aVarU1.build();
            } else if (i11 != 2) {
                objBuild = e1.O(input, extension.f86879d.f86873c, false);
            } else {
                int iA = input.A();
                r1.c cVarA2 = extension.f86879d.f86871a.a(iA);
                if (cVarA2 == null) {
                    i9(fieldNumber, iA);
                    return true;
                }
                objBuild = cVarA2;
            }
            g gVar3 = extension.f86879d;
            if (gVar3.f86874d) {
                this.extensions.h(gVar3, extension.j(objBuild));
                return true;
            }
            this.extensions.P(gVar3, extension.j(objBuild));
            return true;
        }

        private void ca(final h<MessageType, ?> extension) {
            if (extension.h() != U0()) {
                throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.f
        public final <Type> int I7(final s0<MessageType, List<Type>> extension) {
            extension.getClass();
            h<MessageType, ?> hVar = (h) extension;
            ca(hVar);
            return this.extensions.y(hVar.f86879d);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1, com.google.crypto.tink.shaded.protobuf.o2
        public /* bridge */ /* synthetic */ o2.a N1() {
            return N1();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.f
        public final <Type> Type N3(s0<MessageType, List<Type>> s0Var, int i10) {
            s0Var.getClass();
            h<MessageType, ?> hVar = (h) s0Var;
            ca(hVar);
            return (Type) hVar.i(this.extensions.x(hVar.f86879d, i10));
        }

        @x
        e1<g> Q9() {
            if (this.extensions.D()) {
                this.extensions = this.extensions.clone();
            }
            return this.extensions;
        }

        protected boolean R9() {
            return this.extensions.E();
        }

        protected int S9() {
            return this.extensions.z();
        }

        protected int T9() {
            return this.extensions.v();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1, com.google.crypto.tink.shaded.protobuf.p2
        public /* bridge */ /* synthetic */ o2 U0() {
            return U0();
        }

        protected final void U9(final MessageType other) {
            if (this.extensions.D()) {
                this.extensions = this.extensions.clone();
            }
            this.extensions.K(other.extensions);
        }

        protected e<MessageType, BuilderType>.a X9() {
            return new a(this, false, null);
        }

        protected e<MessageType, BuilderType>.a Y9() {
            return new a(this, true, null);
        }

        protected <MessageType extends o2> boolean aa(MessageType defaultInstance, z input, u0 extensionRegistry, int tag) throws IOException {
            int i10 = tag >>> 3;
            return Z9(input, extensionRegistry, extensionRegistry.c(defaultInstance, i10), tag, i10);
        }

        protected <MessageType extends o2> boolean ba(MessageType defaultInstance, z input, u0 extensionRegistry, int tag) throws IOException {
            if (tag != w4.f87186q) {
                return (tag & 7) == 2 ? aa(defaultInstance, input, extensionRegistry, tag) : input.h0(tag);
            }
            W9(defaultInstance, input, extensionRegistry);
            return true;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.f
        public final <Type> Type f3(s0<MessageType, Type> s0Var) {
            s0Var.getClass();
            h<MessageType, ?> hVar = (h) s0Var;
            ca(hVar);
            Object objU = this.extensions.u(hVar.f86879d);
            return objU == null ? hVar.f86877b : (Type) hVar.g(objU);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.f
        public final <Type> boolean n4(final s0<MessageType, Type> extension) {
            extension.getClass();
            h<MessageType, ?> hVar = (h) extension;
            ca(hVar);
            return this.extensions.B(hVar.f86879d);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1, com.google.crypto.tink.shaded.protobuf.o2
        public /* bridge */ /* synthetic */ o2.a u1() {
            return u1();
        }
    }

    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public interface f<MessageType extends e<MessageType, BuilderType>, BuilderType extends d<MessageType, BuilderType>> extends p2 {
        <Type> int I7(s0<MessageType, List<Type>> extension);

        <Type> Type N3(s0<MessageType, List<Type>> extension, int index);

        <Type> Type f3(s0<MessageType, Type> extension);

        <Type> boolean n4(s0<MessageType, Type> extension);
    }

    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    static final class g implements e1.c<g> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final r1.d<?> f86871a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f86872b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final w4.b f86873c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final boolean f86874d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final boolean f86875e;

        g(final r1.d<?> enumTypeMap, final int number, final w4.b type, final boolean isRepeated, final boolean isPacked) {
            this.f86871a = enumTypeMap;
            this.f86872b = number;
            this.f86873c = type;
            this.f86874d = isRepeated;
            this.f86875e = isPacked;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.crypto.tink.shaded.protobuf.e1.c
        public o2.a U0(o2.a to, o2 from) {
            return ((b) to).l9((k1) from);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(g other) {
            return this.f86872b - other.f86872b;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.e1.c
        public int getNumber() {
            return this.f86872b;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.e1.c
        public r1.d<?> l0() {
            return this.f86871a;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.e1.c
        public w4.b m0() {
            return this.f86873c;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.e1.c
        public w4.c n0() {
            return this.f86873c.a();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.e1.c
        public boolean o0() {
            return this.f86874d;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.e1.c
        public boolean p0() {
            return this.f86875e;
        }
    }

    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static class h<ContainingType extends o2, Type> extends s0<ContainingType, Type> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ContainingType f86876a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Type f86877b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final o2 f86878c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final g f86879d;

        h(final ContainingType containingTypeDefaultInstance, final Type defaultValue, final o2 messageDefaultInstance, final g descriptor, final Class singularType) {
            if (containingTypeDefaultInstance == null) {
                throw new IllegalArgumentException("Null containingTypeDefaultInstance");
            }
            if (descriptor.f86873c == w4.b.MESSAGE && messageDefaultInstance == null) {
                throw new IllegalArgumentException("Null messageDefaultInstance");
            }
            this.f86876a = containingTypeDefaultInstance;
            this.f86877b = defaultValue;
            this.f86878c = messageDefaultInstance;
            this.f86879d = descriptor;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s0
        public Type a() {
            return this.f86877b;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s0
        public w4.b b() {
            return this.f86879d.f86873c;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s0
        public o2 c() {
            return this.f86878c;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s0
        public int d() {
            return this.f86879d.f86872b;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s0
        public boolean f() {
            return this.f86879d.f86874d;
        }

        Object g(Object value) {
            g gVar = this.f86879d;
            if (!gVar.f86874d) {
                return i(value);
            }
            if (gVar.f86873c.a() != w4.c.ENUM) {
                return value;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                arrayList.add(i(it.next()));
            }
            return arrayList;
        }

        public ContainingType h() {
            return this.f86876a;
        }

        Object i(Object value) {
            return this.f86879d.f86873c.a() == w4.c.ENUM ? this.f86879d.f86871a.a(((Integer) value).intValue()) : value;
        }

        Object j(Object value) {
            return this.f86879d.f86873c.a() == w4.c.ENUM ? Integer.valueOf(((r1.c) value).getNumber()) : value;
        }

        Object k(Object value) {
            g gVar = this.f86879d;
            if (!gVar.f86874d) {
                return j(value);
            }
            if (gVar.f86873c.a() != w4.c.ENUM) {
                return value;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                arrayList.add(j(it.next()));
            }
            return arrayList;
        }
    }

    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public enum i {
        GET_MEMOIZED_IS_INITIALIZED,
        SET_MEMOIZED_IS_INITIALIZED,
        BUILD_MESSAGE_INFO,
        NEW_MUTABLE_INSTANCE,
        NEW_BUILDER,
        GET_DEFAULT_INSTANCE,
        GET_PARSER
    }

    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    protected static final class j implements Serializable {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f86880d = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<?> f86881a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f86882b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final byte[] f86883c;

        j(o2 regularForm) {
            this.f86881a = regularForm.getClass();
            this.f86882b = regularForm.getClass().getName();
            this.f86883c = regularForm.o0();
        }

        public static j a(o2 message) {
            return new j(message);
        }

        private Class<?> c() throws ClassNotFoundException {
            Class<?> cls = this.f86881a;
            return cls != null ? cls : Class.forName(this.f86882b);
        }

        protected Object b() throws ObjectStreamException {
            try {
                Field declaredField = c().getDeclaredField("DEFAULT_INSTANCE");
                declaredField.setAccessible(true);
                return ((o2) declaredField.get(null)).N1().W0(this.f86883c).J1();
            } catch (InvalidProtocolBufferException e10) {
                throw new RuntimeException("Unable to understand proto buffer", e10);
            } catch (ClassNotFoundException e11) {
                throw new RuntimeException("Unable to find proto buffer class: " + this.f86882b, e11);
            } catch (IllegalAccessException e12) {
                throw new RuntimeException("Unable to call parsePartialFrom", e12);
            } catch (NoSuchFieldException e13) {
                throw new RuntimeException("Unable to find DEFAULT_INSTANCE in " + this.f86882b, e13);
            } catch (SecurityException e14) {
                throw new RuntimeException("Unable to call DEFAULT_INSTANCE in " + this.f86882b, e14);
            }
        }
    }

    protected static <T extends k1<T, ?>> T A9(T t10, InputStream inputStream) throws InvalidProtocolBufferException {
        T t11 = (T) J9(t10, z.l(inputStream, 4096), u0.d());
        x6(t11);
        return t11;
    }

    protected static <T extends k1<T, ?>> T B9(T t10, InputStream inputStream, u0 u0Var) throws InvalidProtocolBufferException {
        T t11 = (T) J9(t10, z.l(inputStream, 4096), u0Var);
        x6(t11);
        return t11;
    }

    protected static <T extends k1<T, ?>> T C9(T t10, ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (T) D9(t10, byteBuffer, u0.d());
    }

    protected static <T extends k1<T, ?>> T D9(T t10, ByteBuffer byteBuffer, u0 u0Var) throws InvalidProtocolBufferException {
        T t11 = (T) z9(t10, z.p(byteBuffer, false), u0Var);
        x6(t11);
        return t11;
    }

    protected static <T extends k1<T, ?>> T E9(T t10, byte[] bArr) throws InvalidProtocolBufferException {
        T t11 = (T) K9(t10, bArr, 0, bArr.length, u0.d());
        x6(t11);
        return t11;
    }

    protected static <T extends k1<T, ?>> T F9(T t10, byte[] bArr, u0 u0Var) throws InvalidProtocolBufferException {
        T t11 = (T) K9(t10, bArr, 0, bArr.length, u0Var);
        x6(t11);
        return t11;
    }

    private static <T extends k1<T, ?>> T G9(T t10, InputStream inputStream, u0 u0Var) throws InvalidProtocolBufferException {
        try {
            int i10 = inputStream.read();
            if (i10 == -1) {
                return null;
            }
            z zVarL = z.l(new a.AbstractC0915a.C0916a(inputStream, z.P(i10, inputStream)), 4096);
            T t11 = (T) J9(t10, zVarL, u0Var);
            try {
                zVarL.a(0);
                return t11;
            } catch (InvalidProtocolBufferException e10) {
                throw e10.l(t11);
            }
        } catch (InvalidProtocolBufferException e11) {
            if (e11.a()) {
                throw new InvalidProtocolBufferException((IOException) e11);
            }
            throw e11;
        } catch (IOException e12) {
            throw new InvalidProtocolBufferException(e12);
        }
    }

    private static <T extends k1<T, ?>> T H9(T t10, u uVar, u0 u0Var) throws InvalidProtocolBufferException {
        z zVarC0 = uVar.c0();
        T t11 = (T) J9(t10, zVarC0, u0Var);
        try {
            zVarC0.a(0);
            return t11;
        } catch (InvalidProtocolBufferException e10) {
            throw e10.l(t11);
        }
    }

    protected static <T extends k1<T, ?>> T I9(T t10, z zVar) throws InvalidProtocolBufferException {
        return (T) J9(t10, zVar, u0.d());
    }

    static <T extends k1<T, ?>> T J9(T t10, z zVar, u0 u0Var) throws InvalidProtocolBufferException {
        T t11 = (T) t10.r9();
        try {
            o3 o3VarJ = i3.a().j(t11);
            o3VarJ.g(t11, a0.U(zVar), u0Var);
            o3VarJ.c(t11);
            return t11;
        } catch (InvalidProtocolBufferException e10) {
            e = e10;
            if (e.a()) {
                e = new InvalidProtocolBufferException((IOException) e);
            }
            throw e.l(t11);
        } catch (UninitializedMessageException e11) {
            InvalidProtocolBufferException invalidProtocolBufferExceptionA = e11.a();
            invalidProtocolBufferExceptionA.l(t11);
            throw invalidProtocolBufferExceptionA;
        } catch (IOException e12) {
            if (e12.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e12.getCause());
            }
            InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e12);
            invalidProtocolBufferException.l(t11);
            throw invalidProtocolBufferException;
        } catch (RuntimeException e13) {
            if (e13.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e13.getCause());
            }
            throw e13;
        }
    }

    private static <MessageType extends e<MessageType, BuilderType>, BuilderType extends d<MessageType, BuilderType>, T> h<MessageType, T> K5(s0<MessageType, T> extension) {
        extension.getClass();
        return (h) extension;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T extends k1<T, ?>> T K9(T t10, byte[] bArr, int i10, int i11, u0 u0Var) throws InvalidProtocolBufferException {
        if (i11 == 0) {
            return t10;
        }
        T t11 = (T) t10.r9();
        try {
            o3 o3VarJ = i3.a().j(t11);
            o3VarJ.f(t11, bArr, i10, i10 + i11, new l.b(u0Var));
            o3VarJ.c(t11);
            return t11;
        } catch (InvalidProtocolBufferException e10) {
            InvalidProtocolBufferException invalidProtocolBufferException = e10;
            if (invalidProtocolBufferException.a()) {
                invalidProtocolBufferException = new InvalidProtocolBufferException((IOException) invalidProtocolBufferException);
            }
            throw invalidProtocolBufferException.l(t11);
        } catch (UninitializedMessageException e11) {
            InvalidProtocolBufferException invalidProtocolBufferExceptionA = e11.a();
            invalidProtocolBufferExceptionA.l(t11);
            throw invalidProtocolBufferExceptionA;
        } catch (IOException e12) {
            if (e12.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e12.getCause());
            }
            InvalidProtocolBufferException invalidProtocolBufferException2 = new InvalidProtocolBufferException(e12);
            invalidProtocolBufferException2.l(t11);
            throw invalidProtocolBufferException2;
        } catch (IndexOutOfBoundsException unused) {
            InvalidProtocolBufferException invalidProtocolBufferExceptionN = InvalidProtocolBufferException.n();
            invalidProtocolBufferExceptionN.l(t11);
            throw invalidProtocolBufferExceptionN;
        }
    }

    static h L3(s0 s0Var) {
        s0Var.getClass();
        return (h) s0Var;
    }

    protected static <T extends k1<?, ?>> void M9(Class<T> clazz, T defaultInstance) {
        defaultInstance.f9();
        defaultInstanceMap.put(clazz, defaultInstance);
    }

    protected static r1.a P8() {
        return q.i();
    }

    protected static r1.b Q8() {
        return e0.i();
    }

    protected static r1.f R8() {
        return g1.i();
    }

    protected static r1.g S8() {
        return q1.i();
    }

    protected static r1.j T8() {
        return f2.i();
    }

    protected static <E> r1.l<E> U8() {
        return j3.e();
    }

    private void V8() {
        if (this.unknownFields == o4.c()) {
            this.unknownFields = o4.o();
        }
    }

    static <T extends k1<?, ?>> T W8(Class<T> cls) {
        T t10 = (T) defaultInstanceMap.get(cls);
        if (t10 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                t10 = (T) defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (t10 != null) {
            return t10;
        }
        T t11 = (T) ((k1) s4.l(cls)).U0();
        if (t11 == null) {
            throw new IllegalStateException();
        }
        defaultInstanceMap.put(cls, t11);
        return t11;
    }

    static Method Z8(Class clazz, String name, Class... params) {
        try {
            return clazz.getMethod(name, params);
        } catch (NoSuchMethodException e10) {
            throw new RuntimeException("Generated message class \"" + clazz.getName() + "\" missing method \"" + name + "\".", e10);
        }
    }

    static Object b9(Method method, Object object, Object... params) {
        try {
            return method.invoke(object, params);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e10);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    protected static final <T extends k1<T, ?>> boolean c9(T message, boolean shouldMemoize) {
        byte bByteValue = ((Byte) message.M8(i.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        i3 i3VarA = i3.a();
        i3VarA.getClass();
        boolean zB = i3VarA.i(message.getClass()).b(message);
        if (shouldMemoize) {
            message.N8(i.SET_MEMOIZED_IS_INITIALIZED, zB ? message : null);
        }
        return zB;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.google.crypto.tink.shaded.protobuf.r1$a] */
    protected static r1.a j9(r1.a list) {
        int size = list.size();
        return list.a2(size == 0 ? 10 : size * 2);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.google.crypto.tink.shaded.protobuf.r1$b] */
    protected static r1.b k9(r1.b list) {
        int size = list.size();
        return list.a2(size == 0 ? 10 : size * 2);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.google.crypto.tink.shaded.protobuf.r1$f] */
    protected static r1.f l9(r1.f list) {
        int size = list.size();
        return list.a2(size == 0 ? 10 : size * 2);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.google.crypto.tink.shaded.protobuf.r1$g] */
    protected static r1.g m9(r1.g list) {
        int size = list.size();
        return list.a2(size == 0 ? 10 : size * 2);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.google.crypto.tink.shaded.protobuf.r1$j] */
    protected static r1.j n9(r1.j list) {
        int size = list.size();
        return list.a2(size == 0 ? 10 : size * 2);
    }

    protected static <E> r1.l<E> o9(r1.l<E> list) {
        int size = list.size();
        return list.a2(size == 0 ? 10 : size * 2);
    }

    protected static Object q9(o2 defaultInstance, String info, Object[] objects) {
        return new l3(defaultInstance, info, objects);
    }

    public static <ContainingType extends o2, Type> h<ContainingType, Type> s9(final ContainingType containingTypeDefaultInstance, final o2 messageDefaultInstance, final r1.d<?> enumTypeMap, final int number, final w4.b type, final boolean isPacked, final Class singularType) {
        return new h<>(containingTypeDefaultInstance, Collections.EMPTY_LIST, messageDefaultInstance, new g(enumTypeMap, number, type, true, isPacked), singularType);
    }

    public static <ContainingType extends o2, Type> h<ContainingType, Type> t9(final ContainingType containingTypeDefaultInstance, final Type defaultValue, final o2 messageDefaultInstance, final r1.d<?> enumTypeMap, final int number, final w4.b type, final Class singularType) {
        return new h<>(containingTypeDefaultInstance, defaultValue, messageDefaultInstance, new g(enumTypeMap, number, type, false, false), singularType);
    }

    protected static <T extends k1<T, ?>> T u9(T t10, InputStream inputStream) throws InvalidProtocolBufferException {
        T t11 = (T) G9(t10, inputStream, u0.d());
        x6(t11);
        return t11;
    }

    protected static <T extends k1<T, ?>> T v9(T t10, InputStream inputStream, u0 u0Var) throws InvalidProtocolBufferException {
        T t11 = (T) G9(t10, inputStream, u0Var);
        x6(t11);
        return t11;
    }

    protected static <T extends k1<T, ?>> T w9(T t10, u uVar) throws InvalidProtocolBufferException {
        T t11 = (T) x9(t10, uVar, u0.d());
        x6(t11);
        return t11;
    }

    private static <T extends k1<T, ?>> T x6(T message) throws InvalidProtocolBufferException {
        if (message == null || c9(message, true)) {
            return message;
        }
        InvalidProtocolBufferException invalidProtocolBufferExceptionA = message.u2().a();
        invalidProtocolBufferExceptionA.l(message);
        throw invalidProtocolBufferExceptionA;
    }

    protected static <T extends k1<T, ?>> T x9(T t10, u uVar, u0 u0Var) throws InvalidProtocolBufferException {
        T t11 = (T) H9(t10, uVar, u0Var);
        x6(t11);
        return t11;
    }

    private int y8(o3<?> nullableSchema) {
        if (nullableSchema != null) {
            return nullableSchema.d(this);
        }
        i3 i3VarA = i3.a();
        i3VarA.getClass();
        return i3VarA.i(getClass()).d(this);
    }

    protected static <T extends k1<T, ?>> T y9(T t10, z zVar) throws InvalidProtocolBufferException {
        return (T) z9(t10, zVar, u0.d());
    }

    protected static <T extends k1<T, ?>> T z9(T t10, z zVar, u0 u0Var) throws InvalidProtocolBufferException {
        T t11 = (T) J9(t10, zVar, u0Var);
        x6(t11);
        return t11;
    }

    Object E5() throws Exception {
        return M8(i.BUILD_MESSAGE_INFO);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.o2
    public int F1() {
        return g1(null);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.a
    int I() {
        return this.memoizedSerializedSize & Integer.MAX_VALUE;
    }

    void K6() {
        this.memoizedHashCode = 0;
    }

    protected final <MessageType extends k1<MessageType, BuilderType>, BuilderType extends b<MessageType, BuilderType>> BuilderType K8() {
        return (BuilderType) M8(i.NEW_BUILDER);
    }

    protected final <MessageType extends k1<MessageType, BuilderType>, BuilderType extends b<MessageType, BuilderType>> BuilderType L8(MessageType messagetype) {
        return (BuilderType) K8().l9(messagetype);
    }

    protected boolean L9(int tag, z input) throws IOException {
        if ((tag & 7) == 4) {
            return false;
        }
        V8();
        return this.unknownFields.i(tag, input);
    }

    protected Object M8(i method) {
        return O8(method, null, null);
    }

    void N6() {
        V2(Integer.MAX_VALUE);
    }

    @x
    protected Object N8(i method, Object arg0) {
        return O8(method, arg0, null);
    }

    void N9(int value) {
        this.memoizedHashCode = value;
    }

    protected abstract Object O8(i method, Object arg0, Object arg1);

    @Override // com.google.crypto.tink.shaded.protobuf.o2
    /* JADX INFO: renamed from: O9, reason: merged with bridge method [inline-methods] */
    public final BuilderType u1() {
        return (BuilderType) ((b) M8(i.NEW_BUILDER)).l9(this);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.a
    void V2(int size) {
        if (size < 0) {
            throw new IllegalStateException(android.support.v4.media.a.a("serialized size must be non-negative, was ", size));
        }
        this.memoizedSerializedSize = (size & Integer.MAX_VALUE) | (this.memoizedSerializedSize & Integer.MIN_VALUE);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.p2
    /* JADX INFO: renamed from: X8, reason: merged with bridge method [inline-methods] */
    public final MessageType U0() {
        return (MessageType) M8(i.GET_DEFAULT_INSTANCE);
    }

    int Y8() {
        return this.memoizedHashCode;
    }

    boolean a9() {
        return Y8() == 0;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.p2
    public final boolean b0() {
        return c9(this, true);
    }

    boolean d9() {
        return (this.memoizedSerializedSize & Integer.MIN_VALUE) != 0;
    }

    protected void e9() {
        i3 i3VarA = i3.a();
        i3VarA.getClass();
        i3VarA.i(getClass()).c(this);
        f9();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        i3 i3VarA = i3.a();
        i3VarA.getClass();
        return i3VarA.i(getClass()).equals(this, (k1) other);
    }

    void f9() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.a
    int g1(o3 schema) {
        if (d9()) {
            int iY8 = y8(schema);
            if (iY8 >= 0) {
                return iY8;
            }
            throw new IllegalStateException(android.support.v4.media.a.a("serialized size must be non-negative, was ", iY8));
        }
        if (I() != Integer.MAX_VALUE) {
            return I();
        }
        int iY82 = y8(schema);
        V2(iY82);
        return iY82;
    }

    protected void g9(int fieldNumber, u value) {
        V8();
        this.unknownFields.l(fieldNumber, value);
    }

    protected final void h9(o4 unknownFields) {
        this.unknownFields = o4.n(this.unknownFields, unknownFields);
    }

    public int hashCode() {
        if (d9()) {
            return j7();
        }
        if (a9()) {
            N9(j7());
        }
        return Y8();
    }

    protected void i9(int tag, int value) {
        V8();
        this.unknownFields.m(tag, value);
    }

    int j7() {
        i3 i3VarA = i3.a();
        i3VarA.getClass();
        return i3VarA.i(getClass()).hashCode(this);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.o2
    public final f3<MessageType> p2() {
        return (f3) M8(i.GET_PARSER);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.o2
    /* JADX INFO: renamed from: p9, reason: merged with bridge method [inline-methods] */
    public final BuilderType N1() {
        return (BuilderType) M8(i.NEW_BUILDER);
    }

    MessageType r9() {
        return (MessageType) M8(i.NEW_MUTABLE_INSTANCE);
    }

    public String toString() {
        return q2.f(this, super.toString());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.o2
    public void x7(CodedOutputStream output) throws IOException {
        i3 i3VarA = i3.a();
        i3VarA.getClass();
        i3VarA.i(getClass()).h(this, b0.T(output));
    }
}