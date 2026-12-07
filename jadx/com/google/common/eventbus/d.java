package com.google.common.eventbus;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: compiled from: Dispatcher.java */
/* JADX INFO: loaded from: classes4.dex */
@e
abstract class d {

    /* JADX INFO: compiled from: Dispatcher.java */
    private static final class b extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final b f83775a = new b();

        private b() {
        }

        @Override // com.google.common.eventbus.d
        void a(Object event, Iterator<j> subscribers) {
            event.getClass();
            while (subscribers.hasNext()) {
                subscribers.next().d(event);
            }
        }
    }

    /* JADX INFO: compiled from: Dispatcher.java */
    private static final class c extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ConcurrentLinkedQueue<a> f83776a;

        /* JADX INFO: compiled from: Dispatcher.java */
        private static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Object f83777a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final j f83778b;

            private a(Object event, j subscriber) {
                this.f83777a = event;
                this.f83778b = subscriber;
            }
        }

        private c() {
            this.f83776a = new ConcurrentLinkedQueue<>();
        }

        @Override // com.google.common.eventbus.d
        void a(Object event, Iterator<j> subscribers) {
            event.getClass();
            while (subscribers.hasNext()) {
                this.f83776a.add(new a(event, subscribers.next()));
            }
            while (true) {
                a aVarPoll = this.f83776a.poll();
                if (aVarPoll == null) {
                    return;
                } else {
                    aVarPoll.f83778b.d(aVarPoll.f83777a);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.google.common.eventbus.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Dispatcher.java */
    private static final class C0886d extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ThreadLocal<Queue<c>> f83779a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ThreadLocal<Boolean> f83780b;

        /* JADX INFO: renamed from: com.google.common.eventbus.d$d$a */
        /* JADX INFO: compiled from: Dispatcher.java */
        class a extends ThreadLocal<Queue<c>> {
            a() {
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // java.lang.ThreadLocal
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Queue<c> initialValue() {
                return new ArrayDeque();
            }
        }

        /* JADX INFO: renamed from: com.google.common.eventbus.d$d$b */
        /* JADX INFO: compiled from: Dispatcher.java */
        class b extends ThreadLocal<Boolean> {
            b() {
            }

            protected Boolean a() {
                return Boolean.FALSE;
            }

            @Override // java.lang.ThreadLocal
            protected /* bridge */ /* synthetic */ Boolean initialValue() {
                return Boolean.FALSE;
            }
        }

        /* JADX INFO: renamed from: com.google.common.eventbus.d$d$c */
        /* JADX INFO: compiled from: Dispatcher.java */
        private static final class c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Object f83783a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final Iterator<j> f83784b;

            private c(Object event, Iterator<j> subscribers) {
                this.f83783a = event;
                this.f83784b = subscribers;
            }
        }

        private C0886d() {
            this.f83779a = new a();
            this.f83780b = new b();
        }

        @Override // com.google.common.eventbus.d
        void a(Object event, Iterator<j> subscribers) {
            event.getClass();
            subscribers.getClass();
            Queue<c> queue = this.f83779a.get();
            Objects.requireNonNull(queue);
            Queue<c> queue2 = queue;
            queue2.offer(new c(event, subscribers));
            if (this.f83780b.get().booleanValue()) {
                return;
            }
            this.f83780b.set(Boolean.TRUE);
            while (true) {
                try {
                    c cVarPoll = queue2.poll();
                    if (cVarPoll == null) {
                        return;
                    }
                    while (cVarPoll.f83784b.hasNext()) {
                        ((j) cVarPoll.f83784b.next()).d(cVarPoll.f83783a);
                    }
                } finally {
                    this.f83780b.remove();
                    this.f83779a.remove();
                }
            }
        }
    }

    d() {
    }

    static d b() {
        return b.f83775a;
    }

    static d c() {
        return new c();
    }

    static d d() {
        return new C0886d();
    }

    abstract void a(Object event, Iterator<j> subscribers);
}