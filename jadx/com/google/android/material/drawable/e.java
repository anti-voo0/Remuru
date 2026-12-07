package com.google.android.material.drawable;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;

/* JADX INFO: compiled from: ScaledDrawableWrapper.java */
/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public class e extends androidx.appcompat.graphics.drawable.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f79255b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f79256c;

    public e(@o0 Drawable drawable, int i10, int i11) {
        super(drawable);
        this.f79255b = new a(c(drawable), i10, i11);
    }

    @q0
    private Drawable.ConstantState c(@q0 Drawable drawable) {
        if (drawable != null) {
            return drawable.getConstantState();
        }
        return null;
    }

    @Override // androidx.appcompat.graphics.drawable.c
    public void b(@q0 Drawable drawable) {
        super.b(drawable);
        a aVar = this.f79255b;
        if (aVar != null) {
            aVar.f79257a = c(drawable);
            this.f79256c = false;
        }
    }

    @Override // android.graphics.drawable.Drawable
    @q0
    public Drawable.ConstantState getConstantState() {
        if (this.f79255b.d()) {
            return this.f79255b;
        }
        return null;
    }

    @Override // androidx.appcompat.graphics.drawable.c, android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f79255b.f79259c;
    }

    @Override // androidx.appcompat.graphics.drawable.c, android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f79255b.f79258b;
    }

    @Override // android.graphics.drawable.Drawable
    @o0
    public Drawable mutate() {
        if (!this.f79256c && super.mutate() == this) {
            Drawable drawableA = a();
            if (drawableA != null) {
                drawableA.mutate();
            }
            this.f79255b = new a(c(drawableA), this.f79255b.f79258b, this.f79255b.f79259c);
            this.f79256c = true;
        }
        return this;
    }

    /* JADX INFO: compiled from: ScaledDrawableWrapper.java */
    private static final class a extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Drawable.ConstantState f79257a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f79258b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f79259c;

        a(@q0 Drawable.ConstantState constantState, int i10, int i11) {
            this.f79257a = constantState;
            this.f79258b = i10;
            this.f79259c = i11;
        }

        boolean d() {
            return this.f79257a != null;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            Drawable.ConstantState constantState = this.f79257a;
            if (constantState != null) {
                return constantState.getChangingConfigurations();
            }
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @o0
        public Drawable newDrawable() {
            return new e(this.f79257a.newDrawable(), this.f79258b, this.f79259c);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @o0
        public Drawable newDrawable(@q0 Resources resources) {
            return new e(this.f79257a.newDrawable(resources), this.f79258b, this.f79259c);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @o0
        public Drawable newDrawable(@q0 Resources resources, @q0 Resources.Theme theme) {
            return new e(this.f79257a.newDrawable(resources, theme), this.f79258b, this.f79259c);
        }
    }
}