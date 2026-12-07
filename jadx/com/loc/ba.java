package com.loc;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: DBOperation.java */
/* JADX INFO: loaded from: classes5.dex */
public final class ba {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Map<Class<? extends az>, az> f91632d = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private bd f91633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SQLiteDatabase f91634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private az f91635c;

    public ba(Context context, az azVar) {
        try {
            this.f91633a = new bd(context.getApplicationContext(), azVar.a(), azVar);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.f91635c = azVar;
    }

    private static ContentValues a(Object obj, bb bbVar) {
        ContentValues contentValues = new ContentValues();
        for (Field field : a(obj.getClass(), bbVar.b())) {
            field.setAccessible(true);
            a(obj, field, contentValues);
        }
        return contentValues;
    }

    private SQLiteDatabase b() {
        try {
            SQLiteDatabase sQLiteDatabase = this.f91634b;
            if (sQLiteDatabase == null || sQLiteDatabase.isReadOnly()) {
                SQLiteDatabase sQLiteDatabase2 = this.f91634b;
                if (sQLiteDatabase2 != null) {
                    sQLiteDatabase2.close();
                }
                this.f91634b = this.f91633a.getWritableDatabase();
            }
        } catch (Throwable th) {
            at.a(th, "dbs", "gwd");
        }
        return this.f91634b;
    }

    private SQLiteDatabase a() {
        try {
            if (this.f91634b == null) {
                this.f91634b = this.f91633a.getReadableDatabase();
            }
        } catch (Throwable th) {
            at.a(th, "dbs", "grd");
        }
        return this.f91634b;
    }

    private static <T> bb b(Class<T> cls) {
        Annotation annotation = cls.getAnnotation(bb.class);
        if (annotation != null) {
            return (bb) annotation;
        }
        return null;
    }

    public static synchronized az a(Class<? extends az> cls) throws IllegalAccessException, InstantiationException {
        try {
            if (f91632d.get(cls) == null) {
                f91632d.put(cls, cls.newInstance());
            }
        } catch (Throwable th) {
            throw th;
        }
        return f91632d.get(cls);
    }

    private <T> List<T> b(String str, Class<T> cls) {
        Throwable th;
        Cursor cursorQuery;
        Throwable th2;
        String str2;
        String str3;
        synchronized (this.f91635c) {
            try {
                ArrayList arrayList = new ArrayList();
                bb bbVarB = b((Class) cls);
                String strA = a(bbVarB);
                if (this.f91634b == null) {
                    this.f91634b = a();
                }
                if (this.f91634b == null || TextUtils.isEmpty(strA) || str == null) {
                    return arrayList;
                }
                try {
                    cursorQuery = this.f91634b.query(strA, null, str, null, null, null, null);
                    try {
                        if (cursorQuery == null) {
                            this.f91634b.close();
                            this.f91634b = null;
                            if (cursorQuery != null) {
                                try {
                                    cursorQuery.close();
                                } catch (Throwable th3) {
                                    at.a(th3, "dbs", "sld");
                                }
                            }
                            try {
                                SQLiteDatabase sQLiteDatabase = this.f91634b;
                                if (sQLiteDatabase != null) {
                                    sQLiteDatabase.close();
                                    this.f91634b = null;
                                }
                            } catch (Throwable th4) {
                                at.a(th4, "dbs", "sld");
                            }
                        } else {
                            while (cursorQuery.moveToNext()) {
                                arrayList.add(a(cursorQuery, cls, bbVarB));
                            }
                            try {
                                cursorQuery.close();
                            } catch (Throwable th5) {
                                at.a(th5, "dbs", "sld");
                            }
                            try {
                                SQLiteDatabase sQLiteDatabase2 = this.f91634b;
                                if (sQLiteDatabase2 != null) {
                                    sQLiteDatabase2.close();
                                    this.f91634b = null;
                                }
                            } catch (Throwable th6) {
                                th2 = th6;
                                str2 = "dbs";
                                str3 = "sld";
                                at.a(th2, str2, str3);
                            }
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        try {
                            at.a(th, "dbs", "sld");
                            if (cursorQuery != null) {
                                try {
                                    cursorQuery.close();
                                } catch (Throwable th8) {
                                    at.a(th8, "dbs", "sld");
                                }
                            }
                            try {
                                SQLiteDatabase sQLiteDatabase3 = this.f91634b;
                                if (sQLiteDatabase3 != null) {
                                    sQLiteDatabase3.close();
                                    this.f91634b = null;
                                }
                            } catch (Throwable th9) {
                                th2 = th9;
                                str2 = "dbs";
                                str3 = "sld";
                                at.a(th2, str2, str3);
                            }
                        } finally {
                        }
                    }
                } catch (Throwable th10) {
                    th = th10;
                    cursorQuery = null;
                }
                return arrayList;
            } catch (Throwable th11) {
                throw th11;
            }
        }
    }

    private static <T> T a(Cursor cursor, Class<T> cls, bb bbVar) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        Field[] fieldArrA = a((Class<?>) cls, bbVar.b());
        Constructor<T> declaredConstructor = cls.getDeclaredConstructor(null);
        declaredConstructor.setAccessible(true);
        T tNewInstance = declaredConstructor.newInstance(null);
        for (Field field : fieldArrA) {
            field.setAccessible(true);
            Annotation annotation = field.getAnnotation(bc.class);
            if (annotation != null) {
                bc bcVar = (bc) annotation;
                int iB = bcVar.b();
                int columnIndex = cursor.getColumnIndex(bcVar.a());
                switch (iB) {
                    case 1:
                        field.set(tNewInstance, Short.valueOf(cursor.getShort(columnIndex)));
                        break;
                    case 2:
                        field.set(tNewInstance, Integer.valueOf(cursor.getInt(columnIndex)));
                        break;
                    case 3:
                        field.set(tNewInstance, Float.valueOf(cursor.getFloat(columnIndex)));
                        break;
                    case 4:
                        field.set(tNewInstance, Double.valueOf(cursor.getDouble(columnIndex)));
                        break;
                    case 5:
                        field.set(tNewInstance, Long.valueOf(cursor.getLong(columnIndex)));
                        break;
                    case 6:
                        field.set(tNewInstance, cursor.getString(columnIndex));
                        break;
                    case 7:
                        field.set(tNewInstance, cursor.getBlob(columnIndex));
                        break;
                }
            }
        }
        return tNewInstance;
    }

    private <T> void b(T t10) {
        SQLiteDatabase sQLiteDatabase;
        synchronized (this.f91635c) {
            SQLiteDatabase sQLiteDatabaseB = b();
            this.f91634b = sQLiteDatabaseB;
            if (sQLiteDatabaseB == null) {
                return;
            }
            try {
                a(sQLiteDatabaseB, t10);
                sQLiteDatabase = this.f91634b;
            } catch (Throwable th) {
                try {
                    at.a(th, "dbs", "itd");
                    SQLiteDatabase sQLiteDatabase2 = this.f91634b;
                    if (sQLiteDatabase2 != null) {
                        sQLiteDatabase2.close();
                    }
                } catch (Throwable th2) {
                    SQLiteDatabase sQLiteDatabase3 = this.f91634b;
                    if (sQLiteDatabase3 != null) {
                        sQLiteDatabase3.close();
                        this.f91634b = null;
                    }
                    throw th2;
                }
            }
            if (sQLiteDatabase != null) {
                sQLiteDatabase.close();
                this.f91634b = null;
            }
        }
    }

    private static <T> String a(bb bbVar) {
        if (bbVar == null) {
            return null;
        }
        return bbVar.a();
    }

    private <T> void b(String str, Object obj) {
        a(str, obj);
    }

    public final <T> List<T> a(String str, Class<T> cls) {
        return b(str, (Class) cls);
    }

    private static <T> void a(SQLiteDatabase sQLiteDatabase, T t10) {
        bb bbVarB = b((Class) t10.getClass());
        String strA = a(bbVarB);
        if (TextUtils.isEmpty(strA) || sQLiteDatabase == null) {
            return;
        }
        sQLiteDatabase.insert(strA, null, a(t10, bbVarB));
    }

    private <T> void a(T t10) {
        b(t10);
    }

    public final void a(Object obj, String str) {
        synchronized (this.f91635c) {
            try {
                List listA = a(str, (Class) obj.getClass());
                if (listA == null || listA.size() == 0) {
                    a(obj);
                } else {
                    b(str, obj);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void a(Object obj, Field field, ContentValues contentValues) {
        Annotation annotation = field.getAnnotation(bc.class);
        if (annotation == null) {
            return;
        }
        bc bcVar = (bc) annotation;
        try {
            switch (bcVar.b()) {
                case 1:
                    contentValues.put(bcVar.a(), Short.valueOf(field.getShort(obj)));
                    break;
                case 2:
                    contentValues.put(bcVar.a(), Integer.valueOf(field.getInt(obj)));
                    break;
                case 3:
                    contentValues.put(bcVar.a(), Float.valueOf(field.getFloat(obj)));
                    break;
                case 4:
                    contentValues.put(bcVar.a(), Double.valueOf(field.getDouble(obj)));
                    break;
                case 5:
                    contentValues.put(bcVar.a(), Long.valueOf(field.getLong(obj)));
                    break;
                case 6:
                    contentValues.put(bcVar.a(), (String) field.get(obj));
                    break;
                case 7:
                    contentValues.put(bcVar.a(), (byte[]) field.get(obj));
                    break;
            }
        } catch (IllegalAccessException e10) {
            e10.printStackTrace();
        }
    }

    private <T> void a(String str, Object obj) {
        SQLiteDatabase sQLiteDatabase;
        synchronized (this.f91635c) {
            if (obj != null) {
                try {
                    bb bbVarB = b((Class) obj.getClass());
                    String strA = a(bbVarB);
                    if (!TextUtils.isEmpty(strA)) {
                        ContentValues contentValuesA = a(obj, bbVarB);
                        SQLiteDatabase sQLiteDatabaseB = b();
                        this.f91634b = sQLiteDatabaseB;
                        if (sQLiteDatabaseB != null) {
                            try {
                                sQLiteDatabaseB.update(strA, contentValuesA, str, null);
                                sQLiteDatabase = this.f91634b;
                            } catch (Throwable th) {
                                try {
                                    at.a(th, "dbs", "udd");
                                    SQLiteDatabase sQLiteDatabase2 = this.f91634b;
                                    if (sQLiteDatabase2 != null) {
                                        sQLiteDatabase2.close();
                                    }
                                } catch (Throwable th2) {
                                    SQLiteDatabase sQLiteDatabase3 = this.f91634b;
                                    if (sQLiteDatabase3 != null) {
                                        sQLiteDatabase3.close();
                                        this.f91634b = null;
                                    }
                                    throw th2;
                                }
                            }
                            if (sQLiteDatabase != null) {
                                sQLiteDatabase.close();
                                this.f91634b = null;
                            }
                        }
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    private static Field[] a(Class<?> cls, boolean z10) {
        if (cls == null) {
            return null;
        }
        return z10 ? cls.getSuperclass().getDeclaredFields() : cls.getDeclaredFields();
    }
}