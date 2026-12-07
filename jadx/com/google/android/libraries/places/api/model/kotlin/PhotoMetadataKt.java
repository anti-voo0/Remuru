package com.google.android.libraries.places.api.model.kotlin;

import androidx.annotation.RecentlyNonNull;
import com.google.android.libraries.places.api.model.PhotoMetadata;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a+\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u001b\b\u0002\u0010\u0004\u001a\u0015\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\u0002\b\b¨\u0006\t"}, d2 = {"photoMetadata", "Lcom/google/android/libraries/places/api/model/PhotoMetadata;", "photoReference", "", "actions", "Lkotlin/Function1;", "Lcom/google/android/libraries/places/api/model/PhotoMetadata$Builder;", "", "Lkotlin/ExtensionFunctionType;", "java.com.google.android.libraries.places.api.model.kotlin_kotlin_3p"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PhotoMetadataKt {
    @l
    public static final PhotoMetadata photoMetadata(@RecentlyNonNull String photoReference, @m Function1<? super PhotoMetadata.Builder, Unit> function1) {
        Intrinsics.p(photoReference, "photoReference");
        PhotoMetadata.Builder builder = PhotoMetadata.builder(photoReference);
        if (function1 != null) {
            function1.invoke(builder);
        }
        PhotoMetadata photoMetadataBuild = builder.build();
        Intrinsics.o(photoMetadataBuild, "build(...)");
        return photoMetadataBuild;
    }

    @RecentlyNonNull
    public static /* synthetic */ PhotoMetadata photoMetadata$default(@RecentlyNonNull String str, @RecentlyNonNull Function1 function1, int i10, @RecentlyNonNull Object obj) {
        if ((i10 & 2) != 0) {
            function1 = null;
        }
        return photoMetadata(str, function1);
    }
}