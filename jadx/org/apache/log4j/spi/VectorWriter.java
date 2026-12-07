package org.apache.log4j.spi;

import java.io.PrintWriter;
import java.util.Vector;

/* JADX INFO: loaded from: classes7.dex */
class VectorWriter extends PrintWriter {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Vector f116341v;

    VectorWriter() {
        super(new NullWriter());
        this.f116341v = new Vector();
    }

    @Override // java.io.PrintWriter
    public void print(Object obj) {
        this.f116341v.addElement(String.valueOf(obj));
    }

    @Override // java.io.PrintWriter
    public void println(Object obj) {
        this.f116341v.addElement(String.valueOf(obj));
    }

    public String[] toStringArray() {
        int size = this.f116341v.size();
        String[] strArr = new String[size];
        for (int i10 = 0; i10 < size; i10++) {
            strArr[i10] = (String) this.f116341v.elementAt(i10);
        }
        return strArr;
    }

    @Override // java.io.PrintWriter, java.io.Writer
    public void write(char[] cArr) {
        this.f116341v.addElement(new String(cArr));
    }

    @Override // java.io.PrintWriter
    public void print(char[] cArr) {
        this.f116341v.addElement(new String(cArr));
    }

    @Override // java.io.PrintWriter
    public void println(char[] cArr) {
        this.f116341v.addElement(new String(cArr));
    }

    @Override // java.io.PrintWriter, java.io.Writer
    public void write(char[] cArr, int i10, int i11) {
        this.f116341v.addElement(new String(cArr, i10, i11));
    }

    @Override // java.io.PrintWriter
    public void print(String str) {
        this.f116341v.addElement(str);
    }

    @Override // java.io.PrintWriter
    public void println(String str) {
        this.f116341v.addElement(str);
    }

    @Override // java.io.PrintWriter, java.io.Writer
    public void write(String str, int i10, int i11) {
        this.f116341v.addElement(str.substring(i10, i11 + i10));
    }

    @Override // java.io.PrintWriter, java.io.Writer
    public void write(String str) {
        this.f116341v.addElement(str);
    }
}