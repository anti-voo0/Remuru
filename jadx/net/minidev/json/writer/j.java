package net.minidev.json.writer;

import java.io.IOException;
import java.lang.reflect.Type;
import net.minidev.json.parser.ParseException;

/* JADX INFO: compiled from: JsonReaderI.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class j<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f112529b = "Invalid or non Implemented status";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f112530a;

    public j(i iVar) {
        this.f112530a = iVar;
    }

    public void a(Object obj, Object obj2) throws ParseException, IOException {
        throw new RuntimeException(f112529b + " addValue(Object current, Object value) in " + getClass());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public T b(Object obj) {
        return obj;
    }

    public Object c() {
        throw new RuntimeException(f112529b + " createArray() in " + getClass());
    }

    public Object d() {
        throw new RuntimeException(f112529b + " createObject() in " + getClass());
    }

    public Type e(String str) {
        throw new RuntimeException(f112529b + " getType(String key) in " + getClass() + " key=" + str);
    }

    public Object f(Object obj, String str) {
        throw new RuntimeException(f112529b + " getValue(Object current, String key) in " + getClass() + " key=" + str);
    }

    public void g(Object obj, String str, Object obj2) throws ParseException, IOException {
        throw new RuntimeException(f112529b + " setValue in " + getClass() + " key=" + str);
    }

    public j<?> h(String str) throws ParseException, IOException {
        throw new RuntimeException(f112529b + " startArray in " + getClass() + " key=" + str);
    }

    public j<?> i(String str) throws ParseException, IOException {
        throw new RuntimeException(f112529b + " startObject(String key) in " + getClass() + " key=" + str);
    }
}