package com.google.android.material.button;

import android.view.inspector.InspectionCompanion;
import android.view.inspector.PropertyMapper;
import android.view.inspector.PropertyReader;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.x0;
import k5.a;

/* JADX INFO: compiled from: MaterialButton$InspectionCompanion.java */
/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY})
@x0(29)
public final class g implements InspectionCompanion {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f78357a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f78358b;

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void readProperties(@o0 MaterialButton materialButton, @o0 PropertyReader propertyReader) {
        if (!this.f78357a) {
            throw androidx.appcompat.widget.g.a();
        }
        androidx.appcompat.widget.j.a(propertyReader, this.f78358b, materialButton.O());
    }

    public void mapProperties(@o0 PropertyMapper propertyMapper) {
        this.f78358b = androidx.appcompat.widget.l.a(propertyMapper, "iconPadding", a.c.f104713u6);
        this.f78357a = true;
    }
}