package com.google.android.libraries.places.widget;

import android.app.Application;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.h1;
import androidx.constraintlayout.compose.f;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.g0;
import androidx.lifecycle.k2;
import androidx.lifecycle.p0;
import androidx.lifecycle.v0;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.libraries.places.R;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.internal.zzamc;
import com.google.android.libraries.places.internal.zzamf;
import com.google.android.libraries.places.internal.zzamh;
import com.google.android.libraries.places.internal.zzol;
import com.google.android.libraries.places.internal.zzoo;
import com.google.android.libraries.places.internal.zzop;
import com.google.android.libraries.places.internal.zzoq;
import com.google.android.libraries.places.internal.zzpe;
import com.google.android.libraries.places.internal.zzpf;
import com.google.android.libraries.places.internal.zzpp;
import com.google.android.libraries.places.widget.internal.placedetails.zzbc;
import com.google.android.libraries.places.widget.internal.placedetails.zzbd;
import com.google.android.libraries.places.widget.internal.placedetails.zzbj;
import com.google.android.libraries.places.widget.internal.placedetails.zzbk;
import com.google.android.libraries.places.widget.internal.placedetails.zzbq;
import com.google.android.libraries.places.widget.model.Orientation;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.Delegates;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 f2\u00020\u0001:\u0003defB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u000105H\u0016J$\u00106\u001a\u00020\t2\u0006\u00107\u001a\u0002082\b\u00109\u001a\u0004\u0018\u00010:2\b\u00104\u001a\u0004\u0018\u000105H\u0016J\u001a\u0010;\u001a\u0002032\u0006\u0010<\u001a\u00020\t2\b\u00104\u001a\u0004\u0018\u000105H\u0016J\u0010\u0010=\u001a\u0002032\u0006\u0010>\u001a\u000205H\u0016J\u0010\u0010?\u001a\u0002032\u0006\u0010@\u001a\u00020AH\u0007J\u0010\u0010B\u001a\u0002032\u0006\u0010C\u001a\u00020AH\u0007J\u0010\u0010D\u001a\u0002032\u0006\u0010E\u001a\u00020FH\u0007J\u000e\u0010G\u001a\u0002032\u0006\u0010H\u001a\u00020IJ\u000e\u0010J\u001a\u0002032\u0006\u0010\u0006\u001a\u00020KJ\b\u0010L\u001a\u000203H\u0002J\u0010\u0010M\u001a\u0002032\u0006\u0010N\u001a\u00020)H\u0007J\b\u0010O\u001a\u00020PH\u0002J\u0010\u0010Q\u001a\u0002032\u0006\u0010H\u001a\u00020IH\u0002J\u0014\u0010R\u001a\u0002032\n\u0010S\u001a\u00060Tj\u0002`UH\u0002J\b\u0010V\u001a\u00020+H\u0002J\b\u0010W\u001a\u000203H\u0002J\u0018\u0010X\u001a\u0002032\u0006\u0010Y\u001a\u00020 2\u0006\u0010Z\u001a\u00020 H\u0002J\b\u0010[\u001a\u000203H\u0002J\u000e\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0019H\u0002J\f\u0010]\u001a\u00020^*\u00020\u0017H\u0002J\f\u0010_\u001a\u00020`*\u00020\u001aH\u0002J\u0010\u0010a\u001a\u0002032\u0006\u0010b\u001a\u00020cH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0019X\u0082.¢\u0006\u0002\n\u0000R+\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020 8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0010\u0010(\u001a\u0004\u0018\u00010)X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020+X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010-\u001a\u00020+X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101¨\u0006g"}, d2 = {"Lcom/google/android/libraries/places/widget/PlaceDetailsCompactFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "viewModel", "Lcom/google/android/libraries/places/widget/internal/placedetails/PlaceDetailsViewModel;", "image", "Landroid/widget/ImageView;", "imageContainer", "Landroid/view/View;", "displayName", "Landroid/widget/TextView;", "address", "legalDisclosuresIcon", "openInMaps", "loadingProgressBar", "Landroid/widget/ProgressBar;", "loadingFailedMessage", "metadataViewController", "Lcom/google/android/libraries/places/widget/internal/placedetails/MetadataViewController;", "compactViewController", "Lcom/google/android/libraries/places/widget/internal/placedetails/PlaceDetailsCompactViewController;", "orientation", "Lcom/google/android/libraries/places/widget/model/Orientation;", "content", "", "Lcom/google/android/libraries/places/widget/PlaceDetailsCompactFragment$Content;", "analyticsReporter", "Lcom/google/android/libraries/places/widget/internal/placedetails/AnalyticsReporter;", "fieldsToLoad", "Lcom/google/android/libraries/places/api/model/Place$Field;", "<set-?>", "", "themeResId", "getThemeResId", "()I", "setThemeResId", "(I)V", "themeResId$delegate", "Lkotlin/properties/ReadWriteProperty;", "placeLoadListener", "Lcom/google/android/libraries/places/widget/PlaceLoadListener;", "hasSpaceForImage", "", "showLegalDisclosuresDialog", "preferTruncation", "getPreferTruncation", "()Z", "setPreferTruncation", "(Z)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "onSaveInstanceState", "outState", "loadWithPlaceId", "placeId", "", "loadWithResourceName", "resourceName", "loadWithCoordinates", "coordinates", "Lcom/google/android/gms/maps/model/LatLng;", "renderPlace", "place", "Lcom/google/android/libraries/places/api/model/Place;", "renderPlaceImage", "Lcom/google/android/libraries/places/widget/internal/placedetails/PlaceImage;", "showLoadingState", "setPlaceLoadListener", "listener", "createRequestConfigs", "Lcom/google/android/libraries/places/widget/internal/placedetails/PlaceDetailsViewModel$RequestConfiguration;", "updateUi", "onPlaceLoadFailed", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "isRatingPresented", "openLegalDisclosuresDialog", "setUpLegalDisclosures", "lineHeight", "color", "hideAllContent", "contentToPlaceFields", "toAnalyticsOrientation", "Lcom/google/common/logging/location/PlacesProto$PlaceDetailsWidgetProto$PlaceDetailsWidgetOrientation;", "toAnalyticsContent", "Lcom/google/common/logging/location/PlacesProto$PlaceDetailsWidgetProto$PlaceDetailsWidgetContent;", "setTestComponent", "component", "Lcom/google/android/libraries/places/widget/internal/inject/PlacesWidgetComponent;", "Content", "ParcelableContentList", "Companion", "java.com.google.android.libraries.places.widget_place_details_3p"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlaceDetailsCompactFragment extends Fragment {
    private zzbj zzb;
    private ImageView zzc;
    private View zzd;
    private TextView zze;
    private TextView zzf;
    private ImageView zzg;
    private View zzh;
    private ProgressBar zzi;
    private TextView zzj;
    private com.google.android.libraries.places.widget.internal.placedetails.zzad zzk;
    private com.google.android.libraries.places.widget.internal.placedetails.zzas zzl;
    private Orientation zzm;
    private List zzn;
    private com.google.android.libraries.places.widget.internal.placedetails.zzo zzo;
    private List zzp;

    @l
    private final ReadWriteProperty zzq = Delegates.f108397a.a();

    @m
    private PlaceLoadListener zzr;
    private boolean zzs;
    private boolean zzt;
    private boolean zzu;
    static final /* synthetic */ KProperty[] zza = {f.a(PlaceDetailsCompactFragment.class, "themeResId", "getThemeResId()I", 0)};

    @l
    public static final Companion Companion = new Companion(null);

    @l
    @JvmField
    public static final List<Content> STANDARD_CONTENT = CollectionsKt.Q(Content.MEDIA, Content.RATING, Content.TYPE, Content.PRICE, Content.ACCESSIBLE_ENTRANCE_ICON, Content.OPEN_NOW_STATUS);

    @l
    @JvmField
    public static final List<Content> ALL_CONTENT = CollectionsKt.a6(Content.getEntries());

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0016\u001a\u00020\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0003\u0010\u001b\u001a\u00020\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\t\u0010\u0003R\u0016\u0010\n\u001a\u00020\b8\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u000b\u0010\u0003R\u0016\u0010\f\u001a\u00020\b8\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\r\u0010\u0003R\u0016\u0010\u000e\u001a\u00020\b8\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u000f\u0010\u0003R\u0016\u0010\u0010\u001a\u00020\b8\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0011\u0010\u0003R\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/google/android/libraries/places/widget/PlaceDetailsCompactFragment$Companion;", "", "<init>", "()V", "REVIEW_DISCLOSURE_MIN_TOUCH_TARGET_WIDTH_DP", "", "REVIEW_DISCLOSURE_MIN_TOUCH_TARGET_HEIGHT_DP", "RESOURCE_NAME_PREFIX", "", "getRESOURCE_NAME_PREFIX$annotations", "ARG_ORIENTATION", "getARG_ORIENTATION$annotations", "ARG_CONTENT", "getARG_CONTENT$annotations", "ARG_THEME_RES_ID", "getARG_THEME_RES_ID$annotations", "ARG_SHOW_LEGAL_DISCLOSURES", "getARG_SHOW_LEGAL_DISCLOSURES$annotations", "STANDARD_CONTENT", "", "Lcom/google/android/libraries/places/widget/PlaceDetailsCompactFragment$Content;", "ALL_CONTENT", "newInstance", "Lcom/google/android/libraries/places/widget/PlaceDetailsCompactFragment;", "content", "orientation", "Lcom/google/android/libraries/places/widget/model/Orientation;", "theme", "java.com.google.android.libraries.places.widget_place_details_3p"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
            throw null;
        }

        @RecentlyNonNull
        public static /* synthetic */ PlaceDetailsCompactFragment newInstance$default(@RecentlyNonNull Companion companion, @RecentlyNonNull List list, @RecentlyNonNull Orientation orientation, int i10, int i11, @RecentlyNonNull Object obj) {
            if ((i11 & 2) != 0) {
                orientation = Orientation.VERTICAL;
            }
            if ((i11 & 4) != 0) {
                i10 = R.style.PlacesMaterialTheme;
            }
            return companion.newInstance(list, orientation, i10);
        }

        @JvmStatic
        @JvmOverloads
        @l
        public final PlaceDetailsCompactFragment newInstance(@RecentlyNonNull List<? extends Content> content) {
            Intrinsics.p(content, "content");
            return newInstance$default(this, content, null, 0, 6, null);
        }

        public /* synthetic */ Companion(@RecentlyNonNull DefaultConstructorMarker defaultConstructorMarker) {
        }

        @JvmStatic
        @JvmOverloads
        @l
        public final PlaceDetailsCompactFragment newInstance(@RecentlyNonNull List<? extends Content> content, @RecentlyNonNull Orientation orientation) {
            Intrinsics.p(content, "content");
            Intrinsics.p(orientation, "orientation");
            return newInstance$default(this, content, orientation, 0, 4, null);
        }

        @JvmStatic
        @JvmOverloads
        @l
        public final PlaceDetailsCompactFragment newInstance(@RecentlyNonNull List<? extends Content> content, @RecentlyNonNull Orientation orientation, @h1 int i10) {
            Intrinsics.p(content, "content");
            Intrinsics.p(orientation, "orientation");
            PlaceDetailsCompactFragment placeDetailsCompactFragment = new PlaceDetailsCompactFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("arg-orientation", orientation);
            bundle.putParcelable("arg-content", new zzi(content));
            bundle.putInt("arg-theme-res-id", i10);
            placeDetailsCompactFragment.setArguments(bundle);
            return placeDetailsCompactFragment;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/google/android/libraries/places/widget/PlaceDetailsCompactFragment$Content;", "", "<init>", "(Ljava/lang/String;I)V", "MEDIA", "ADDRESS", "RATING", "PRICE", "TYPE", "ACCESSIBLE_ENTRANCE_ICON", "OPEN_NOW_STATUS", "java.com.google.android.libraries.places.widget_place_details_3p"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Content {

        @RecentlyNonNull
        public static final Content ACCESSIBLE_ENTRANCE_ICON;

        @RecentlyNonNull
        public static final Content ADDRESS;

        @RecentlyNonNull
        public static final Content MEDIA;

        @RecentlyNonNull
        public static final Content OPEN_NOW_STATUS;

        @RecentlyNonNull
        public static final Content PRICE;

        @RecentlyNonNull
        public static final Content RATING;

        @RecentlyNonNull
        public static final Content TYPE;
        private static final /* synthetic */ Content[] zza;
        private static final /* synthetic */ EnumEntries zzb;

        static {
            Content content = new Content("MEDIA", 0);
            MEDIA = content;
            Content content2 = new Content("ADDRESS", 1);
            ADDRESS = content2;
            Content content3 = new Content("RATING", 2);
            RATING = content3;
            Content content4 = new Content("PRICE", 3);
            PRICE = content4;
            Content content5 = new Content("TYPE", 4);
            TYPE = content5;
            Content content6 = new Content("ACCESSIBLE_ENTRANCE_ICON", 5);
            ACCESSIBLE_ENTRANCE_ICON = content6;
            Content content7 = new Content("OPEN_NOW_STATUS", 6);
            OPEN_NOW_STATUS = content7;
            Content[] contentArr = {content, content2, content3, content4, content5, content6, content7};
            zza = contentArr;
            zzb = EnumEntriesKt.c(contentArr);
        }

        private Content(String str, int i10) {
        }

        @l
        public static EnumEntries<Content> getEntries() {
            return zzb;
        }

        @RecentlyNonNull
        public static Content valueOf(@RecentlyNonNull String str) {
            return (Content) Enum.valueOf(Content.class, str);
        }

        @RecentlyNonNull
        public static Content[] values() {
            return (Content[]) zza.clone();
        }
    }

    @JvmStatic
    @JvmOverloads
    @l
    public static final PlaceDetailsCompactFragment newInstance(@RecentlyNonNull List<? extends Content> list) {
        return Companion.newInstance(list);
    }

    public static final /* synthetic */ void zza(@RecentlyNonNull PlaceDetailsCompactFragment placeDetailsCompactFragment, @RecentlyNonNull Place place) {
        ProgressBar progressBar = placeDetailsCompactFragment.zzi;
        if (progressBar == null) {
            Intrinsics.S("loadingProgressBar");
            throw null;
        }
        progressBar.setVisibility(8);
        com.google.android.libraries.places.widget.internal.placedetails.zzas zzasVar = placeDetailsCompactFragment.zzl;
        if (zzasVar == null) {
            Intrinsics.S("compactViewController");
            throw null;
        }
        boolean z10 = placeDetailsCompactFragment.zzu;
        List list = placeDetailsCompactFragment.zzn;
        if (list == null) {
            Intrinsics.S("content");
            throw null;
        }
        zzasVar.zzb(place, z10, list.contains(Content.ADDRESS));
        com.google.android.libraries.places.widget.internal.placedetails.zzad zzadVar = placeDetailsCompactFragment.zzk;
        if (zzadVar == null) {
            Intrinsics.S("metadataViewController");
            throw null;
        }
        List list2 = placeDetailsCompactFragment.zzn;
        if (list2 == null) {
            Intrinsics.S("content");
            throw null;
        }
        boolean zContains = list2.contains(Content.RATING);
        List list3 = placeDetailsCompactFragment.zzn;
        if (list3 == null) {
            Intrinsics.S("content");
            throw null;
        }
        boolean zContains2 = list3.contains(Content.TYPE);
        List list4 = placeDetailsCompactFragment.zzn;
        if (list4 == null) {
            Intrinsics.S("content");
            throw null;
        }
        boolean zContains3 = list4.contains(Content.PRICE);
        List list5 = placeDetailsCompactFragment.zzn;
        if (list5 == null) {
            Intrinsics.S("content");
            throw null;
        }
        boolean zContains4 = list5.contains(Content.ACCESSIBLE_ENTRANCE_ICON);
        List list6 = placeDetailsCompactFragment.zzn;
        if (list6 == null) {
            Intrinsics.S("content");
            throw null;
        }
        boolean zContains5 = list6.contains(Content.OPEN_NOW_STATUS);
        com.google.android.libraries.places.widget.internal.placedetails.zzo zzoVar = placeDetailsCompactFragment.zzo;
        if (zzoVar == null) {
            Intrinsics.S("analyticsReporter");
            throw null;
        }
        zzadVar.zza(place, zContains, zContains2, zContains3, zContains4, zContains5, zzoVar);
        com.google.android.libraries.places.widget.internal.placedetails.zzad zzadVar2 = placeDetailsCompactFragment.zzk;
        if (zzadVar2 == null) {
            Intrinsics.S("metadataViewController");
            throw null;
        }
        com.google.android.libraries.places.widget.internal.placedetails.zzo zzoVar2 = placeDetailsCompactFragment.zzo;
        if (zzoVar2 == null) {
            Intrinsics.S("analyticsReporter");
            throw null;
        }
        zzadVar2.zzb(place, zzoVar2);
        Place.Builder builder = Place.builder();
        builder.setId(place.getId());
        builder.setViewport(place.getViewport());
        builder.setLocation(place.getLocation());
        Place placeBuild = builder.build();
        PlaceLoadListener placeLoadListener = placeDetailsCompactFragment.zzr;
        if (placeLoadListener != null) {
            Intrinsics.m(placeBuild);
            placeLoadListener.onSuccess(placeBuild);
        }
        com.google.android.libraries.places.widget.internal.placedetails.zzo zzoVar3 = placeDetailsCompactFragment.zzo;
        if (zzoVar3 == null) {
            Intrinsics.S("analyticsReporter");
            throw null;
        }
        Context contextRequireContext = placeDetailsCompactFragment.requireContext();
        Intrinsics.o(contextRequireContext, "requireContext(...)");
        zzoVar3.zzc(contextRequireContext);
    }

    public static final /* synthetic */ void zzb(@RecentlyNonNull PlaceDetailsCompactFragment placeDetailsCompactFragment, @RecentlyNonNull Exception exc) {
        ProgressBar progressBar = placeDetailsCompactFragment.zzi;
        if (progressBar == null) {
            Intrinsics.S("loadingProgressBar");
            throw null;
        }
        progressBar.setVisibility(8);
        ImageView imageView = placeDetailsCompactFragment.zzc;
        if (imageView == null) {
            Intrinsics.S("image");
            throw null;
        }
        imageView.setVisibility(8);
        TextView textView = placeDetailsCompactFragment.zzj;
        if (textView == null) {
            Intrinsics.S("loadingFailedMessage");
            throw null;
        }
        textView.setVisibility(0);
        PlaceLoadListener placeLoadListener = placeDetailsCompactFragment.zzr;
        if (placeLoadListener != null) {
            placeLoadListener.onFailure(exc);
        }
        com.google.android.libraries.places.widget.internal.placedetails.zzo zzoVar = placeDetailsCompactFragment.zzo;
        if (zzoVar == null) {
            Intrinsics.S("analyticsReporter");
            throw null;
        }
        Context contextRequireContext = placeDetailsCompactFragment.requireContext();
        Intrinsics.o(contextRequireContext, "requireContext(...)");
        zzoVar.zzd(contextRequireContext);
    }

    static /* synthetic */ void zzc(final PlaceDetailsCompactFragment placeDetailsCompactFragment, View view) {
        Orientation orientation = placeDetailsCompactFragment.zzm;
        if (orientation == null) {
            Intrinsics.S("orientation");
            throw null;
        }
        if (orientation == Orientation.HORIZONTAL) {
            placeDetailsCompactFragment.zzs = ((float) view.getMeasuredWidth()) / placeDetailsCompactFragment.requireContext().getResources().getDisplayMetrics().density >= 350.0f;
        } else {
            placeDetailsCompactFragment.zzs = true;
        }
        zzbj zzbjVar = placeDetailsCompactFragment.zzb;
        if (zzbjVar == null) {
            Intrinsics.S("viewModel");
            throw null;
        }
        zzbjVar.zza().k(placeDetailsCompactFragment.getViewLifecycleOwner(), new zzp(new zzn(placeDetailsCompactFragment)));
        zzbj zzbjVar2 = placeDetailsCompactFragment.zzb;
        if (zzbjVar2 == null) {
            Intrinsics.S("viewModel");
            throw null;
        }
        zzbjVar2.zzb().k(placeDetailsCompactFragment.getViewLifecycleOwner(), new zzp(new zzo(placeDetailsCompactFragment)));
        zzbj zzbjVar3 = placeDetailsCompactFragment.zzb;
        if (zzbjVar3 != null) {
            ((v0) zzbjVar3.zzc().get(0)).k(placeDetailsCompactFragment.getViewLifecycleOwner(), new zzp(new Function1() { // from class: com.google.android.libraries.places.widget.zzl
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Object invoke(Object obj) {
                    return PlaceDetailsCompactFragment.zzf(this.zza, (zzbq) obj);
                }
            }));
        } else {
            Intrinsics.S("viewModel");
            throw null;
        }
    }

    static /* synthetic */ Unit zzf(PlaceDetailsCompactFragment placeDetailsCompactFragment, zzbq zzbqVar) {
        com.google.android.libraries.places.widget.internal.placedetails.zzas zzasVar = placeDetailsCompactFragment.zzl;
        if (zzasVar == null) {
            Intrinsics.S("compactViewController");
            throw null;
        }
        Intrinsics.m(zzbqVar);
        boolean z10 = placeDetailsCompactFragment.zzs;
        List list = placeDetailsCompactFragment.zzn;
        if (list != null) {
            zzasVar.zzc(zzbqVar, z10, list.contains(Content.MEDIA));
            return Unit.f107790a;
        }
        Intrinsics.S("content");
        throw null;
    }

    private final int zzg() {
        return ((Number) this.zzq.a(this, zza[0])).intValue();
    }

    private final zzbd zzh() {
        List list = this.zzn;
        if (list == null) {
            Intrinsics.S("content");
            throw null;
        }
        boolean zContains = list.contains(Content.MEDIA);
        List list2 = this.zzp;
        if (list2 == null) {
            Intrinsics.S("fieldsToLoad");
            throw null;
        }
        Context contextRequireContext = requireContext();
        Intrinsics.o(contextRequireContext, "requireContext(...)");
        return zzbc.zza(zContains, list2, contextRequireContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzi() {
        Integer userRatingCount;
        this.zzt = true;
        List listU = CollectionsKt.U(zzpe.zzd);
        List list = this.zzn;
        if (list == null) {
            Intrinsics.S("content");
            throw null;
        }
        if (list.contains(Content.RATING)) {
            zzbj zzbjVar = this.zzb;
            if (zzbjVar == null) {
                Intrinsics.S("viewModel");
                throw null;
            }
            Place place = (Place) zzbjVar.zza().f();
            if ((place != null ? place.getRating() : null) != null) {
                zzbj zzbjVar2 = this.zzb;
                if (zzbjVar2 == null) {
                    Intrinsics.S("viewModel");
                    throw null;
                }
                Place place2 = (Place) zzbjVar2.zza().f();
                if ((place2 != null ? place2.getUserRatingCount() : null) != null) {
                    zzbj zzbjVar3 = this.zzb;
                    if (zzbjVar3 == null) {
                        Intrinsics.S("viewModel");
                        throw null;
                    }
                    Place place3 = (Place) zzbjVar3.zza().f();
                    if (place3 == null || (userRatingCount = place3.getUserRatingCount()) == null || userRatingCount.intValue() != 0) {
                        ((ArrayList) listU).add(zzpe.zza);
                    }
                }
            }
        }
        Context contextRequireContext = requireContext();
        Intrinsics.o(contextRequireContext, "requireContext(...)");
        zzpf zzpfVar = new zzpf(contextRequireContext, zzg(), listU);
        zzpfVar.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.google.android.libraries.places.widget.zzj
            @Override // android.content.DialogInterface.OnDismissListener
            public final /* synthetic */ void onDismiss(DialogInterface dialogInterface) {
                this.zza.zzt = false;
            }
        });
        zzpfVar.show();
    }

    private final void zzj() {
        ImageView imageView = this.zzc;
        if (imageView == null) {
            Intrinsics.S("image");
            throw null;
        }
        imageView.setVisibility(8);
        View view = this.zzd;
        if (view == null) {
            Intrinsics.S("imageContainer");
            throw null;
        }
        view.setVisibility(8);
        TextView textView = this.zze;
        if (textView == null) {
            Intrinsics.S("displayName");
            throw null;
        }
        textView.setVisibility(8);
        TextView textView2 = this.zzf;
        if (textView2 == null) {
            Intrinsics.S("address");
            throw null;
        }
        textView2.setVisibility(8);
        View view2 = this.zzh;
        if (view2 == null) {
            Intrinsics.S("openInMaps");
            throw null;
        }
        view2.setVisibility(8);
        ProgressBar progressBar = this.zzi;
        if (progressBar == null) {
            Intrinsics.S("loadingProgressBar");
            throw null;
        }
        progressBar.setVisibility(8);
        TextView textView3 = this.zzj;
        if (textView3 == null) {
            Intrinsics.S("loadingFailedMessage");
            throw null;
        }
        textView3.setVisibility(8);
        com.google.android.libraries.places.widget.internal.placedetails.zzad zzadVar = this.zzk;
        if (zzadVar != null) {
            zzadVar.zzc();
        } else {
            Intrinsics.S("metadataViewController");
            throw null;
        }
    }

    public final boolean getPreferTruncation() {
        return this.zzu;
    }

    public final void loadWithCoordinates(@RecentlyNonNull LatLng coordinates) {
        Intrinsics.p(coordinates, "coordinates");
        zzbj zzbjVar = this.zzb;
        if (zzbjVar != null) {
            zzbjVar.zzg(coordinates, zzh());
        } else {
            Intrinsics.S("viewModel");
            throw null;
        }
    }

    public final void loadWithPlaceId(@RecentlyNonNull String placeId) {
        Intrinsics.p(placeId, "placeId");
        zzj();
        ProgressBar progressBar = this.zzi;
        if (progressBar == null) {
            Intrinsics.S("loadingProgressBar");
            throw null;
        }
        progressBar.setVisibility(0);
        zzbj zzbjVar = this.zzb;
        if (zzbjVar != null) {
            zzbjVar.zzf(placeId, zzh());
        } else {
            Intrinsics.S("viewModel");
            throw null;
        }
    }

    public final void loadWithResourceName(@RecentlyNonNull String resourceName) {
        Intrinsics.p(resourceName, "resourceName");
        loadWithPlaceId(StringsKt.x4(resourceName, "place/"));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(@m Bundle bundle) {
        super.onCreate(bundle);
        Application application = requireActivity().getApplication();
        Intrinsics.o(application, "getApplication(...)");
        this.zzb = (zzbj) new k2(this, com.google.android.libraries.places.widget.internal.placedetails.zzau.zza(application)).c(zzbj.class);
    }

    @Override // androidx.fragment.app.Fragment
    @l
    public final View onCreateView(@RecentlyNonNull LayoutInflater inflater, @m ViewGroup viewGroup, @m Bundle bundle) {
        Intrinsics.p(inflater, "inflater");
        Bundle bundleRequireArguments = requireArguments();
        Intrinsics.o(bundleRequireArguments, "requireArguments(...)");
        Orientation orientation = (Orientation) zzoq.zza(bundleRequireArguments, "arg-orientation", Orientation.class);
        this.zzm = orientation;
        if (orientation == null) {
            Intrinsics.S("orientation");
            throw null;
        }
        int i10 = orientation == Orientation.VERTICAL ? R.layout.place_details_compact_vertical_fragment : R.layout.place_details_compact_horizontal_fragment;
        Bundle bundleRequireArguments2 = requireArguments();
        Intrinsics.o(bundleRequireArguments2, "requireArguments(...)");
        this.zzn = ((zzi) zzoq.zza(bundleRequireArguments2, "arg-content", zzi.class)).zza();
        zzbk zzbkVar = new zzbk();
        List list = this.zzn;
        if (list == null) {
            Intrinsics.S("content");
            throw null;
        }
        if (list.contains(Content.MEDIA)) {
            zzbkVar.zza();
        }
        List list2 = this.zzn;
        if (list2 == null) {
            Intrinsics.S("content");
            throw null;
        }
        if (list2.contains(Content.ADDRESS)) {
            zzbkVar.zzb();
        }
        List list3 = this.zzn;
        if (list3 == null) {
            Intrinsics.S("content");
            throw null;
        }
        if (list3.contains(Content.RATING)) {
            zzbkVar.zzc();
        }
        List list4 = this.zzn;
        if (list4 == null) {
            Intrinsics.S("content");
            throw null;
        }
        if (list4.contains(Content.PRICE)) {
            zzbkVar.zzd();
        }
        List list5 = this.zzn;
        if (list5 == null) {
            Intrinsics.S("content");
            throw null;
        }
        if (list5.contains(Content.TYPE)) {
            zzbkVar.zze();
        }
        List list6 = this.zzn;
        if (list6 == null) {
            Intrinsics.S("content");
            throw null;
        }
        if (list6.contains(Content.ACCESSIBLE_ENTRANCE_ICON)) {
            zzbkVar.zzf();
        }
        List list7 = this.zzn;
        if (list7 == null) {
            Intrinsics.S("content");
            throw null;
        }
        if (list7.contains(Content.OPEN_NOW_STATUS)) {
            zzbkVar.zzg();
        }
        this.zzp = zzbkVar.zzq();
        this.zzq.b(this, zza[0], Integer.valueOf(requireArguments().getInt("arg-theme-res-id")));
        View viewInflate = inflater.cloneInContext(new ContextThemeWrapper(getContext(), zzg())).inflate(i10, viewGroup, false);
        Intrinsics.m(viewInflate);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(@RecentlyNonNull Bundle outState) {
        Intrinsics.p(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putBoolean("arg-show-legal-disclosures", this.zzt);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(@RecentlyNonNull final View view, @m Bundle bundle) {
        zzamc zzamcVar;
        Intrinsics.p(view, "view");
        super.onViewCreated(view, bundle);
        if (bundle != null) {
            boolean z10 = bundle.getBoolean("arg-show-legal-disclosures");
            this.zzt = z10;
            if (z10) {
                zzi();
            }
        }
        this.zzc = (ImageView) view.findViewById(R.id.place_image);
        this.zzd = view.findViewById(R.id.place_image_container);
        this.zze = (TextView) view.findViewById(R.id.place_name);
        this.zzf = (TextView) view.findViewById(R.id.place_address);
        this.zzg = (ImageView) view.findViewById(R.id.legal_disclosures_icon);
        this.zzh = view.findViewById(R.id.open_in_maps);
        this.zzi = (ProgressBar) view.findViewById(R.id.loading_indicator);
        this.zzj = (TextView) view.findViewById(R.id.loading_failed_message);
        zzop zzopVar = zzop.zza;
        Context contextRequireContext = requireContext();
        Intrinsics.o(contextRequireContext, "requireContext(...)");
        int iZza = zzoo.zza(contextRequireContext, zzg());
        TextView textView = (TextView) view.findViewById(R.id.place_details_attribution);
        textView.setTextColor(iZza);
        int lineHeight = textView.getLineHeight();
        ImageView imageView = this.zzg;
        if (imageView == null) {
            Intrinsics.S("legalDisclosuresIcon");
            throw null;
        }
        imageView.getLayoutParams().height = lineHeight;
        ImageView imageView2 = this.zzg;
        if (imageView2 == null) {
            Intrinsics.S("legalDisclosuresIcon");
            throw null;
        }
        imageView2.getLayoutParams().width = lineHeight;
        ImageView imageView3 = this.zzg;
        if (imageView3 == null) {
            Intrinsics.S("legalDisclosuresIcon");
            throw null;
        }
        imageView3.setColorFilter(iZza);
        ImageView imageView4 = this.zzg;
        if (imageView4 == null) {
            Intrinsics.S("legalDisclosuresIcon");
            throw null;
        }
        imageView4.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.libraries.places.widget.zzk
            @Override // android.view.View.OnClickListener
            public final /* synthetic */ void onClick(View view2) {
                this.zza.zzi();
            }
        });
        ImageView imageView5 = this.zzg;
        if (imageView5 == null) {
            Intrinsics.S("legalDisclosuresIcon");
            throw null;
        }
        View viewRequireView = requireView();
        Intrinsics.o(viewRequireView, "requireView(...)");
        Context contextRequireContext2 = requireContext();
        Intrinsics.o(contextRequireContext2, "requireContext(...)");
        zzol.zza(imageView5, viewRequireView, contextRequireContext2, 48, 24);
        Context contextRequireContext3 = requireContext();
        Intrinsics.o(contextRequireContext3, "requireContext(...)");
        int iZzg = zzg();
        zzbj zzbjVar = this.zzb;
        if (zzbjVar == null) {
            Intrinsics.S("viewModel");
            throw null;
        }
        zzpp zzppVarZze = zzbjVar.zze();
        this.zzk = new com.google.android.libraries.places.widget.internal.placedetails.zzad(view, contextRequireContext3, iZzg, zzppVarZze != null ? zzppVarZze.zzb() : null, com.google.android.libraries.places.widget.internal.placedetails.zzab.zza);
        zzbj zzbjVar2 = this.zzb;
        if (zzbjVar2 == null) {
            Intrinsics.S("viewModel");
            throw null;
        }
        zzpp zzppVarZze2 = zzbjVar2.zze();
        g0 g0VarA = p0.a(this);
        int iZzg2 = zzg();
        Orientation orientation = this.zzm;
        if (orientation == null) {
            Intrinsics.S("orientation");
            throw null;
        }
        com.google.android.libraries.places.widget.internal.placedetails.zzas zzasVar = new com.google.android.libraries.places.widget.internal.placedetails.zzas(view, zzppVarZze2, g0VarA, iZzg2, orientation);
        this.zzl = zzasVar;
        zzasVar.zza();
        zzj();
        zzamh zzamhVar = zzamh.VARIANT_COMPACT;
        Orientation orientation2 = this.zzm;
        if (orientation2 == null) {
            Intrinsics.S("orientation");
            throw null;
        }
        zzamf zzamfVar = orientation2 == Orientation.VERTICAL ? zzamf.ORIENTATION_VERTICAL : zzamf.ORIENTATION_HORIZONTAL;
        List list = this.zzn;
        if (list == null) {
            Intrinsics.S("content");
            throw null;
        }
        List<Content> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.d0(list2, 10));
        for (Content content : list2) {
            Content content2 = Content.MEDIA;
            switch (content.ordinal()) {
                case 0:
                    zzamcVar = zzamc.PHOTO;
                    break;
                case 1:
                    zzamcVar = zzamc.ADDRESS;
                    break;
                case 2:
                    zzamcVar = zzamc.RATING;
                    break;
                case 3:
                    zzamcVar = zzamc.PRICE;
                    break;
                case 4:
                    zzamcVar = zzamc.TYPE;
                    break;
                case 5:
                    zzamcVar = zzamc.ACCESSIBILITY;
                    break;
                case 6:
                    zzamcVar = zzamc.OPEN_NOW_STATUS;
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            arrayList.add(zzamcVar);
        }
        com.google.android.libraries.places.widget.internal.placedetails.zzo zzoVar = new com.google.android.libraries.places.widget.internal.placedetails.zzo(zzamhVar, zzamfVar, arrayList, zzg());
        this.zzo = zzoVar;
        zzbj zzbjVar3 = this.zzb;
        if (zzbjVar3 == null) {
            Intrinsics.S("viewModel");
            throw null;
        }
        zzoVar.zza(zzbjVar3.zzi());
        view.post(new Runnable() { // from class: com.google.android.libraries.places.widget.zzm
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                PlaceDetailsCompactFragment.zzc(this.zza, view);
            }
        });
        com.google.android.libraries.places.widget.internal.placedetails.zzo zzoVar2 = this.zzo;
        if (zzoVar2 == null) {
            Intrinsics.S("analyticsReporter");
            throw null;
        }
        Context contextRequireContext4 = requireContext();
        Intrinsics.o(contextRequireContext4, "requireContext(...)");
        zzoVar2.zzb(contextRequireContext4);
    }

    public final void setPlaceLoadListener(@RecentlyNonNull PlaceLoadListener listener) {
        Intrinsics.p(listener, "listener");
        this.zzr = listener;
    }

    public final void setPreferTruncation(boolean z10) {
        this.zzu = z10;
    }

    @JvmStatic
    @JvmOverloads
    @l
    public static final PlaceDetailsCompactFragment newInstance(@RecentlyNonNull List<? extends Content> list, @RecentlyNonNull Orientation orientation) {
        return Companion.newInstance(list, orientation);
    }

    @JvmStatic
    @JvmOverloads
    @l
    public static final PlaceDetailsCompactFragment newInstance(@RecentlyNonNull List<? extends Content> list, @RecentlyNonNull Orientation orientation, @h1 int i10) {
        return Companion.newInstance(list, orientation, i10);
    }
}