package androidx.core.view.accessibility;

import android.annotation.SuppressLint;
import android.os.Parcelable;
import android.view.View;
import android.view.accessibility.AccessibilityRecord;
import androidx.annotation.w0;
import java.util.List;

/* JADX INFO: compiled from: AccessibilityRecordCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AccessibilityRecord f43839a;

    @Deprecated
    public h0(Object obj) {
        this.f43839a = (AccessibilityRecord) obj;
    }

    @Deprecated
    public static h0 A(h0 h0Var) {
        return new h0(AccessibilityRecord.obtain(h0Var.f43839a));
    }

    @w0(expression = "record.setMaxScrollX(maxScrollX)")
    @Deprecated
    public static void N(AccessibilityRecord accessibilityRecord, int i10) {
        accessibilityRecord.setMaxScrollX(i10);
    }

    @w0(expression = "record.setMaxScrollY(maxScrollY)")
    @Deprecated
    public static void P(AccessibilityRecord accessibilityRecord, int i10) {
        accessibilityRecord.setMaxScrollY(i10);
    }

    @w0(expression = "record.setSource(root, virtualDescendantId)")
    @Deprecated
    public static void Y(AccessibilityRecord accessibilityRecord, View view, int i10) {
        accessibilityRecord.setSource(view, i10);
    }

    @w0(expression = "record.getMaxScrollX()")
    @Deprecated
    public static int j(AccessibilityRecord accessibilityRecord) {
        return accessibilityRecord.getMaxScrollX();
    }

    @w0(expression = "record.getMaxScrollY()")
    @Deprecated
    public static int l(AccessibilityRecord accessibilityRecord) {
        return accessibilityRecord.getMaxScrollY();
    }

    @Deprecated
    public static h0 z() {
        return new h0(AccessibilityRecord.obtain());
    }

    @Deprecated
    public void B() {
        this.f43839a.recycle();
    }

    @Deprecated
    public void C(int i10) {
        this.f43839a.setAddedCount(i10);
    }

    @Deprecated
    public void D(CharSequence charSequence) {
        this.f43839a.setBeforeText(charSequence);
    }

    @Deprecated
    public void E(boolean z10) {
        this.f43839a.setChecked(z10);
    }

    @Deprecated
    public void F(CharSequence charSequence) {
        this.f43839a.setClassName(charSequence);
    }

    @Deprecated
    public void G(CharSequence charSequence) {
        this.f43839a.setContentDescription(charSequence);
    }

    @Deprecated
    public void H(int i10) {
        this.f43839a.setCurrentItemIndex(i10);
    }

    @Deprecated
    public void I(boolean z10) {
        this.f43839a.setEnabled(z10);
    }

    @Deprecated
    public void J(int i10) {
        this.f43839a.setFromIndex(i10);
    }

    @Deprecated
    public void K(boolean z10) {
        this.f43839a.setFullScreen(z10);
    }

    @Deprecated
    public void L(int i10) {
        this.f43839a.setItemCount(i10);
    }

    @Deprecated
    public void M(int i10) {
        this.f43839a.setMaxScrollX(i10);
    }

    @Deprecated
    public void O(int i10) {
        this.f43839a.setMaxScrollY(i10);
    }

    @Deprecated
    public void Q(Parcelable parcelable) {
        this.f43839a.setParcelableData(parcelable);
    }

    @Deprecated
    public void R(boolean z10) {
        this.f43839a.setPassword(z10);
    }

    @Deprecated
    public void S(int i10) {
        this.f43839a.setRemovedCount(i10);
    }

    @Deprecated
    public void T(int i10) {
        this.f43839a.setScrollX(i10);
    }

    @Deprecated
    public void U(int i10) {
        this.f43839a.setScrollY(i10);
    }

    @Deprecated
    public void V(boolean z10) {
        this.f43839a.setScrollable(z10);
    }

    @SuppressLint({"KotlinPropertyAccess"})
    @Deprecated
    public void W(View view) {
        this.f43839a.setSource(view);
    }

    @Deprecated
    public void X(View view, int i10) {
        this.f43839a.setSource(view, i10);
    }

    @Deprecated
    public void Z(int i10) {
        this.f43839a.setToIndex(i10);
    }

    @Deprecated
    public int a() {
        return this.f43839a.getAddedCount();
    }

    @Deprecated
    public CharSequence b() {
        return this.f43839a.getBeforeText();
    }

    @Deprecated
    public CharSequence c() {
        return this.f43839a.getClassName();
    }

    @Deprecated
    public CharSequence d() {
        return this.f43839a.getContentDescription();
    }

    @Deprecated
    public int e() {
        return this.f43839a.getCurrentItemIndex();
    }

    @Deprecated
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        AccessibilityRecord accessibilityRecord = this.f43839a;
        return accessibilityRecord == null ? h0Var.f43839a == null : accessibilityRecord.equals(h0Var.f43839a);
    }

    @Deprecated
    public int f() {
        return this.f43839a.getFromIndex();
    }

    @Deprecated
    public Object g() {
        return this.f43839a;
    }

    @Deprecated
    public int h() {
        return this.f43839a.getItemCount();
    }

    @Deprecated
    public int hashCode() {
        AccessibilityRecord accessibilityRecord = this.f43839a;
        if (accessibilityRecord == null) {
            return 0;
        }
        return accessibilityRecord.hashCode();
    }

    @Deprecated
    public int i() {
        return this.f43839a.getMaxScrollX();
    }

    @Deprecated
    public int k() {
        return this.f43839a.getMaxScrollY();
    }

    @Deprecated
    public Parcelable m() {
        return this.f43839a.getParcelableData();
    }

    @Deprecated
    public int n() {
        return this.f43839a.getRemovedCount();
    }

    @Deprecated
    public int o() {
        return this.f43839a.getScrollX();
    }

    @Deprecated
    public int p() {
        return this.f43839a.getScrollY();
    }

    @SuppressLint({"KotlinPropertyAccess"})
    @Deprecated
    public b0 q() {
        return b0.u2(this.f43839a.getSource());
    }

    @Deprecated
    public List<CharSequence> r() {
        return this.f43839a.getText();
    }

    @Deprecated
    public int s() {
        return this.f43839a.getToIndex();
    }

    @Deprecated
    public int t() {
        return this.f43839a.getWindowId();
    }

    @Deprecated
    public boolean u() {
        return this.f43839a.isChecked();
    }

    @Deprecated
    public boolean v() {
        return this.f43839a.isEnabled();
    }

    @Deprecated
    public boolean w() {
        return this.f43839a.isFullScreen();
    }

    @Deprecated
    public boolean x() {
        return this.f43839a.isPassword();
    }

    @Deprecated
    public boolean y() {
        return this.f43839a.isScrollable();
    }
}