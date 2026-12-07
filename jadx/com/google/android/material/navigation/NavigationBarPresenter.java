package com.google.android.material.navigation;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.ViewGroup;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.appcompat.view.menu.k;
import androidx.appcompat.view.menu.o;
import androidx.appcompat.view.menu.p;
import androidx.appcompat.view.menu.t;
import com.google.android.material.internal.ParcelableSparseArray;

/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public class NavigationBarPresenter implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private NavigationBarMenuView f79932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f79933b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f79934c;

    static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f79935a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @q0
        ParcelableSparseArray f79936b;

        class a implements Parcelable.Creator<SavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            @o0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(@o0 Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            @o0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        SavedState() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@o0 Parcel parcel, int i10) {
            parcel.writeInt(this.f79935a);
            parcel.writeParcelable(this.f79936b, 0);
        }

        SavedState(@o0 Parcel parcel) {
            this.f79935a = parcel.readInt();
            this.f79936b = (ParcelableSparseArray) parcel.readParcelable(getClass().getClassLoader());
        }
    }

    public void a(int i10) {
        this.f79934c = i10;
    }

    @Override // androidx.appcompat.view.menu.o
    public void b(@q0 androidx.appcompat.view.menu.h hVar, boolean z10) {
    }

    public void c(@o0 NavigationBarMenuView navigationBarMenuView) {
        this.f79932a = navigationBarMenuView;
    }

    @Override // androidx.appcompat.view.menu.o
    public boolean d(@q0 androidx.appcompat.view.menu.h hVar, @q0 k kVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.o
    @o0
    public Parcelable e() {
        SavedState savedState = new SavedState();
        savedState.f79935a = this.f79932a.T();
        savedState.f79936b = com.google.android.material.badge.c.i(this.f79932a.m());
        return savedState;
    }

    @Override // androidx.appcompat.view.menu.o
    public void f(boolean z10) {
        if (this.f79933b) {
            return;
        }
        if (z10) {
            this.f79932a.e();
        } else {
            this.f79932a.T0();
        }
    }

    @Override // androidx.appcompat.view.menu.o
    public boolean g() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.o
    public int getId() {
        return this.f79934c;
    }

    @Override // androidx.appcompat.view.menu.o
    public boolean h(@q0 androidx.appcompat.view.menu.h hVar, @q0 k kVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.o
    public void i(@o0 Context context, @o0 androidx.appcompat.view.menu.h hVar) {
        this.f79932a.c(hVar);
    }

    @Override // androidx.appcompat.view.menu.o
    public void j(@q0 o.a aVar) {
    }

    public void k(boolean z10) {
        this.f79933b = z10;
    }

    @Override // androidx.appcompat.view.menu.o
    public void l(@o0 Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.f79932a.R0(savedState.f79935a);
            this.f79932a.d0(com.google.android.material.badge.c.h(this.f79932a.getContext(), savedState.f79936b));
        }
    }

    @Override // androidx.appcompat.view.menu.o
    public boolean m(@q0 t tVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.o
    @q0
    public p n(@q0 ViewGroup viewGroup) {
        return this.f79932a;
    }
}