package com.google.common.util.concurrent;

import com.google.common.collect.a8;
import com.google.common.collect.w7;
import com.google.common.collect.y6;
import com.google.common.collect.y7;
import com.google.common.collect.y9;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@com.google.common.annotations.d
@o0
public class CycleDetectingLockFactory {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ConcurrentMap<Class<? extends Enum<?>>, Map<? extends Enum<?>, h>> f84764b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final s1 f84765c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ThreadLocal<ArrayList<h>> f84766d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final j f84767a;

    public static final class PotentialDeadlockException extends g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final g f84768c;

        /* synthetic */ PotentialDeadlockException(h hVar, h hVar2, g gVar, a aVar) {
            this(hVar, hVar2, gVar);
        }

        public g a() {
            return this.f84768c;
        }

        @Override // java.lang.Throwable
        public String getMessage() {
            String message = super.getMessage();
            Objects.requireNonNull(message);
            StringBuilder sb2 = new StringBuilder(message);
            for (Throwable cause = this.f84768c; cause != null; cause = cause.getCause()) {
                sb2.append(", ");
                sb2.append(cause.getMessage());
            }
            return sb2.toString();
        }

        private PotentialDeadlockException(h node1, h node2, g conflictingStackTrace) {
            super(node1, node2);
            this.f84768c = conflictingStackTrace;
            initCause(conflictingStackTrace);
        }
    }

    class a extends ThreadLocal<ArrayList<h>> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ArrayList<h> initialValue() {
            return w7.u(3);
        }
    }

    private interface b {
        h a();

        boolean b();
    }

    final class c extends ReentrantLock implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final h f84769a;

        /* synthetic */ c(CycleDetectingLockFactory cycleDetectingLockFactory, h hVar, boolean z10, a aVar) {
            this(hVar, z10);
        }

        @Override // com.google.common.util.concurrent.CycleDetectingLockFactory.b
        public h a() {
            return this.f84769a;
        }

        @Override // com.google.common.util.concurrent.CycleDetectingLockFactory.b
        public boolean b() {
            return isHeldByCurrentThread();
        }

        @Override // java.util.concurrent.locks.ReentrantLock, java.util.concurrent.locks.Lock
        public void lock() {
            CycleDetectingLockFactory.this.a(this);
            try {
                super.lock();
            } finally {
                CycleDetectingLockFactory.h(this);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantLock, java.util.concurrent.locks.Lock
        public void lockInterruptibly() throws InterruptedException {
            CycleDetectingLockFactory.this.a(this);
            try {
                super.lockInterruptibly();
            } finally {
                CycleDetectingLockFactory.h(this);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantLock, java.util.concurrent.locks.Lock
        public boolean tryLock() {
            CycleDetectingLockFactory.this.a(this);
            try {
                return super.tryLock();
            } finally {
                CycleDetectingLockFactory.h(this);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantLock, java.util.concurrent.locks.Lock
        public void unlock() {
            try {
                super.unlock();
            } finally {
                CycleDetectingLockFactory.h(this);
            }
        }

        private c(h lockGraphNode, boolean fair) {
            super(fair);
            lockGraphNode.getClass();
            this.f84769a = lockGraphNode;
        }

        @Override // java.util.concurrent.locks.ReentrantLock, java.util.concurrent.locks.Lock
        public boolean tryLock(long timeout, TimeUnit unit) throws InterruptedException {
            CycleDetectingLockFactory.this.a(this);
            try {
                return super.tryLock(timeout, unit);
            } finally {
                CycleDetectingLockFactory.h(this);
            }
        }
    }

    final class e extends ReentrantReadWriteLock implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f84773a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final f f84774b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final h f84775c;

        /* synthetic */ e(CycleDetectingLockFactory cycleDetectingLockFactory, h hVar, boolean z10, a aVar) {
            this(hVar, z10);
        }

        @Override // com.google.common.util.concurrent.CycleDetectingLockFactory.b
        public h a() {
            return this.f84775c;
        }

        @Override // com.google.common.util.concurrent.CycleDetectingLockFactory.b
        public boolean b() {
            return isWriteLockedByCurrentThread() || getReadHoldCount() > 0;
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock, java.util.concurrent.locks.ReadWriteLock
        public Lock readLock() {
            return this.f84773a;
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock, java.util.concurrent.locks.ReadWriteLock
        public Lock writeLock() {
            return this.f84774b;
        }

        private e(h lockGraphNode, boolean fair) {
            super(fair);
            this.f84773a = CycleDetectingLockFactory.this.new d(this);
            this.f84774b = CycleDetectingLockFactory.this.new f(this);
            lockGraphNode.getClass();
            this.f84775c = lockGraphNode;
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock, java.util.concurrent.locks.ReadWriteLock
        public ReentrantReadWriteLock.ReadLock readLock() {
            return this.f84773a;
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock, java.util.concurrent.locks.ReadWriteLock
        public ReentrantReadWriteLock.WriteLock writeLock() {
            return this.f84774b;
        }
    }

    private static class g extends IllegalStateException {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final StackTraceElement[] f84779a = new StackTraceElement[0];

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final y6<String> f84780b = y6.Q(CycleDetectingLockFactory.class.getName(), g.class.getName(), h.class.getName());

        g(h node1, h node2) {
            super(node1.d() + " -> " + node2.d());
            StackTraceElement[] stackTrace = getStackTrace();
            int length = stackTrace.length;
            for (int i10 = 0; i10 < length; i10++) {
                if (k.class.getName().equals(stackTrace[i10].getClassName())) {
                    setStackTrace(f84779a);
                    return;
                } else {
                    if (!f84780b.contains(stackTrace[i10].getClassName())) {
                        setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i10, length));
                        return;
                    }
                }
            }
        }
    }

    private static class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Map<h, g> f84781a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Map<h, PotentialDeadlockException> f84782b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final String f84783c;

        h(String lockName) {
            y7 y7Var = new y7();
            y7Var.l();
            this.f84781a = y7Var.i();
            y7 y7Var2 = new y7();
            y7Var2.l();
            this.f84782b = y7Var2.i();
            lockName.getClass();
            this.f84783c = lockName;
        }

        @tb.a
        private g c(h node, Set<h> seen) {
            if (!seen.add(this)) {
                return null;
            }
            g gVar = this.f84781a.get(node);
            if (gVar != null) {
                return gVar;
            }
            for (Map.Entry<h, g> entry : this.f84781a.entrySet()) {
                h key = entry.getKey();
                g gVarC = key.c(node, seen);
                if (gVarC != null) {
                    g gVar2 = new g(key, this);
                    gVar2.setStackTrace(entry.getValue().getStackTrace());
                    gVar2.initCause(gVarC);
                    return gVar2;
                }
            }
            return null;
        }

        void a(j policy, h acquiredLock) {
            com.google.common.base.j0.x0(this != acquiredLock, "Attempted to acquire multiple locks with the same rank %s", acquiredLock.d());
            if (this.f84781a.containsKey(acquiredLock)) {
                return;
            }
            PotentialDeadlockException potentialDeadlockException = this.f84782b.get(acquiredLock);
            a aVar = null;
            if (potentialDeadlockException != null) {
                policy.a(new PotentialDeadlockException(acquiredLock, this, potentialDeadlockException.a(), aVar));
                return;
            }
            g gVarC = acquiredLock.c(this, y9.z());
            if (gVarC == null) {
                this.f84781a.put(acquiredLock, new g(acquiredLock, this));
                return;
            }
            PotentialDeadlockException potentialDeadlockException2 = new PotentialDeadlockException(acquiredLock, this, gVarC, aVar);
            this.f84782b.put(acquiredLock, potentialDeadlockException2);
            policy.a(potentialDeadlockException2);
        }

        void b(j policy, List<h> acquiredLocks) {
            Iterator<h> it = acquiredLocks.iterator();
            while (it.hasNext()) {
                a(policy, it.next());
            }
        }

        String d() {
            return this.f84783c;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static abstract class i implements j {
        public static final i THROW = new a("THROW", 0);
        public static final i WARN = new b("WARN", 1);
        public static final i DISABLED = new c("DISABLED", 2);
        private static final /* synthetic */ i[] $VALUES = b();

        enum a extends i {
            a(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // com.google.common.util.concurrent.CycleDetectingLockFactory.j
            public void a(PotentialDeadlockException e10) {
                throw e10;
            }
        }

        enum b extends i {
            b(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // com.google.common.util.concurrent.CycleDetectingLockFactory.j
            public void a(PotentialDeadlockException e10) {
                CycleDetectingLockFactory.f84765c.a().log(Level.SEVERE, "Detected potential deadlock", (Throwable) e10);
            }
        }

        enum c extends i {
            c(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // com.google.common.util.concurrent.CycleDetectingLockFactory.j
            public void a(PotentialDeadlockException e10) {
            }
        }

        private i(String $enum$name, int $enum$ordinal) {
        }

        private static /* synthetic */ i[] b() {
            return new i[]{THROW, WARN, DISABLED};
        }

        public static i valueOf(String name) {
            return (i) Enum.valueOf(i.class, name);
        }

        public static i[] values() {
            return (i[]) $VALUES.clone();
        }

        i(String str, int i10, a aVar) {
        }
    }

    public interface j {
        void a(PotentialDeadlockException exception);
    }

    public static final class k<E extends Enum<E>> extends CycleDetectingLockFactory {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Map<E, h> f84784e;

        @com.google.common.annotations.e
        k(j policy, Map<E, h> lockGraphNodes) {
            super(policy, null);
            this.f84784e = lockGraphNodes;
        }

        public ReentrantLock o(E rank) {
            return p(rank, false);
        }

        public ReentrantLock p(E rank, boolean fair) {
            if (this.f84767a == i.DISABLED) {
                return new ReentrantLock(fair);
            }
            h hVar = this.f84784e.get(rank);
            Objects.requireNonNull(hVar);
            return new c(this, hVar, fair, null);
        }

        public ReentrantReadWriteLock q(E rank) {
            return r(rank, false);
        }

        public ReentrantReadWriteLock r(E rank, boolean fair) {
            if (this.f84767a == i.DISABLED) {
                return new ReentrantReadWriteLock(fair);
            }
            h hVar = this.f84784e.get(rank);
            Objects.requireNonNull(hVar);
            return new e(this, hVar, fair, null);
        }
    }

    static {
        y7 y7Var = new y7();
        y7Var.l();
        f84764b = y7Var.i();
        f84765c = new s1(CycleDetectingLockFactory.class);
        f84766d = new a();
    }

    /* synthetic */ CycleDetectingLockFactory(j jVar, a aVar) {
        this(jVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(b lock) {
        if (lock.b()) {
            return;
        }
        ArrayList<h> arrayList = f84766d.get();
        Objects.requireNonNull(arrayList);
        h hVarA = lock.a();
        hVarA.b(this.f84767a, arrayList);
        arrayList.add(hVarA);
    }

    @com.google.common.annotations.e
    static <E extends Enum<E>> Map<E, h> e(Class<E> clazz) {
        EnumMap enumMapW = a8.W(clazz);
        E[] enumConstants = clazz.getEnumConstants();
        int length = enumConstants.length;
        ArrayList arrayListU = w7.u(length);
        int i10 = 0;
        for (E e10 : enumConstants) {
            h hVar = new h(f(e10));
            arrayListU.add(hVar);
            enumMapW.put(e10, hVar);
        }
        for (int i11 = 1; i11 < length; i11++) {
            ((h) arrayListU.get(i11)).b(i.THROW, arrayListU.subList(0, i11));
        }
        while (i10 < length - 1) {
            i10++;
            ((h) arrayListU.get(i10)).b(i.DISABLED, arrayListU.subList(i10, length));
        }
        return Collections.unmodifiableMap(enumMapW);
    }

    private static String f(Enum<?> rank) {
        return rank.getDeclaringClass().getSimpleName() + "." + rank.name();
    }

    private static <E extends Enum<E>> Map<? extends E, h> g(Class<E> clazz) {
        ConcurrentMap<Class<? extends Enum<?>>, Map<? extends Enum<?>, h>> concurrentMap = f84764b;
        Map<? extends E, h> map = (Map) concurrentMap.get(clazz);
        if (map != null) {
            return map;
        }
        Map<? extends Enum<?>, h> mapE = e(clazz);
        return (Map) com.google.common.base.b0.a(concurrentMap.putIfAbsent(clazz, mapE), mapE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void h(b lock) {
        if (lock.b()) {
            return;
        }
        ArrayList<h> arrayList = f84766d.get();
        Objects.requireNonNull(arrayList);
        h hVarA = lock.a();
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == hVarA) {
                arrayList.remove(size);
                return;
            }
        }
    }

    public static CycleDetectingLockFactory i(j policy) {
        return new CycleDetectingLockFactory(policy);
    }

    public static <E extends Enum<E>> k<E> j(Class<E> enumClass, j policy) {
        enumClass.getClass();
        policy.getClass();
        return new k<>(policy, g(enumClass));
    }

    public ReentrantLock k(String lockName) {
        return l(lockName, false);
    }

    public ReentrantLock l(String lockName, boolean fair) {
        return this.f84767a == i.DISABLED ? new ReentrantLock(fair) : new c(this, new h(lockName), fair, null);
    }

    public ReentrantReadWriteLock m(String lockName) {
        return n(lockName, false);
    }

    public ReentrantReadWriteLock n(String lockName, boolean fair) {
        return this.f84767a == i.DISABLED ? new ReentrantReadWriteLock(fair) : new e(this, new h(lockName), fair, null);
    }

    private CycleDetectingLockFactory(j policy) {
        policy.getClass();
        this.f84767a = policy;
    }

    private class d extends ReentrantReadWriteLock.ReadLock {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @f7.m
        final e f84771a;

        d(e readWriteLock) {
            super(readWriteLock);
            this.f84771a = readWriteLock;
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock, java.util.concurrent.locks.Lock
        public void lock() {
            CycleDetectingLockFactory.this.a(this.f84771a);
            try {
                super.lock();
            } finally {
                CycleDetectingLockFactory.h(this.f84771a);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock, java.util.concurrent.locks.Lock
        public void lockInterruptibly() throws InterruptedException {
            CycleDetectingLockFactory.this.a(this.f84771a);
            try {
                super.lockInterruptibly();
            } finally {
                CycleDetectingLockFactory.h(this.f84771a);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock, java.util.concurrent.locks.Lock
        public boolean tryLock() {
            CycleDetectingLockFactory.this.a(this.f84771a);
            try {
                return super.tryLock();
            } finally {
                CycleDetectingLockFactory.h(this.f84771a);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock, java.util.concurrent.locks.Lock
        public void unlock() {
            try {
                super.unlock();
            } finally {
                CycleDetectingLockFactory.h(this.f84771a);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock, java.util.concurrent.locks.Lock
        public boolean tryLock(long timeout, TimeUnit unit) throws InterruptedException {
            CycleDetectingLockFactory.this.a(this.f84771a);
            try {
                return super.tryLock(timeout, unit);
            } finally {
                CycleDetectingLockFactory.h(this.f84771a);
            }
        }
    }

    private class f extends ReentrantReadWriteLock.WriteLock {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @f7.m
        final e f84777a;

        f(e readWriteLock) {
            super(readWriteLock);
            this.f84777a = readWriteLock;
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock, java.util.concurrent.locks.Lock
        public void lock() {
            CycleDetectingLockFactory.this.a(this.f84777a);
            try {
                super.lock();
            } finally {
                CycleDetectingLockFactory.h(this.f84777a);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock, java.util.concurrent.locks.Lock
        public void lockInterruptibly() throws InterruptedException {
            CycleDetectingLockFactory.this.a(this.f84777a);
            try {
                super.lockInterruptibly();
            } finally {
                CycleDetectingLockFactory.h(this.f84777a);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock, java.util.concurrent.locks.Lock
        public boolean tryLock() {
            CycleDetectingLockFactory.this.a(this.f84777a);
            try {
                return super.tryLock();
            } finally {
                CycleDetectingLockFactory.h(this.f84777a);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock, java.util.concurrent.locks.Lock
        public void unlock() {
            try {
                super.unlock();
            } finally {
                CycleDetectingLockFactory.h(this.f84777a);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock, java.util.concurrent.locks.Lock
        public boolean tryLock(long timeout, TimeUnit unit) throws InterruptedException {
            CycleDetectingLockFactory.this.a(this.f84777a);
            try {
                return super.tryLock(timeout, unit);
            } finally {
                CycleDetectingLockFactory.h(this.f84777a);
            }
        }
    }
}