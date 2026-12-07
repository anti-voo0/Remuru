package com.google.android.gms.common.internal.safeparcel;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.util.SparseLongArray;
import androidx.annotation.o0;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public class SafeParcelWriter {
    private SafeParcelWriter() {
    }

    public static int beginObjectHeader(@o0 Parcel parcel) {
        return zza(parcel, 20293);
    }

    public static void finishObjectHeader(@o0 Parcel parcel, int i10) {
        zzb(parcel, i10);
    }

    public static void writeBigDecimal(@o0 Parcel parcel, int i10, @o0 BigDecimal bigDecimal, boolean z10) {
        if (bigDecimal == null) {
            if (z10) {
                zzc(parcel, i10, 0);
            }
        } else {
            int iZza = zza(parcel, i10);
            parcel.writeByteArray(bigDecimal.unscaledValue().toByteArray());
            parcel.writeInt(bigDecimal.scale());
            zzb(parcel, iZza);
        }
    }

    public static void writeBigDecimalArray(@o0 Parcel parcel, int i10, @o0 BigDecimal[] bigDecimalArr, boolean z10) {
        if (bigDecimalArr == null) {
            if (z10) {
                zzc(parcel, i10, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i10);
        int length = bigDecimalArr.length;
        parcel.writeInt(length);
        for (int i11 = 0; i11 < length; i11++) {
            parcel.writeByteArray(bigDecimalArr[i11].unscaledValue().toByteArray());
            parcel.writeInt(bigDecimalArr[i11].scale());
        }
        zzb(parcel, iZza);
    }

    public static void writeBigInteger(@o0 Parcel parcel, int i10, @o0 BigInteger bigInteger, boolean z10) {
        if (bigInteger == null) {
            if (z10) {
                zzc(parcel, i10, 0);
            }
        } else {
            int iZza = zza(parcel, i10);
            parcel.writeByteArray(bigInteger.toByteArray());
            zzb(parcel, iZza);
        }
    }

    public static void writeBigIntegerArray(@o0 Parcel parcel, int i10, @o0 BigInteger[] bigIntegerArr, boolean z10) {
        if (bigIntegerArr == null) {
            if (z10) {
                zzc(parcel, i10, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i10);
        parcel.writeInt(bigIntegerArr.length);
        for (BigInteger bigInteger : bigIntegerArr) {
            parcel.writeByteArray(bigInteger.toByteArray());
        }
        zzb(parcel, iZza);
    }

    public static void writeBoolean(@o0 Parcel parcel, int i10, boolean z10) {
        zzc(parcel, i10, 4);
        parcel.writeInt(z10 ? 1 : 0);
    }

    public static void writeBooleanArray(@o0 Parcel parcel, int i10, @o0 boolean[] zArr, boolean z10) {
        if (zArr == null) {
            if (z10) {
                zzc(parcel, i10, 0);
            }
        } else {
            int iZza = zza(parcel, i10);
            parcel.writeBooleanArray(zArr);
            zzb(parcel, iZza);
        }
    }

    public static void writeBooleanList(@o0 Parcel parcel, int i10, @o0 List<Boolean> list, boolean z10) {
        if (list == null) {
            if (z10) {
                zzc(parcel, i10, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i10);
        int size = list.size();
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            parcel.writeInt(list.get(i11).booleanValue() ? 1 : 0);
        }
        zzb(parcel, iZza);
    }

    public static void writeBooleanObject(@o0 Parcel parcel, int i10, @o0 Boolean bool, boolean z10) {
        if (bool != null) {
            zzc(parcel, i10, 4);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        } else if (z10) {
            zzc(parcel, i10, 0);
        }
    }

    public static void writeBundle(@o0 Parcel parcel, int i10, @o0 Bundle bundle, boolean z10) {
        if (bundle == null) {
            if (z10) {
                zzc(parcel, i10, 0);
            }
        } else {
            int iZza = zza(parcel, i10);
            parcel.writeBundle(bundle);
            zzb(parcel, iZza);
        }
    }

    public static void writeByte(@o0 Parcel parcel, int i10, byte b10) {
        zzc(parcel, i10, 4);
        parcel.writeInt(b10);
    }

    public static void writeByteArray(@o0 Parcel parcel, int i10, @o0 byte[] bArr, boolean z10) {
        if (bArr == null) {
            if (z10) {
                zzc(parcel, i10, 0);
            }
        } else {
            int iZza = zza(parcel, i10);
            parcel.writeByteArray(bArr);
            zzb(parcel, iZza);
        }
    }

    public static void writeByteArrayArray(@o0 Parcel parcel, int i10, @o0 byte[][] bArr, boolean z10) {
        if (bArr == null) {
            if (z10) {
                zzc(parcel, i10, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i10);
        parcel.writeInt(bArr.length);
        for (byte[] bArr2 : bArr) {
            parcel.writeByteArray(bArr2);
        }
        zzb(parcel, iZza);
    }

    public static void writeByteArraySparseArray(@o0 Parcel parcel, int i10, @o0 SparseArray<byte[]> sparseArray, boolean z10) {
        if (sparseArray == null) {
            if (z10) {
                zzc(parcel, i10, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i10);
        int size = sparseArray.size();
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            parcel.writeInt(sparseArray.keyAt(i11));
            parcel.writeByteArray(sparseArray.valueAt(i11));
        }
        zzb(parcel, iZza);
    }

    public static void writeChar(@o0 Parcel parcel, int i10, char c10) {
        zzc(parcel, i10, 4);
        parcel.writeInt(c10);
    }

    public static void writeCharArray(@o0 Parcel parcel, int i10, @o0 char[] cArr, boolean z10) {
        if (cArr == null) {
            if (z10) {
                zzc(parcel, i10, 0);
            }
        } else {
            int iZza = zza(parcel, i10);
            parcel.writeCharArray(cArr);
            zzb(parcel, iZza);
        }
    }

    public static void writeDouble(@o0 Parcel parcel, int i10, double d10) {
        zzc(parcel, i10, 8);
        parcel.writeDouble(d10);
    }

    public static void writeDoubleArray(@o0 Parcel parcel, int i10, @o0 double[] dArr, boolean z10) {
        if (dArr == null) {
            if (z10) {
                zzc(parcel, i10, 0);
            }
        } else {
            int iZza = zza(parcel, i10);
            parcel.writeDoubleArray(dArr);
            zzb(parcel, iZza);
        }
    }

    public static void writeDoubleList(@o0 Parcel parcel, int i10, @o0 List<Double> list, boolean z10) {
        if (list == null) {
            if (z10) {
                zzc(parcel, i10, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i10);
        int size = list.size();
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            parcel.writeDouble(list.get(i11).doubleValue());
        }
        zzb(parcel, iZza);
    }

    public static void writeDoubleObject(@o0 Parcel parcel, int i10, @o0 Double d10, boolean z10) {
        if (d10 != null) {
            zzc(parcel, i10, 8);
            parcel.writeDouble(d10.doubleValue());
        } else if (z10) {
            zzc(parcel, i10, 0);
        }
    }

    public static void writeDoubleSparseArray(@o0 Parcel parcel, int i10, @o0 SparseArray<Double> sparseArray, boolean z10) {
        if (sparseArray == null) {
            if (z10) {
                zzc(parcel, i10, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i10);
        int size = sparseArray.size();
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            parcel.writeInt(sparseArray.keyAt(i11));
            parcel.writeDouble(sparseArray.valueAt(i11).doubleValue());
        }
        zzb(parcel, iZza);
    }

    public static void writeFloat(@o0 Parcel parcel, int i10, float f10) {
        zzc(parcel, i10, 4);
        parcel.writeFloat(f10);
    }

    public static void writeFloatArray(@o0 Parcel parcel, int i10, @o0 float[] fArr, boolean z10) {
        if (fArr == null) {
            if (z10) {
                zzc(parcel, i10, 0);
            }
        } else {
            int iZza = zza(parcel, i10);
            parcel.writeFloatArray(fArr);
            zzb(parcel, iZza);
        }
    }

    public static void writeFloatList(@o0 Parcel parcel, int i10, @o0 List<Float> list, boolean z10) {
        if (list == null) {
            if (z10) {
                zzc(parcel, i10, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i10);
        int size = list.size();
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            parcel.writeFloat(list.get(i11).floatValue());
        }
        zzb(parcel, iZza);
    }

    public static void writeFloatObject(@o0 Parcel parcel, int i10, @o0 Float f10, boolean z10) {
        if (f10 != null) {
            zzc(parcel, i10, 4);
            parcel.writeFloat(f10.floatValue());
        } else if (z10) {
            zzc(parcel, i10, 0);
        }
    }

    public static void writeFloatSparseArray(@o0 Parcel parcel, int i10, @o0 SparseArray<Float> sparseArray, boolean z10) {
        if (sparseArray == null) {
            if (z10) {
                zzc(parcel, i10, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i10);
        int size = sparseArray.size();
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            parcel.writeInt(sparseArray.keyAt(i11));
            parcel.writeFloat(sparseArray.valueAt(i11).floatValue());
        }
        zzb(parcel, iZza);
    }

    public static void writeIBinder(@o0 Parcel parcel, int i10, @o0 IBinder iBinder, boolean z10) {
        if (iBinder == null) {
            if (z10) {
                zzc(parcel, i10, 0);
            }
        } else {
            int iZza = zza(parcel, i10);
            parcel.writeStrongBinder(iBinder);
            zzb(parcel, iZza);
        }
    }

    public static void writeIBinderArray(@o0 Parcel parcel, int i10, @o0 IBinder[] iBinderArr, boolean z10) {
        if (iBinderArr == null) {
            if (z10) {
                zzc(parcel, i10, 0);
            }
        } else {
            int iZza = zza(parcel, i10);
            parcel.writeBinderArray(iBinderArr);
            zzb(parcel, iZza);
        }
    }

    public static void writeIBinderList(@o0 Parcel parcel, int i10, @o0 List<IBinder> list, boolean z10) {
        if (list == null) {
            if (z10) {
                zzc(parcel, i10, 0);
            }
        } else {
            int iZza = zza(parcel, i10);
            parcel.writeBinderList(list);
            zzb(parcel, iZza);
        }
    }

    public static void writeIBinderSparseArray(@o0 Parcel parcel, int i10, @o0 SparseArray<IBinder> sparseArray, boolean z10) {
        if (sparseArray == null) {
            if (z10) {
                zzc(parcel, i10, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i10);
        int size = sparseArray.size();
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            parcel.writeInt(sparseArray.keyAt(i11));
            parcel.writeStrongBinder(sparseArray.valueAt(i11));
        }
        zzb(parcel, iZza);
    }

    public static void writeInt(@o0 Parcel parcel, int i10, int i11) {
        zzc(parcel, i10, 4);
        parcel.writeInt(i11);
    }

    public static void writeIntArray(@o0 Parcel parcel, int i10, @o0 int[] iArr, boolean z10) {
        if (iArr == null) {
            if (z10) {
                zzc(parcel, i10, 0);
            }
        } else {
            int iZza = zza(parcel, i10);
            parcel.writeIntArray(iArr);
            zzb(parcel, iZza);
        }
    }

    public static void writeIntegerList(@o0 Parcel parcel, int i10, @o0 List<Integer> list, boolean z10) {
        if (list == null) {
            if (z10) {
                zzc(parcel, i10, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i10);
        int size = list.size();
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            parcel.writeInt(list.get(i11).intValue());
        }
        zzb(parcel, iZza);
    }

    public static void writeIntegerObject(@o0 Parcel parcel, int i10, @o0 Integer num, boolean z10) {
        if (num != null) {
            zzc(parcel, i10, 4);
            parcel.writeInt(num.intValue());
        } else if (z10) {
            zzc(parcel, i10, 0);
        }
    }

    public static void writeList(@o0 Parcel parcel, int i10, @o0 List list, boolean z10) {
        if (list == null) {
            if (z10) {
                zzc(parcel, i10, 0);
            }
        } else {
            int iZza = zza(parcel, i10);
            parcel.writeList(list);
            zzb(parcel, iZza);
        }
    }

    public static void writeLong(@o0 Parcel parcel, int i10, long j10) {
        zzc(parcel, i10, 8);
        parcel.writeLong(j10);
    }

    public static void writeLongArray(@o0 Parcel parcel, int i10, @o0 long[] jArr, boolean z10) {
        if (jArr == null) {
            if (z10) {
                zzc(parcel, i10, 0);
            }
        } else {
            int iZza = zza(parcel, i10);
            parcel.writeLongArray(jArr);
            zzb(parcel, iZza);
        }
    }

    public static void writeLongList(@o0 Parcel parcel, int i10, @o0 List<Long> list, boolean z10) {
        if (list == null) {
            if (z10) {
                zzc(parcel, i10, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i10);
        int size = list.size();
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            parcel.writeLong(list.get(i11).longValue());
        }
        zzb(parcel, iZza);
    }

    public static void writeLongObject(@o0 Parcel parcel, int i10, @o0 Long l10, boolean z10) {
        if (l10 != null) {
            zzc(parcel, i10, 8);
            parcel.writeLong(l10.longValue());
        } else if (z10) {
            zzc(parcel, i10, 0);
        }
    }

    public static void writeParcel(@o0 Parcel parcel, int i10, @o0 Parcel parcel2, boolean z10) {
        if (parcel2 == null) {
            if (z10) {
                zzc(parcel, i10, 0);
            }
        } else {
            int iZza = zza(parcel, i10);
            parcel.appendFrom(parcel2, 0, parcel2.dataSize());
            zzb(parcel, iZza);
        }
    }

    public static void writeParcelArray(@o0 Parcel parcel, int i10, @o0 Parcel[] parcelArr, boolean z10) {
        if (parcelArr == null) {
            if (z10) {
                zzc(parcel, i10, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i10);
        parcel.writeInt(parcelArr.length);
        for (Parcel parcel2 : parcelArr) {
            if (parcel2 != null) {
                parcel.writeInt(parcel2.dataSize());
                parcel.appendFrom(parcel2, 0, parcel2.dataSize());
            } else {
                parcel.writeInt(0);
            }
        }
        zzb(parcel, iZza);
    }

    public static void writeParcelList(@o0 Parcel parcel, int i10, @o0 List<Parcel> list, boolean z10) {
        if (list == null) {
            if (z10) {
                zzc(parcel, i10, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i10);
        int size = list.size();
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            Parcel parcel2 = list.get(i11);
            if (parcel2 != null) {
                parcel.writeInt(parcel2.dataSize());
                parcel.appendFrom(parcel2, 0, parcel2.dataSize());
            } else {
                parcel.writeInt(0);
            }
        }
        zzb(parcel, iZza);
    }

    public static void writeParcelSparseArray(@o0 Parcel parcel, int i10, @o0 SparseArray<Parcel> sparseArray, boolean z10) {
        if (sparseArray == null) {
            if (z10) {
                zzc(parcel, i10, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i10);
        int size = sparseArray.size();
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            parcel.writeInt(sparseArray.keyAt(i11));
            Parcel parcelValueAt = sparseArray.valueAt(i11);
            if (parcelValueAt != null) {
                parcel.writeInt(parcelValueAt.dataSize());
                parcel.appendFrom(parcelValueAt, 0, parcelValueAt.dataSize());
            } else {
                parcel.writeInt(0);
            }
        }
        zzb(parcel, iZza);
    }

    public static void writeParcelable(@o0 Parcel parcel, int i10, @o0 Parcelable parcelable, int i11, boolean z10) {
        if (parcelable == null) {
            if (z10) {
                zzc(parcel, i10, 0);
            }
        } else {
            int iZza = zza(parcel, i10);
            parcelable.writeToParcel(parcel, i11);
            zzb(parcel, iZza);
        }
    }

    public static void writePendingIntent(@o0 Parcel parcel, int i10, @o0 PendingIntent pendingIntent, boolean z10) {
        if (pendingIntent == null) {
            if (z10) {
                zzc(parcel, i10, 0);
            }
        } else {
            int iZza = zza(parcel, i10);
            PendingIntent.writePendingIntentOrNullToParcel(pendingIntent, parcel);
            zzb(parcel, iZza);
        }
    }

    public static void writeShort(@o0 Parcel parcel, int i10, short s10) {
        zzc(parcel, i10, 4);
        parcel.writeInt(s10);
    }

    public static void writeSparseBooleanArray(@o0 Parcel parcel, int i10, @o0 SparseBooleanArray sparseBooleanArray, boolean z10) {
        if (sparseBooleanArray == null) {
            if (z10) {
                zzc(parcel, i10, 0);
            }
        } else {
            int iZza = zza(parcel, i10);
            parcel.writeSparseBooleanArray(sparseBooleanArray);
            zzb(parcel, iZza);
        }
    }

    public static void writeSparseIntArray(@o0 Parcel parcel, int i10, @o0 SparseIntArray sparseIntArray, boolean z10) {
        if (sparseIntArray == null) {
            if (z10) {
                zzc(parcel, i10, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i10);
        int size = sparseIntArray.size();
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            parcel.writeInt(sparseIntArray.keyAt(i11));
            parcel.writeInt(sparseIntArray.valueAt(i11));
        }
        zzb(parcel, iZza);
    }

    public static void writeSparseLongArray(@o0 Parcel parcel, int i10, @o0 SparseLongArray sparseLongArray, boolean z10) {
        if (sparseLongArray == null) {
            if (z10) {
                zzc(parcel, i10, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i10);
        int size = sparseLongArray.size();
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            parcel.writeInt(sparseLongArray.keyAt(i11));
            parcel.writeLong(sparseLongArray.valueAt(i11));
        }
        zzb(parcel, iZza);
    }

    public static void writeString(@o0 Parcel parcel, int i10, @o0 String str, boolean z10) {
        if (str == null) {
            if (z10) {
                zzc(parcel, i10, 0);
            }
        } else {
            int iZza = zza(parcel, i10);
            parcel.writeString(str);
            zzb(parcel, iZza);
        }
    }

    public static void writeStringArray(@o0 Parcel parcel, int i10, @o0 String[] strArr, boolean z10) {
        if (strArr == null) {
            if (z10) {
                zzc(parcel, i10, 0);
            }
        } else {
            int iZza = zza(parcel, i10);
            parcel.writeStringArray(strArr);
            zzb(parcel, iZza);
        }
    }

    public static void writeStringList(@o0 Parcel parcel, int i10, @o0 List<String> list, boolean z10) {
        if (list == null) {
            if (z10) {
                zzc(parcel, i10, 0);
            }
        } else {
            int iZza = zza(parcel, i10);
            parcel.writeStringList(list);
            zzb(parcel, iZza);
        }
    }

    public static void writeStringSparseArray(@o0 Parcel parcel, int i10, @o0 SparseArray<String> sparseArray, boolean z10) {
        if (sparseArray == null) {
            if (z10) {
                zzc(parcel, i10, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i10);
        int size = sparseArray.size();
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            parcel.writeInt(sparseArray.keyAt(i11));
            parcel.writeString(sparseArray.valueAt(i11));
        }
        zzb(parcel, iZza);
    }

    public static <T extends Parcelable> void writeTypedArray(@o0 Parcel parcel, int i10, @o0 T[] tArr, int i11, boolean z10) {
        if (tArr == null) {
            if (z10) {
                zzc(parcel, i10, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i10);
        parcel.writeInt(tArr.length);
        for (T t10 : tArr) {
            if (t10 == null) {
                parcel.writeInt(0);
            } else {
                zzd(parcel, t10, i11);
            }
        }
        zzb(parcel, iZza);
    }

    public static <T extends Parcelable> void writeTypedList(@o0 Parcel parcel, int i10, @o0 List<T> list, boolean z10) {
        if (list == null) {
            if (z10) {
                zzc(parcel, i10, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i10);
        int size = list.size();
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            T t10 = list.get(i11);
            if (t10 == null) {
                parcel.writeInt(0);
            } else {
                zzd(parcel, t10, 0);
            }
        }
        zzb(parcel, iZza);
    }

    public static <T extends Parcelable> void writeTypedSparseArray(@o0 Parcel parcel, int i10, @o0 SparseArray<T> sparseArray, boolean z10) {
        if (sparseArray == null) {
            if (z10) {
                zzc(parcel, i10, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i10);
        int size = sparseArray.size();
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            parcel.writeInt(sparseArray.keyAt(i11));
            T tValueAt = sparseArray.valueAt(i11);
            if (tValueAt == null) {
                parcel.writeInt(0);
            } else {
                zzd(parcel, tValueAt, 0);
            }
        }
        zzb(parcel, iZza);
    }

    private static int zza(Parcel parcel, int i10) {
        parcel.writeInt(i10 | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    private static void zzb(Parcel parcel, int i10) {
        int iDataPosition = parcel.dataPosition();
        parcel.setDataPosition(i10 - 4);
        parcel.writeInt(iDataPosition - i10);
        parcel.setDataPosition(iDataPosition);
    }

    private static void zzc(Parcel parcel, int i10, int i11) {
        parcel.writeInt(i10 | (i11 << 16));
    }

    private static void zzd(Parcel parcel, Parcelable parcelable, int i10) {
        int iDataPosition = parcel.dataPosition();
        parcel.writeInt(1);
        int iDataPosition2 = parcel.dataPosition();
        parcelable.writeToParcel(parcel, i10);
        int iDataPosition3 = parcel.dataPosition();
        parcel.setDataPosition(iDataPosition);
        parcel.writeInt(iDataPosition3 - iDataPosition2);
        parcel.setDataPosition(iDataPosition3);
    }
}