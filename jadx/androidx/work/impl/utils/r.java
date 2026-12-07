package androidx.work.impl.utils;

import android.annotation.SuppressLint;
import androidx.annotation.c1;
import androidx.lifecycle.z0;

/* JADX INFO: compiled from: LiveDataUtils.java */
/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY_GROUP})
public class r {

    /* JADX INFO: Add missing generic type declarations: [In] */
    /* JADX INFO: compiled from: LiveDataUtils.java */
    class a<In> implements androidx.lifecycle.c1<In> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Out f65810a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.work.impl.utils.taskexecutor.b f65811b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f65812c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ i.a f65813d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z0 f65814e;

        /* JADX INFO: renamed from: androidx.work.impl.utils.r$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LiveDataUtils.java */
        class RunnableC0662a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Object f65815a;

            RunnableC0662a(final Object val$input) {
                this.f65815a = val$input;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v3, types: [Out, java.lang.Object] */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // java.lang.Runnable
            public void run() {
                synchronized (a.this.f65812c) {
                    try {
                        ?? Apply = a.this.f65813d.apply(this.f65815a);
                        a aVar = a.this;
                        Out out = aVar.f65810a;
                        if (out == 0 && Apply != 0) {
                            aVar.f65810a = Apply;
                            aVar.f65814e.o(Apply);
                        } else if (out != 0 && !out.equals(Apply)) {
                            a aVar2 = a.this;
                            aVar2.f65810a = Apply;
                            aVar2.f65814e.o(Apply);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        a(final androidx.work.impl.utils.taskexecutor.b val$workTaskExecutor, final Object val$lock, final i.a val$mappingMethod, final z0 val$outputLiveData) {
            this.f65811b = val$workTaskExecutor;
            this.f65812c = val$lock;
            this.f65813d = val$mappingMethod;
            this.f65814e = val$outputLiveData;
        }

        @Override // androidx.lifecycle.c1
        public void onChanged(@androidx.annotation.q0 final In input) {
            this.f65811b.b(new RunnableC0662a(input));
        }
    }

    private r() {
    }

    @androidx.annotation.o0
    @SuppressLint({"LambdaLast"})
    public static <In, Out> androidx.lifecycle.v0<Out> a(@androidx.annotation.o0 androidx.lifecycle.v0<In> inputLiveData, @androidx.annotation.o0 final i.a<In, Out> mappingMethod, @androidx.annotation.o0 final androidx.work.impl.utils.taskexecutor.b workTaskExecutor) {
        Object obj = new Object();
        z0 z0Var = new z0();
        z0Var.s(inputLiveData, new a(workTaskExecutor, obj, mappingMethod, z0Var));
        return z0Var;
    }
}