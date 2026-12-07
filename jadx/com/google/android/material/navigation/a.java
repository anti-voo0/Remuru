package com.google.android.material.navigation;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.annotation.o0;
import androidx.annotation.q0;

/* JADX INFO: compiled from: DividerMenuItem.java */
/* JADX INFO: loaded from: classes4.dex */
class a implements MenuItem {
    a() {
    }

    @Override // android.view.MenuItem
    public boolean collapseActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean expandActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    @q0
    public ActionProvider getActionProvider() {
        return null;
    }

    @Override // android.view.MenuItem
    @q0
    public View getActionView() {
        return null;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return (char) 0;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return 0;
    }

    @Override // android.view.MenuItem
    @q0
    public Drawable getIcon() {
        return null;
    }

    @Override // android.view.MenuItem
    @q0
    public Intent getIntent() {
        return null;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return 0;
    }

    @Override // android.view.MenuItem
    @q0
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return (char) 0;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return 0;
    }

    @Override // android.view.MenuItem
    @q0
    public SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    @q0
    public CharSequence getTitle() {
        return null;
    }

    @Override // android.view.MenuItem
    @q0
    public CharSequence getTitleCondensed() {
        return null;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return false;
    }

    @Override // android.view.MenuItem
    @o0
    public MenuItem setActionProvider(@q0 ActionProvider actionProvider) {
        return null;
    }

    @Override // android.view.MenuItem
    @o0
    public MenuItem setActionView(int i10) {
        return null;
    }

    @Override // android.view.MenuItem
    @o0
    public MenuItem setAlphabeticShortcut(char c10) {
        return null;
    }

    @Override // android.view.MenuItem
    @o0
    public MenuItem setCheckable(boolean z10) {
        return null;
    }

    @Override // android.view.MenuItem
    @o0
    public MenuItem setChecked(boolean z10) {
        return null;
    }

    @Override // android.view.MenuItem
    @o0
    public MenuItem setEnabled(boolean z10) {
        return null;
    }

    @Override // android.view.MenuItem
    @o0
    public MenuItem setIcon(int i10) {
        return null;
    }

    @Override // android.view.MenuItem
    @o0
    public MenuItem setIntent(@q0 Intent intent) {
        return null;
    }

    @Override // android.view.MenuItem
    @o0
    public MenuItem setNumericShortcut(char c10) {
        return null;
    }

    @Override // android.view.MenuItem
    @o0
    public MenuItem setOnActionExpandListener(@q0 MenuItem.OnActionExpandListener onActionExpandListener) {
        return null;
    }

    @Override // android.view.MenuItem
    @o0
    public MenuItem setOnMenuItemClickListener(@q0 MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        return null;
    }

    @Override // android.view.MenuItem
    @o0
    public MenuItem setShortcut(char c10, char c11) {
        return null;
    }

    @Override // android.view.MenuItem
    public void setShowAsAction(int i10) {
    }

    @Override // android.view.MenuItem
    @o0
    public MenuItem setShowAsActionFlags(int i10) {
        return null;
    }

    @Override // android.view.MenuItem
    @o0
    public MenuItem setTitle(int i10) {
        return null;
    }

    @Override // android.view.MenuItem
    @o0
    public MenuItem setTitleCondensed(@q0 CharSequence charSequence) {
        return null;
    }

    @Override // android.view.MenuItem
    @o0
    public MenuItem setVisible(boolean z10) {
        return null;
    }

    @Override // android.view.MenuItem
    @o0
    public MenuItem setActionView(@q0 View view) {
        return null;
    }

    @Override // android.view.MenuItem
    @o0
    public MenuItem setIcon(@q0 Drawable drawable) {
        return null;
    }

    @Override // android.view.MenuItem
    @o0
    public MenuItem setTitle(@q0 CharSequence charSequence) {
        return null;
    }
}