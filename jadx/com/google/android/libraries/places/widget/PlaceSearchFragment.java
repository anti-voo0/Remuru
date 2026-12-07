package com.google.android.libraries.places.widget;

import android.app.Application;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.h1;
import androidx.constraintlayout.compose.f;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.g0;
import androidx.lifecycle.k2;
import androidx.lifecycle.p0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.libraries.places.R;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.api.net.SearchByTextRequest;
import com.google.android.libraries.places.api.net.SearchNearbyRequest;
import com.google.android.libraries.places.internal.zzamv;
import com.google.android.libraries.places.internal.zzamx;
import com.google.android.libraries.places.internal.zzana;
import com.google.android.libraries.places.internal.zzanc;
import com.google.android.libraries.places.internal.zzanf;
import com.google.android.libraries.places.internal.zzol;
import com.google.android.libraries.places.internal.zzoo;
import com.google.android.libraries.places.internal.zzop;
import com.google.android.libraries.places.internal.zzoq;
import com.google.android.libraries.places.internal.zzpe;
import com.google.android.libraries.places.internal.zzpf;
import com.google.android.libraries.places.internal.zzpp;
import com.google.android.libraries.places.internal.zzps;
import com.google.android.libraries.places.internal.zzpt;
import com.google.android.libraries.places.internal.zzpz;
import com.google.android.libraries.places.internal.zzqb;
import com.google.android.libraries.places.internal.zzqn;
import com.google.android.libraries.places.widget.internal.placedetails.zzbk;
import com.google.android.libraries.places.widget.model.AttributionPosition;
import com.google.android.libraries.places.widget.model.MediaSize;
import com.google.android.libraries.places.widget.model.Orientation;
import com.google.android.material.color.u;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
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
import qd.l;
import qd.m;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Ô\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 o2\u00020\u0001:\u0003mnoB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u00108\u001a\u0002092\b\u0010:\u001a\u0004\u0018\u00010;H\u0016J$\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020?2\b\u0010@\u001a\u0004\u0018\u00010A2\b\u0010:\u001a\u0004\u0018\u00010;H\u0016J\u001a\u0010B\u001a\u0002092\u0006\u0010C\u001a\u00020=2\b\u0010:\u001a\u0004\u0018\u00010;H\u0016J\u0010\u0010D\u001a\u0002092\u0006\u0010E\u001a\u00020;H\u0016J\u0010\u0010F\u001a\u0002092\u0006\u0010G\u001a\u00020HH\u0007J\u0010\u0010I\u001a\u0002092\u0006\u0010G\u001a\u00020JH\u0007J\b\u0010K\u001a\u000209H\u0007J\u0010\u0010L\u001a\u0002092\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J\b\u0010M\u001a\u000209H\u0002J\b\u0010N\u001a\u00020\u0015H\u0002J\b\u0010O\u001a\u000209H\u0002J\b\u0010P\u001a\u000209H\u0002J\u0016\u0010Q\u001a\u0002092\f\u0010R\u001a\b\u0012\u0004\u0012\u00020S0\u0019H\u0002J\"\u0010T\u001a\u0002092\u000e\u0010R\u001a\n\u0012\u0004\u0012\u00020S\u0018\u00010\u00192\b\u0010U\u001a\u0004\u0018\u00010VH\u0002J\b\u0010W\u001a\u000209H\u0002J\u0018\u0010X\u001a\u0002092\u000e\u0010R\u001a\n\u0012\u0004\u0012\u00020S\u0018\u00010\u0019H\u0002J\u0016\u0010Y\u001a\u0002092\f\u0010R\u001a\b\u0012\u0004\u0012\u00020S0\u0019H\u0002J\b\u0010Z\u001a\u00020\u0017H\u0002J\b\u00104\u001a\u00020\u001cH\u0002J\u0012\u0010[\u001a\u0002092\b\u0010U\u001a\u0004\u0018\u00010VH\u0002J\u0010\u0010\\\u001a\u00020S2\u0006\u0010]\u001a\u00020SH\u0002J\u0010\u0010^\u001a\u0002092\u0006\u0010_\u001a\u00020`H\u0007J\u000e\u0010a\u001a\b\u0012\u0004\u0012\u00020b0\u0019H\u0002J\u000e\u0010c\u001a\b\u0012\u0004\u0012\u00020d0\u0019H\u0002J\f\u0010e\u001a\u00020f*\u00020\u0017H\u0002J\f\u0010g\u001a\u00020h*\u00020\u001aH\u0002J\f\u0010i\u001a\u00020j*\u000203H\u0002J\f\u0010k\u001a\u00020l*\u00020-H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019X\u0082.¢\u0006\u0002\n\u0000R+\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001c8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010$\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001a\u0010)\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010&\"\u0004\b+\u0010(R\u001a\u0010,\u001a\u00020-X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001a\u00102\u001a\u000203X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107¨\u0006p"}, d2 = {"Lcom/google/android/libraries/places/widget/PlaceSearchFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "viewModel", "Lcom/google/android/libraries/places/widget/internal/placesearch/PlaceSearchViewModel;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "layoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "fragmentAdapter", "Lcom/google/android/libraries/places/widget/internal/placesearch/PlaceListAdapter;", "loadingProgressBar", "Landroid/widget/ProgressBar;", "analyticsReporter", "Lcom/google/android/libraries/places/widget/internal/placesearch/AnalyticsReporter;", "listener", "Lcom/google/android/libraries/places/widget/PlaceSearchFragmentListener;", "scrollState", "Landroid/os/Parcelable;", "showLegalDisclosuresDialog", "", "orientation", "Lcom/google/android/libraries/places/widget/model/Orientation;", "content", "", "Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Content;", "<set-?>", "", "themeResId", "getThemeResId", "()I", "setThemeResId", "(I)V", "themeResId$delegate", "Lkotlin/properties/ReadWriteProperty;", "selectable", "getSelectable", "()Z", "setSelectable", "(Z)V", "preferTruncation", "getPreferTruncation", "setPreferTruncation", "attributionPosition", "Lcom/google/android/libraries/places/widget/model/AttributionPosition;", "getAttributionPosition", "()Lcom/google/android/libraries/places/widget/model/AttributionPosition;", "setAttributionPosition", "(Lcom/google/android/libraries/places/widget/model/AttributionPosition;)V", "mediaSize", "Lcom/google/android/libraries/places/widget/model/MediaSize;", "getMediaSize", "()Lcom/google/android/libraries/places/widget/model/MediaSize;", "setMediaSize", "(Lcom/google/android/libraries/places/widget/model/MediaSize;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "onSaveInstanceState", "outState", "configureFromSearchByTextRequest", "request", "Lcom/google/android/libraries/places/api/net/SearchByTextRequest;", "configureFromSearchNearbyRequest", "Lcom/google/android/libraries/places/api/net/SearchNearbyRequest;", "unregisterListener", "registerListener", "openLegalDisclosuresDialog", "isRatingPresented", "updateAttributionAndDisclosureIcon", "showLoadingProgressBar", "onLoadPlaces", "places", "Lcom/google/android/libraries/places/api/model/Place;", "updateUi", "message", "", "updateAttributionPosition", "updateHorizontalGap", "updateRecyclerView", "getPlaceDetailsFragmentOrientation", "showText", "getReturnedPlace", "place", "setTestComponent", "component", "Lcom/google/android/libraries/places/widget/internal/inject/PlacesWidgetComponent;", "contentToPlaceFields", "Lcom/google/android/libraries/places/api/model/Place$Field;", "getPlaceListAdapterContent", "Lcom/google/android/libraries/places/widget/internal/placesearch/PlaceListAdapter$Content;", "toAnalyticsOrientation", "Lcom/google/common/logging/location/PlacesProto$PlaceSearchWidgetProto$PlaceSearchWidgetOrientation;", "toAnalyticsContent", "Lcom/google/common/logging/location/PlacesProto$PlaceSearchWidgetProto$PlaceSearchWidgetContent;", "toAnalyticsMediaSize", "Lcom/google/common/logging/location/PlacesProto$PlaceSearchWidgetProto$MediaSize;", "toAnalyticsAttributionPosition", "Lcom/google/common/logging/location/PlacesProto$PlaceWidgetAttributionPosition;", "ParcelableContentList", "Content", "Companion", "java.com.google.android.libraries.places.widget_place_search_3p"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlaceSearchFragment extends Fragment {
    private zzqn zzb;
    private RecyclerView zzc;
    private LinearLayoutManager zzd;
    private zzpz zze;
    private ProgressBar zzf;
    private zzps zzg;

    @m
    private PlaceSearchFragmentListener zzh;

    @m
    private Parcelable zzi;
    private boolean zzj;
    private Orientation zzk;
    private List zzl;
    private boolean zzn;
    private boolean zzo;
    static final /* synthetic */ KProperty[] zza = {f.a(PlaceSearchFragment.class, "themeResId", "getThemeResId()I", 0)};

    @l
    public static final Companion Companion = new Companion(null);

    @l
    @JvmField
    public static final List<Content> STANDARD_CONTENT = CollectionsKt.Q(Content.MEDIA, Content.RATING, Content.TYPE, Content.PRICE, Content.ACCESSIBLE_ENTRANCE_ICON);

    @l
    @JvmField
    public static final List<Content> ALL_CONTENT = CollectionsKt.a6(Content.getEntries());

    @l
    private final ReadWriteProperty zzm = Delegates.f108397a.a();

    @l
    private AttributionPosition zzp = AttributionPosition.TOP;

    @l
    private MediaSize zzq = MediaSize.SMALL;

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u001b\u001a\u00020\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\b\b\u0003\u0010 \u001a\u00020!H\u0007R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0006\u0010\u0003R\u0016\u0010\u0007\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\b\u0010\u0003R\u0016\u0010\t\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\n\u0010\u0003R\u0016\u0010\u000b\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\f\u0010\u0003R\u0016\u0010\r\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u000e\u0010\u0003R\u0016\u0010\u000f\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0010\u0010\u0003R\u0016\u0010\u0011\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0012\u0010\u0003R\u0016\u0010\u0013\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0014\u0010\u0003R\u0016\u0010\u0015\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0016\u0010\u0003R\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Companion;", "", "<init>", "()V", "ARG_ORIENTATION", "", "getARG_ORIENTATION$annotations", "ARG_CONTENT", "getARG_CONTENT$annotations", "ARG_THEME_RES_ID", "getARG_THEME_RES_ID$annotations", "ARG_PREFER_TRUNCATION", "getARG_PREFER_TRUNCATION$annotations", "ARG_SELECTABLE", "getARG_SELECTABLE$annotations", "ARG_ATTRIBUTION_POSITION", "getARG_ATTRIBUTION_POSITION$annotations", "ARG_MEDIA_SIZE", "getARG_MEDIA_SIZE$annotations", "ARG_SCROLL_STATE", "getARG_SCROLL_STATE$annotations", "ARG_SHOW_LEGAL_DISCLOSURES", "getARG_SHOW_LEGAL_DISCLOSURES$annotations", "STANDARD_CONTENT", "", "Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Content;", "ALL_CONTENT", "newInstance", "Lcom/google/android/libraries/places/widget/PlaceSearchFragment;", "content", "orientation", "Lcom/google/android/libraries/places/widget/model/Orientation;", "theme", "", "java.com.google.android.libraries.places.widget_place_search_3p"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
            throw null;
        }

        @RecentlyNonNull
        public static /* synthetic */ PlaceSearchFragment newInstance$default(@RecentlyNonNull Companion companion, @RecentlyNonNull List list, @RecentlyNonNull Orientation orientation, int i10, int i11, @RecentlyNonNull Object obj) {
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
        public final PlaceSearchFragment newInstance(@RecentlyNonNull List<? extends Content> content) {
            Intrinsics.p(content, "content");
            return newInstance$default(this, content, null, 0, 6, null);
        }

        public /* synthetic */ Companion(@RecentlyNonNull DefaultConstructorMarker defaultConstructorMarker) {
        }

        @JvmStatic
        @JvmOverloads
        @l
        public final PlaceSearchFragment newInstance(@RecentlyNonNull List<? extends Content> content, @RecentlyNonNull Orientation orientation) {
            Intrinsics.p(content, "content");
            Intrinsics.p(orientation, "orientation");
            return newInstance$default(this, content, orientation, 0, 4, null);
        }

        @JvmStatic
        @JvmOverloads
        @l
        public final PlaceSearchFragment newInstance(@RecentlyNonNull List<? extends Content> content, @RecentlyNonNull Orientation orientation, @h1 int i10) {
            Intrinsics.p(content, "content");
            Intrinsics.p(orientation, "orientation");
            PlaceSearchFragment placeSearchFragment = new PlaceSearchFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("arg-orientation", orientation);
            bundle.putParcelable("arg-content", new zzal(content));
            bundle.putInt("arg-theme-res-id", i10);
            placeSearchFragment.setArguments(bundle);
            return placeSearchFragment;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/google/android/libraries/places/widget/PlaceSearchFragment$Content;", "", "<init>", "(Ljava/lang/String;I)V", "MEDIA", "ADDRESS", "RATING", "PRICE", "TYPE", "ACCESSIBLE_ENTRANCE_ICON", "OPEN_NOW_STATUS", "java.com.google.android.libraries.places.widget_place_search_3p"}, k = 1, mv = {2, 1, 0}, xi = 48)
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
    public static final PlaceSearchFragment newInstance(@RecentlyNonNull List<? extends Content> list) {
        return Companion.newInstance(list);
    }

    static /* synthetic */ Unit zzd(final PlaceSearchFragment placeSearchFragment, final List list) {
        if (list.isEmpty()) {
            placeSearchFragment.zzp(null, placeSearchFragment.requireContext().getString(R.string.place_search_no_places_to_display));
        } else {
            placeSearchFragment.zzp(list, null);
        }
        Orientation orientation = placeSearchFragment.zzk;
        if (orientation == null) {
            Intrinsics.S("orientation");
            throw null;
        }
        Orientation orientation2 = Orientation.VERTICAL;
        if (orientation == orientation2) {
            placeSearchFragment.zzd = new LinearLayoutManager(placeSearchFragment.getContext(), 1, false);
        } else {
            placeSearchFragment.zzd = new LinearLayoutManager(placeSearchFragment.getContext(), 0, false);
        }
        RecyclerView recyclerView = placeSearchFragment.zzc;
        if (recyclerView == null) {
            Intrinsics.S("recyclerView");
            throw null;
        }
        LinearLayoutManager linearLayoutManager = placeSearchFragment.zzd;
        if (linearLayoutManager == null) {
            Intrinsics.S("layoutManager");
            throw null;
        }
        recyclerView.p2(linearLayoutManager);
        Orientation orientation3 = orientation2;
        g0 g0VarA = p0.a(placeSearchFragment);
        Orientation orientation4 = placeSearchFragment.zzk;
        if (orientation4 == null) {
            Intrinsics.S("orientation");
            throw null;
        }
        Orientation orientation5 = Orientation.HORIZONTAL;
        if (orientation4 != orientation5) {
            orientation3 = orientation5;
        }
        int iZzl = placeSearchFragment.zzl();
        MediaSize mediaSize = placeSearchFragment.zzq;
        Parcelable.Creator<MediaSize> creator = MediaSize.CREATOR;
        Content content = Content.MEDIA;
        Parcelable.Creator<AttributionPosition> creator2 = AttributionPosition.CREATOR;
        int iOrdinal = mediaSize.ordinal();
        int dimensionPixelSize = iOrdinal != 1 ? iOrdinal != 2 ? placeSearchFragment.requireContext().getResources().getDimensionPixelSize(R.dimen.place_search_image_size_small) : placeSearchFragment.requireContext().getResources().getDimensionPixelSize(R.dimen.place_search_image_size_large) : placeSearchFragment.requireContext().getResources().getDimensionPixelSize(R.dimen.place_search_image_size_medium);
        boolean z10 = placeSearchFragment.zzn;
        boolean z11 = placeSearchFragment.zzo;
        zzqn zzqnVar = placeSearchFragment.zzb;
        if (zzqnVar == null) {
            Intrinsics.S("viewModel");
            throw null;
        }
        zzpp zzppVarZze = zzqnVar.zze();
        ArrayList arrayList = new ArrayList();
        List list2 = placeSearchFragment.zzl;
        if (list2 == null) {
            Intrinsics.S("content");
            throw null;
        }
        if (list2.contains(content)) {
            arrayList.add(zzpt.zza);
        }
        List list3 = placeSearchFragment.zzl;
        if (list3 == null) {
            Intrinsics.S("content");
            throw null;
        }
        if (list3.contains(Content.ADDRESS)) {
            arrayList.add(zzpt.zzb);
        }
        List list4 = placeSearchFragment.zzl;
        if (list4 == null) {
            Intrinsics.S("content");
            throw null;
        }
        if (list4.contains(Content.RATING)) {
            arrayList.add(zzpt.zzc);
        }
        List list5 = placeSearchFragment.zzl;
        if (list5 == null) {
            Intrinsics.S("content");
            throw null;
        }
        if (list5.contains(Content.PRICE)) {
            arrayList.add(zzpt.zzd);
        }
        List list6 = placeSearchFragment.zzl;
        if (list6 == null) {
            Intrinsics.S("content");
            throw null;
        }
        if (list6.contains(Content.TYPE)) {
            arrayList.add(zzpt.zze);
        }
        List list7 = placeSearchFragment.zzl;
        if (list7 == null) {
            Intrinsics.S("content");
            throw null;
        }
        if (list7.contains(Content.ACCESSIBLE_ENTRANCE_ICON)) {
            arrayList.add(zzpt.zzf);
        }
        List list8 = placeSearchFragment.zzl;
        if (list8 == null) {
            Intrinsics.S("content");
            throw null;
        }
        if (list8.contains(Content.OPEN_NOW_STATUS)) {
            arrayList.add(zzpt.zzg);
        }
        zzpz zzpzVar = new zzpz(g0VarA, orientation3, iZzl, dimensionPixelSize, z10, z11, list, zzppVarZze, arrayList, new Function1() { // from class: com.google.android.libraries.places.widget.zzar
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return PlaceSearchFragment.zzj(this.zza, list, ((Integer) obj).intValue());
            }
        });
        placeSearchFragment.zze = zzpzVar;
        RecyclerView recyclerView2 = placeSearchFragment.zzc;
        if (recyclerView2 == null) {
            Intrinsics.S("recyclerView");
            throw null;
        }
        recyclerView2.f2(zzpzVar);
        RecyclerView recyclerView3 = placeSearchFragment.zzc;
        if (recyclerView3 == null) {
            Intrinsics.S("recyclerView");
            throw null;
        }
        recyclerView3.n2(10);
        Orientation orientation6 = placeSearchFragment.zzk;
        if (orientation6 == null) {
            Intrinsics.S("orientation");
            throw null;
        }
        if (orientation6 == orientation5) {
            RecyclerView recyclerView4 = placeSearchFragment.zzc;
            if (recyclerView4 == null) {
                Intrinsics.S("recyclerView");
                throw null;
            }
            recyclerView4.q(new zzav(placeSearchFragment));
        } else {
            int iD = u.d(placeSearchFragment.requireView(), R.attr.placesColorOutlineDecorative);
            int dimensionPixelSize2 = placeSearchFragment.requireContext().getResources().getDimensionPixelSize(R.dimen.place_widget_border_width);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColors(new int[]{iD, iD});
            gradientDrawable.setSize(dimensionPixelSize2, dimensionPixelSize2);
            RecyclerView recyclerView5 = placeSearchFragment.zzc;
            if (recyclerView5 == null) {
                Intrinsics.S("recyclerView");
                throw null;
            }
            Context context = recyclerView5.getContext();
            LinearLayoutManager linearLayoutManager2 = placeSearchFragment.zzd;
            if (linearLayoutManager2 == null) {
                Intrinsics.S("layoutManager");
                throw null;
            }
            androidx.recyclerview.widget.l lVar = new androidx.recyclerview.widget.l(context, linearLayoutManager2.Q2());
            lVar.i(gradientDrawable);
            RecyclerView recyclerView6 = placeSearchFragment.zzc;
            if (recyclerView6 == null) {
                Intrinsics.S("recyclerView");
                throw null;
            }
            recyclerView6.q(lVar);
        }
        RecyclerView recyclerView7 = placeSearchFragment.zzc;
        if (recyclerView7 == null) {
            Intrinsics.S("recyclerView");
            throw null;
        }
        recyclerView7.post(new Runnable() { // from class: com.google.android.libraries.places.widget.zzas
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                PlaceSearchFragment.zzk(this.zza);
            }
        });
        RecyclerView recyclerView8 = placeSearchFragment.zzc;
        if (recyclerView8 == null) {
            Intrinsics.S("recyclerView");
            throw null;
        }
        recyclerView8.u(new zzaw(placeSearchFragment));
        ProgressBar progressBar = placeSearchFragment.zzf;
        if (progressBar == null) {
            Intrinsics.S("loadingProgressBar");
            throw null;
        }
        progressBar.setVisibility(8);
        placeSearchFragment.zzo(list);
        return Unit.f107790a;
    }

    static /* synthetic */ Unit zze(PlaceSearchFragment placeSearchFragment, List list) {
        zzpz zzpzVar = placeSearchFragment.zze;
        if (zzpzVar == null) {
            Intrinsics.S("fragmentAdapter");
            throw null;
        }
        Intrinsics.m(list);
        zzpzVar.zzc(list);
        return Unit.f107790a;
    }

    static /* synthetic */ Unit zzf(PlaceSearchFragment placeSearchFragment, Exception exc) {
        ProgressBar progressBar = placeSearchFragment.zzf;
        if (progressBar == null) {
            Intrinsics.S("loadingProgressBar");
            throw null;
        }
        progressBar.setVisibility(8);
        placeSearchFragment.zzp(null, placeSearchFragment.requireContext().getString(R.string.place_search_loading_failed));
        PlaceSearchFragmentListener placeSearchFragmentListener = placeSearchFragment.zzh;
        if (placeSearchFragmentListener != null) {
            Intrinsics.m(exc);
            placeSearchFragmentListener.onRequestError(exc);
        }
        zzps zzpsVar = placeSearchFragment.zzg;
        if (zzpsVar != null) {
            zzpsVar.zzf();
            return Unit.f107790a;
        }
        Intrinsics.S("analyticsReporter");
        throw null;
    }

    static /* synthetic */ Unit zzj(PlaceSearchFragment placeSearchFragment, List list, int i10) {
        PlaceSearchFragmentListener placeSearchFragmentListener = placeSearchFragment.zzh;
        if (placeSearchFragmentListener != null) {
            placeSearchFragmentListener.onPlaceSelected(zzr((Place) list.get(i10)));
        }
        zzps zzpsVar = placeSearchFragment.zzg;
        if (zzpsVar != null) {
            zzpsVar.zze();
            return Unit.f107790a;
        }
        Intrinsics.S("analyticsReporter");
        throw null;
    }

    static /* synthetic */ void zzk(PlaceSearchFragment placeSearchFragment) {
        Parcelable parcelable = placeSearchFragment.zzi;
        if (parcelable != null) {
            RecyclerView recyclerView = placeSearchFragment.zzc;
            if (recyclerView == null) {
                Intrinsics.S("recyclerView");
                throw null;
            }
            RecyclerView.LayoutManager layoutManagerM0 = recyclerView.M0();
            if (layoutManagerM0 != null) {
                layoutManagerM0.x1(parcelable);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int zzl() {
        return ((Number) this.zzm.a(this, zza[0])).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzm() {
        Integer userRatingCount;
        this.zzj = true;
        List listU = CollectionsKt.U(zzpe.zzb);
        List list = this.zzl;
        if (list == null) {
            Intrinsics.S("content");
            throw null;
        }
        if (list.contains(Content.RATING)) {
            zzqn zzqnVar = this.zzb;
            if (zzqnVar == null) {
                Intrinsics.S("viewModel");
                throw null;
            }
            List list2 = (List) zzqnVar.zza().f();
            if (list2 != null) {
                List<Place> list3 = list2;
                if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                    for (Place place : list3) {
                        if (place.getRating() != null && place.getUserRatingCount() != null && ((userRatingCount = place.getUserRatingCount()) == null || userRatingCount.intValue() != 0)) {
                            ((ArrayList) listU).add(zzpe.zza);
                            break;
                        }
                    }
                }
            }
        }
        Context contextRequireContext = requireContext();
        Intrinsics.o(contextRequireContext, "requireContext(...)");
        zzpf zzpfVar = new zzpf(contextRequireContext, zzl(), listU);
        zzpfVar.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.google.android.libraries.places.widget.zzao
            @Override // android.content.DialogInterface.OnDismissListener
            public final /* synthetic */ void onDismiss(DialogInterface dialogInterface) {
                this.zza.zzj = false;
            }
        });
        zzpfVar.show();
    }

    private final void zzn() {
        zzp(null, null);
        ProgressBar progressBar = this.zzf;
        if (progressBar != null) {
            progressBar.setVisibility(0);
        } else {
            Intrinsics.S("loadingProgressBar");
            throw null;
        }
    }

    private final void zzo(List list) {
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.d0(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(zzr((Place) it.next()));
        }
        PlaceSearchFragmentListener placeSearchFragmentListener = this.zzh;
        if (placeSearchFragmentListener != null) {
            placeSearchFragmentListener.onLoad(arrayList);
        }
        zzps zzpsVar = this.zzg;
        if (zzpsVar != null) {
            zzpsVar.zzd();
        } else {
            Intrinsics.S("analyticsReporter");
            throw null;
        }
    }

    private final void zzp(List list, String str) {
        LinearLayout linearLayout = (LinearLayout) requireView().findViewById(R.id.place_search_attribution_container_top);
        if (linearLayout != null) {
            linearLayout.setVisibility(this.zzp == AttributionPosition.TOP ? 0 : 8);
        }
        LinearLayout linearLayout2 = (LinearLayout) requireView().findViewById(R.id.place_search_attribution_container_bottom);
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(this.zzp == AttributionPosition.BOTTOM ? 0 : 8);
        }
        if (list == null || list.size() == 0) {
            View viewFindViewById = requireView().findViewById(R.id.place_search_horizontal_top_gap);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(8);
            }
            View viewFindViewById2 = requireView().findViewById(R.id.place_search_horizontal_bottom_gap);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setVisibility(8);
            }
        } else {
            View viewFindViewById3 = requireView().findViewById(R.id.place_search_horizontal_top_gap);
            if (viewFindViewById3 != null) {
                viewFindViewById3.setVisibility(this.zzp == AttributionPosition.BOTTOM ? 0 : 8);
            }
            View viewFindViewById4 = requireView().findViewById(R.id.place_search_horizontal_bottom_gap);
            if (viewFindViewById4 != null) {
                viewFindViewById4.setVisibility(this.zzp == AttributionPosition.TOP ? 0 : 8);
            }
        }
        TextView textView = (TextView) requireView().findViewById(R.id.place_search_text_top);
        TextView textView2 = (TextView) requireView().findViewById(R.id.place_search_text_bottom);
        if (str == null) {
            if (textView != null) {
                textView.setVisibility(8);
            }
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
        } else if (this.zzp == AttributionPosition.TOP) {
            if (textView != null) {
                textView.setText(str);
            } else {
                textView = null;
            }
            if (textView != null) {
                textView.setVisibility(0);
            }
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
        } else {
            if (textView2 != null) {
                textView2.setText(str);
            } else {
                textView2 = null;
            }
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
            if (textView != null) {
                textView.setVisibility(8);
            }
        }
        zzop zzopVar = zzop.zza;
        Context contextRequireContext = requireContext();
        Intrinsics.o(contextRequireContext, "requireContext(...)");
        int iZza = zzoo.zza(contextRequireContext, zzl());
        View viewFindViewById5 = requireView().findViewById(R.id.place_search_attribution_container_top);
        View viewFindViewById6 = requireView().findViewById(R.id.place_search_attribution_container_bottom);
        ImageView imageView = viewFindViewById5 != null ? (ImageView) viewFindViewById5.findViewById(R.id.place_search_google_maps_attribution_image) : null;
        if (imageView != null) {
            imageView.setColorFilter(iZza);
        }
        ImageView imageView2 = viewFindViewById6 != null ? (ImageView) viewFindViewById6.findViewById(R.id.place_search_google_maps_attribution_image) : null;
        if (imageView2 != null) {
            imageView2.setColorFilter(iZza);
        }
        ImageView imageView3 = viewFindViewById5 != null ? (ImageView) viewFindViewById5.findViewById(R.id.place_search_disclosure_icon_image) : null;
        if (imageView3 != null) {
            imageView3.setColorFilter(iZza);
        }
        ImageView imageView4 = viewFindViewById6 != null ? (ImageView) viewFindViewById6.findViewById(R.id.place_search_disclosure_icon_image) : null;
        if (imageView4 != null) {
            imageView4.setColorFilter(iZza);
        }
        View viewFindViewById7 = viewFindViewById5 != null ? viewFindViewById5.findViewById(R.id.place_search_disclosure_icon) : null;
        View viewFindViewById8 = viewFindViewById6 != null ? viewFindViewById6.findViewById(R.id.place_search_disclosure_icon) : null;
        if (viewFindViewById7 != null) {
            viewFindViewById7.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.libraries.places.widget.zzap
                @Override // android.view.View.OnClickListener
                public final /* synthetic */ void onClick(View view) {
                    this.zza.zzm();
                }
            });
        }
        if (viewFindViewById7 != null) {
            zzol.zzb(viewFindViewById7);
        }
        if (viewFindViewById8 != null) {
            viewFindViewById8.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.libraries.places.widget.zzaq
                @Override // android.view.View.OnClickListener
                public final /* synthetic */ void onClick(View view) {
                    this.zza.zzm();
                }
            });
        }
        if (viewFindViewById8 != null) {
            zzol.zzb(viewFindViewById8);
        }
    }

    private final List zzq() {
        zzbk zzbkVar = new zzbk();
        List list = this.zzl;
        if (list == null) {
            Intrinsics.S("content");
            throw null;
        }
        if (list.contains(Content.MEDIA)) {
            zzbkVar.zza();
        }
        List list2 = this.zzl;
        if (list2 == null) {
            Intrinsics.S("content");
            throw null;
        }
        if (list2.contains(Content.ADDRESS)) {
            zzbkVar.zzb();
        }
        List list3 = this.zzl;
        if (list3 == null) {
            Intrinsics.S("content");
            throw null;
        }
        if (list3.contains(Content.RATING)) {
            zzbkVar.zzc();
        }
        List list4 = this.zzl;
        if (list4 == null) {
            Intrinsics.S("content");
            throw null;
        }
        if (list4.contains(Content.PRICE)) {
            zzbkVar.zzd();
        }
        List list5 = this.zzl;
        if (list5 == null) {
            Intrinsics.S("content");
            throw null;
        }
        if (list5.contains(Content.TYPE)) {
            zzbkVar.zze();
        }
        List list6 = this.zzl;
        if (list6 == null) {
            Intrinsics.S("content");
            throw null;
        }
        if (list6.contains(Content.ACCESSIBLE_ENTRANCE_ICON)) {
            zzbkVar.zzf();
        }
        List list7 = this.zzl;
        if (list7 == null) {
            Intrinsics.S("content");
            throw null;
        }
        if (list7.contains(Content.OPEN_NOW_STATUS)) {
            zzbkVar.zzg();
        }
        return zzbkVar.zzq();
    }

    private static final Place zzr(Place place) {
        Place.Builder builder = Place.builder();
        builder.setId(place.getId());
        builder.setLocation(place.getLocation());
        builder.setViewport(place.getViewport());
        Place placeBuild = builder.build();
        Intrinsics.o(placeBuild, "build(...)");
        return placeBuild;
    }

    public final void configureFromSearchByTextRequest(@RecentlyNonNull SearchByTextRequest request) {
        Intrinsics.p(request, "request");
        zzn();
        zzqn zzqnVar = this.zzb;
        if (zzqnVar == null) {
            Intrinsics.S("viewModel");
            throw null;
        }
        zzqnVar.zzf(request, zzq());
        zzps zzpsVar = this.zzg;
        if (zzpsVar != null) {
            zzpsVar.zzb(zzanc.SEARCH_BY_TEXT_REQUEST);
        } else {
            Intrinsics.S("analyticsReporter");
            throw null;
        }
    }

    public final void configureFromSearchNearbyRequest(@RecentlyNonNull SearchNearbyRequest request) {
        Intrinsics.p(request, "request");
        zzn();
        zzqn zzqnVar = this.zzb;
        if (zzqnVar == null) {
            Intrinsics.S("viewModel");
            throw null;
        }
        zzqnVar.zzg(request, zzq());
        zzps zzpsVar = this.zzg;
        if (zzpsVar != null) {
            zzpsVar.zzb(zzanc.SEARCH_NEARBY_REQUEST);
        } else {
            Intrinsics.S("analyticsReporter");
            throw null;
        }
    }

    public final boolean getPreferTruncation() {
        return this.zzo;
    }

    public final boolean getSelectable() {
        return this.zzn;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(@m Bundle bundle) {
        super.onCreate(bundle);
        Application application = requireActivity().getApplication();
        Intrinsics.o(application, "getApplication(...)");
        this.zzb = (zzqn) new k2(this, zzqb.zza(application)).c(zzqn.class);
    }

    @Override // androidx.fragment.app.Fragment
    @l
    public final View onCreateView(@RecentlyNonNull LayoutInflater inflater, @m ViewGroup viewGroup, @m Bundle bundle) {
        Intrinsics.p(inflater, "inflater");
        Bundle bundleRequireArguments = requireArguments();
        Intrinsics.o(bundleRequireArguments, "requireArguments(...)");
        Orientation orientation = (Orientation) zzoq.zza(bundleRequireArguments, "arg-orientation", Orientation.class);
        this.zzk = orientation;
        if (orientation == null) {
            Intrinsics.S("orientation");
            throw null;
        }
        int i10 = orientation == Orientation.VERTICAL ? R.layout.place_search_vertical_fragment : R.layout.place_search_horizontal_fragment;
        Bundle bundleRequireArguments2 = requireArguments();
        Intrinsics.o(bundleRequireArguments2, "requireArguments(...)");
        this.zzl = ((zzal) zzoq.zza(bundleRequireArguments2, "arg-content", zzal.class)).zza();
        this.zzm.b(this, zza[0], Integer.valueOf(requireArguments().getInt("arg-theme-res-id")));
        View viewInflate = inflater.cloneInContext(new ContextThemeWrapper(getContext(), zzl())).inflate(i10, viewGroup, false);
        Intrinsics.o(viewInflate, "inflate(...)");
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(@RecentlyNonNull Bundle outState) {
        Intrinsics.p(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putParcelable("arg-media-size", this.zzq);
        outState.putParcelable("arg-attribution-position", this.zzp);
        outState.putBoolean("arg-selectable", this.zzn);
        outState.putBoolean("arg-prefer-truncation", this.zzo);
        outState.putBoolean("arg-show-legal-disclosures", this.zzj);
        RecyclerView recyclerView = this.zzc;
        if (recyclerView == null) {
            Intrinsics.S("recyclerView");
            throw null;
        }
        RecyclerView.LayoutManager layoutManagerM0 = recyclerView.M0();
        Parcelable parcelableY1 = layoutManagerM0 != null ? layoutManagerM0.y1() : null;
        if (parcelableY1 != null) {
            outState.putParcelable("arg-scroll-state", parcelableY1);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(@RecentlyNonNull View view, @m Bundle bundle) {
        zzamv zzamvVar;
        zzanf zzanfVar;
        zzamx zzamxVar;
        Intrinsics.p(view, "view");
        super.onViewCreated(view, bundle);
        if (bundle != null) {
            this.zzo = bundle.getBoolean("arg-prefer-truncation");
            this.zzn = bundle.getBoolean("arg-selectable");
            this.zzq = (MediaSize) zzoq.zza(bundle, "arg-media-size", MediaSize.class);
            this.zzp = (AttributionPosition) zzoq.zza(bundle, "arg-attribution-position", AttributionPosition.class);
            if (bundle.containsKey("arg-scroll-state")) {
                this.zzi = zzoq.zza(bundle, "arg-scroll-state", Parcelable.class);
            }
            boolean z10 = bundle.getBoolean("arg-show-legal-disclosures");
            this.zzj = z10;
            if (z10) {
                zzm();
            }
        }
        this.zzf = (ProgressBar) view.findViewById(R.id.loading_indicator);
        this.zzc = (RecyclerView) view.findViewById(R.id.place_search_list_recycler_view);
        Orientation orientation = this.zzk;
        if (orientation == null) {
            Intrinsics.S("orientation");
            throw null;
        }
        zzana zzanaVar = orientation == Orientation.VERTICAL ? zzana.ORIENTATION_VERTICAL : zzana.ORIENTATION_HORIZONTAL;
        List list = this.zzl;
        if (list == null) {
            Intrinsics.S("content");
            throw null;
        }
        List<Content> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.d0(list2, 10));
        for (Content content : list2) {
            Parcelable.Creator<MediaSize> creator = MediaSize.CREATOR;
            Content content2 = Content.MEDIA;
            Parcelable.Creator<AttributionPosition> creator2 = AttributionPosition.CREATOR;
            switch (content.ordinal()) {
                case 0:
                    zzamxVar = zzamx.PHOTO;
                    break;
                case 1:
                    zzamxVar = zzamx.ADDRESS;
                    break;
                case 2:
                    zzamxVar = zzamx.RATING;
                    break;
                case 3:
                    zzamxVar = zzamx.PRICE;
                    break;
                case 4:
                    zzamxVar = zzamx.TYPE;
                    break;
                case 5:
                    zzamxVar = zzamx.ACCESSIBILITY;
                    break;
                case 6:
                    zzamxVar = zzamx.OPEN_NOW_STATUS;
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            arrayList.add(zzamxVar);
        }
        boolean z11 = this.zzn;
        boolean z12 = this.zzo;
        MediaSize mediaSize = this.zzq;
        Parcelable.Creator<MediaSize> creator3 = MediaSize.CREATOR;
        Content content3 = Content.MEDIA;
        Parcelable.Creator<AttributionPosition> creator4 = AttributionPosition.CREATOR;
        int iOrdinal = mediaSize.ordinal();
        if (iOrdinal == 0) {
            zzamvVar = zzamv.SMALL;
        } else if (iOrdinal == 1) {
            zzamvVar = zzamv.MEDIUM;
        } else {
            if (iOrdinal != 2) {
                throw new NoWhenBranchMatchedException();
            }
            zzamvVar = zzamv.LARGE;
        }
        zzamv zzamvVar2 = zzamvVar;
        int iOrdinal2 = this.zzp.ordinal();
        if (iOrdinal2 == 0) {
            zzanfVar = zzanf.POSITION_TOP;
        } else {
            if (iOrdinal2 != 1) {
                throw new NoWhenBranchMatchedException();
            }
            zzanfVar = zzanf.POSITION_BOTTOM;
        }
        zzanf zzanfVar2 = zzanfVar;
        Context contextRequireContext = requireContext();
        Intrinsics.o(contextRequireContext, "requireContext(...)");
        zzps zzpsVar = new zzps(zzanaVar, arrayList, z11, z12, zzamvVar2, zzanfVar2, contextRequireContext, zzl());
        this.zzg = zzpsVar;
        zzqn zzqnVar = this.zzb;
        if (zzqnVar == null) {
            Intrinsics.S("viewModel");
            throw null;
        }
        zzpp zzppVarZze = zzqnVar.zze();
        zzpsVar.zza(zzppVarZze != null ? zzppVarZze.zzd() : null);
        zzp(null, "");
        zzqn zzqnVar2 = this.zzb;
        if (zzqnVar2 == null) {
            Intrinsics.S("viewModel");
            throw null;
        }
        zzqnVar2.zza().k(getViewLifecycleOwner(), new zzau(new Function1() { // from class: com.google.android.libraries.places.widget.zzat
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return PlaceSearchFragment.zzd(this.zza, (List) obj);
            }
        }));
        zzqn zzqnVar3 = this.zzb;
        if (zzqnVar3 == null) {
            Intrinsics.S("viewModel");
            throw null;
        }
        zzqnVar3.zzc().k(getViewLifecycleOwner(), new zzau(new Function1() { // from class: com.google.android.libraries.places.widget.zzam
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return PlaceSearchFragment.zze(this.zza, (List) obj);
            }
        }));
        zzqn zzqnVar4 = this.zzb;
        if (zzqnVar4 == null) {
            Intrinsics.S("viewModel");
            throw null;
        }
        zzqnVar4.zzb().k(getViewLifecycleOwner(), new zzau(new Function1() { // from class: com.google.android.libraries.places.widget.zzan
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return PlaceSearchFragment.zzf(this.zza, (Exception) obj);
            }
        }));
        zzps zzpsVar2 = this.zzg;
        if (zzpsVar2 == null) {
            Intrinsics.S("analyticsReporter");
            throw null;
        }
        zzpsVar2.zzc();
    }

    public final void registerListener(@RecentlyNonNull PlaceSearchFragmentListener listener) {
        Intrinsics.p(listener, "listener");
        this.zzh = listener;
    }

    public final void setAttributionPosition(@RecentlyNonNull AttributionPosition attributionPosition) {
        Intrinsics.p(attributionPosition, "<set-?>");
        this.zzp = attributionPosition;
    }

    public final void setMediaSize(@RecentlyNonNull MediaSize mediaSize) {
        Intrinsics.p(mediaSize, "<set-?>");
        this.zzq = mediaSize;
    }

    public final void setPreferTruncation(boolean z10) {
        this.zzo = z10;
    }

    public final void setSelectable(boolean z10) {
        this.zzn = z10;
    }

    public final void unregisterListener() {
        this.zzh = null;
    }

    @l
    public final AttributionPosition zza() {
        return this.zzp;
    }

    @JvmStatic
    @JvmOverloads
    @l
    public static final PlaceSearchFragment newInstance(@RecentlyNonNull List<? extends Content> list, @RecentlyNonNull Orientation orientation) {
        return Companion.newInstance(list, orientation);
    }

    @JvmStatic
    @JvmOverloads
    @l
    public static final PlaceSearchFragment newInstance(@RecentlyNonNull List<? extends Content> list, @RecentlyNonNull Orientation orientation, @h1 int i10) {
        return Companion.newInstance(list, orientation, i10);
    }
}