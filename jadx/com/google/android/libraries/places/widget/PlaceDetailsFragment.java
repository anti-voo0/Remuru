package com.google.android.libraries.places.widget;

import android.app.Application;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.h1;
import androidx.constraintlayout.compose.f;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.d0;
import androidx.lifecycle.k2;
import androidx.lifecycle.p0;
import androidx.lifecycle.v0;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.libraries.places.R;
import com.google.android.libraries.places.api.model.GenerativeSummary;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.internal.zzamc;
import com.google.android.libraries.places.internal.zzamf;
import com.google.android.libraries.places.internal.zzamh;
import com.google.android.libraries.places.internal.zzoo;
import com.google.android.libraries.places.internal.zzop;
import com.google.android.libraries.places.internal.zzoq;
import com.google.android.libraries.places.internal.zzpe;
import com.google.android.libraries.places.internal.zzpf;
import com.google.android.libraries.places.internal.zzph;
import com.google.android.libraries.places.internal.zzpp;
import com.google.android.libraries.places.widget.internal.photoviewer.PlacesLightboxActivity;
import com.google.android.libraries.places.widget.internal.placedetails.zzbc;
import com.google.android.libraries.places.widget.internal.placedetails.zzbd;
import com.google.android.libraries.places.widget.internal.placedetails.zzbj;
import com.google.android.libraries.places.widget.internal.placedetails.zzbk;
import com.google.android.libraries.places.widget.internal.placedetails.zzbl;
import com.google.android.libraries.places.widget.internal.placedetails.zzbm;
import com.google.android.libraries.places.widget.internal.placedetails.zzbn;
import com.google.android.libraries.places.widget.internal.placedetails.zzbo;
import com.google.android.libraries.places.widget.internal.placedetails.zzbp;
import com.google.android.libraries.places.widget.internal.placedetails.zzbq;
import com.google.android.libraries.places.widget.internal.placedetails.zzck;
import com.google.android.libraries.places.widget.model.Orientation;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.d;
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
import kotlinx.coroutines.k;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u008a\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u008a\u00012\u00020\u0001:\u0006\u0088\u0001\u0089\u0001\u008a\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010>\u001a\u00020?2\b\u0010@\u001a\u0004\u0018\u00010AH\u0016J$\u0010B\u001a\u00020\u00052\u0006\u0010C\u001a\u00020D2\b\u0010E\u001a\u0004\u0018\u00010F2\b\u0010@\u001a\u0004\u0018\u00010AH\u0016J\u001a\u0010G\u001a\u00020?2\u0006\u0010H\u001a\u00020\u00052\b\u0010@\u001a\u0004\u0018\u00010AH\u0016J\u0010\u0010I\u001a\u00020?2\u0006\u0010J\u001a\u00020\u0005H\u0002J\u0010\u0010K\u001a\u00020?2\u0006\u0010L\u001a\u00020MH\u0002J\u0010\u0010N\u001a\u00020?2\u0006\u0010O\u001a\u00020AH\u0016J\b\u0010P\u001a\u00020=H\u0002J\b\u0010Q\u001a\u00020=H\u0002J\b\u0010R\u001a\u00020?H\u0002J\b\u0010S\u001a\u00020?H\u0002J\u0010\u0010T\u001a\u00020?2\u0006\u0010U\u001a\u00020VH\u0007J\u0010\u0010W\u001a\u00020?2\u0006\u0010X\u001a\u00020VH\u0007J\u0010\u0010Y\u001a\u00020?2\u0006\u0010Z\u001a\u00020[H\u0007J\u0010\u0010\\\u001a\u00020?2\u0006\u0010]\u001a\u000202H\u0007J\b\u0010^\u001a\u00020_H\u0002J\b\u0010`\u001a\u00020?H\u0002J\b\u0010a\u001a\u00020?H\u0002J\u0010\u0010d\u001a\u00020?2\u0006\u0010e\u001a\u000204H\u0002J\u0010\u0010f\u001a\u00020?2\u0006\u0010g\u001a\u00020hH\u0002J\b\u0010i\u001a\u00020=H\u0002J\b\u0010j\u001a\u00020?H\u0002J\u0014\u0010k\u001a\u00020?2\n\u0010l\u001a\u00060mj\u0002`nH\u0002J\"\u0010o\u001a\u00020?2\u0006\u0010H\u001a\u00020\u00052\b\u0010p\u001a\u0004\u0018\u00010q2\u0006\u0010r\u001a\u00020=H\u0002J1\u0010s\u001a\u00020?2\u0006\u0010t\u001a\u00020u2\u0006\u0010v\u001a\u00020\u00072\u0012\u0010w\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050x\"\u00020\u0005H\u0002¢\u0006\u0002\u0010yJ\u0018\u0010z\u001a\u00020?2\u0006\u0010v\u001a\u00020\u00072\u0006\u0010{\u001a\u00020=H\u0002J\u0010\u0010|\u001a\u00020?2\u0006\u0010v\u001a\u00020\u0007H\u0002J\u000e\u0010}\u001a\b\u0012\u0004\u0012\u00020.0)H\u0002J\u0010\u0010~\u001a\u00020?2\u0006\u0010g\u001a\u00020hH\u0002J\b\u0010\u007f\u001a\u00020?H\u0002J\u0011\u0010\u0080\u0001\u001a\u00020?2\u0006\u0010H\u001a\u00020\u0005H\u0002J\u000e\u0010\u0081\u0001\u001a\u00030\u0082\u0001*\u00020'H\u0002J\u000e\u0010\u0083\u0001\u001a\u00030\u0084\u0001*\u00020*H\u0002J\u0013\u0010\u0085\u0001\u001a\u00020?2\b\u0010\u0086\u0001\u001a\u00030\u0087\u0001H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010(\u001a\b\u0012\u0004\u0012\u00020*0)X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010-\u001a\b\u0012\u0004\u0012\u00020.0)X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u000200X\u0082.¢\u0006\u0002\n\u0000R\u0010\u00101\u001a\u0004\u0018\u000102X\u0082\u000e¢\u0006\u0002\n\u0000R+\u00105\u001a\u0002042\u0006\u00103\u001a\u0002048B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u000e\u0010<\u001a\u00020=X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010b\u001a\u00020cX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u008b\u0001"}, d2 = {"Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "collageLayout", "Landroid/view/View;", "image", "Landroid/widget/ImageView;", "image2", "image3", "displayName", "Landroid/widget/TextView;", "summary", "genAiContent", "genAiSummary", "genAiDisclosure", "genAiMenu", "Landroid/widget/ImageButton;", "summaryAndTabsDivider", "tabLayout", "Lcom/google/android/material/tabs/TabLayout;", "tabsAndTabContentDivider", "viewPager", "Landroidx/viewpager2/widget/ViewPager2;", "pagerAdapter", "Lcom/google/android/libraries/places/widget/internal/placedetails/TabsPagerAdapter;", "loadingProgressBar", "Landroid/widget/ProgressBar;", "loadingFailedMessage", "metadataViewController", "Lcom/google/android/libraries/places/widget/internal/placedetails/MetadataViewController;", "attributionImage", "legalDisclosuresIcon", "numberOfPhotosChipLabel", "numberOfPhotosChip", "loadFailureUi", "image2CardView", "image3CardView", "orientation", "Lcom/google/android/libraries/places/widget/model/Orientation;", "content", "", "Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;", "analyticsReporter", "Lcom/google/android/libraries/places/widget/internal/placedetails/AnalyticsReporter;", "fieldsToLoad", "Lcom/google/android/libraries/places/api/model/Place$Field;", "viewModel", "Lcom/google/android/libraries/places/widget/internal/placedetails/PlaceDetailsViewModel;", "_placeLoadListener", "Lcom/google/android/libraries/places/widget/PlaceLoadListener;", "<set-?>", "", "themeResId", "getThemeResId", "()I", "setThemeResId", "(I)V", "themeResId$delegate", "Lkotlin/properties/ReadWriteProperty;", "showLegalDisclosuresDialog", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "showPopupMenu", "anchorView", "openUriInBrowser", "uri", "Landroid/net/Uri;", "onSaveInstanceState", "outState", "isRatingPresented", "isReviewsPresented", "openLegalDisclosuresDialog", "updateNumberOfPhotosChipLabel", "loadWithPlaceId", "placeId", "", "loadWithResourceName", "resourceName", "loadWithCoordinates", "coordinates", "Lcom/google/android/gms/maps/model/LatLng;", "setPlaceLoadListener", "listener", "createRequestConfigs", "Lcom/google/android/libraries/places/widget/internal/placedetails/PlaceDetailsViewModel$RequestConfiguration;", "showLoadingState", "updateImageButton", "onClickListener", "Landroid/view/View$OnClickListener;", "startPhotoPager", "index", "updateUi", "place", "Lcom/google/android/libraries/places/api/model/Place;", "showGenerativeSummaryIfAvailable", "hideAllContent", "onPlaceLoadFailed", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "setContent", "text", "", "contentSelected", "updateImage", "placeImage", "Lcom/google/android/libraries/places/widget/internal/placedetails/PlaceImage;", "imageView", "wrapperViews", "", "(Lcom/google/android/libraries/places/widget/internal/placedetails/PlaceImage;Landroid/widget/ImageView;[Landroid/view/View;)V", "configureImportanceForAccessibility", "isImportant", "handleFailureForViewTarget", "contentToPlaceFields", "setUpTabs", "onTabsContentUpdated", "updatePagerViewHeight", "toAnalyticsOrientation", "Lcom/google/common/logging/location/PlacesProto$PlaceDetailsWidgetProto$PlaceDetailsWidgetOrientation;", "toAnalyticsContent", "Lcom/google/common/logging/location/PlacesProto$PlaceDetailsWidgetProto$PlaceDetailsWidgetContent;", "setTestComponent", "component", "Lcom/google/android/libraries/places/widget/internal/inject/PlacesWidgetComponent;", "Content", "ParcelableContentList", "Companion", "java.com.google.android.libraries.places.widget_place_details_3p"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlaceDetailsFragment extends Fragment {
    private Orientation zzA;
    private List zzB;
    private com.google.android.libraries.places.widget.internal.placedetails.zzo zzC;
    private List zzD;
    private zzbj zzE;

    @m
    private PlaceLoadListener zzF;
    private boolean zzH;
    private View zzb;
    private ImageView zzc;
    private ImageView zzd;
    private ImageView zze;
    private TextView zzf;
    private TextView zzg;
    private View zzh;
    private TextView zzi;
    private TextView zzj;
    private ImageButton zzk;
    private View zzl;
    private TabLayout zzm;
    private View zzn;
    private ViewPager2 zzo;
    private zzck zzp;
    private ProgressBar zzq;
    private TextView zzr;
    private com.google.android.libraries.places.widget.internal.placedetails.zzad zzs;
    private ImageView zzt;
    private ImageView zzu;
    private TextView zzv;
    private View zzw;
    private View zzx;
    private View zzy;
    private View zzz;
    static final /* synthetic */ KProperty[] zza = {f.a(PlaceDetailsFragment.class, "themeResId", "getThemeResId()I", 0)};

    @l
    public static final Companion Companion = new Companion(null);

    @l
    private static final Uri zzJ = Uri.parse("https://support.google.com/local-listings/answer/9851099");

    @l
    @JvmField
    public static final List<Content> STANDARD_CONTENT = CollectionsKt.Q(Content.MEDIA, Content.ADDRESS, Content.RATING, Content.TYPE, Content.PRICE, Content.ACCESSIBLE_ENTRANCE_ICON, Content.SUMMARY, Content.OPENING_HOURS, Content.WEBSITE, Content.PHONE_NUMBER, Content.TYPE_SPECIFIC_HIGHLIGHTS, Content.REVIEWS, Content.FEATURES);

    @l
    @JvmField
    public static final List<Content> ALL_CONTENT = CollectionsKt.a6(Content.getEntries());

    @l
    private final ReadWriteProperty zzG = Delegates.f108397a.a();

    @l
    private final View.OnClickListener zzI = new View.OnClickListener() { // from class: com.google.android.libraries.places.widget.zzad
        @Override // android.view.View.OnClickListener
        public final /* synthetic */ void onClick(View view) {
            PlaceDetailsFragment.zzf(this.zza, view);
        }
    };

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0017\u001a\u00020\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0003\u0010\u001c\u001a\u00020\u001dH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\n\u0010\u0003R\u0016\u0010\u000b\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\f\u0010\u0003R\u0016\u0010\r\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u000e\u0010\u0003R\u0016\u0010\u000f\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0010\u0010\u0003R\u0016\u0010\u0011\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0012\u0010\u0003R\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Companion;", "", "<init>", "()V", "TAG", "", "VIEW_PAGER_FRAGMENT_TAG_PREFIX", "ABOUT_AI_SUMMARY_URL", "Landroid/net/Uri;", "RESOURCE_NAME_PREFIX", "getRESOURCE_NAME_PREFIX$annotations", "ARG_ORIENTATION", "getARG_ORIENTATION$annotations", "ARG_CONTENT", "getARG_CONTENT$annotations", "ARG_THEME_RES_ID", "getARG_THEME_RES_ID$annotations", "ARG_SHOW_LEGAL_DISCLOSURES", "getARG_SHOW_LEGAL_DISCLOSURES$annotations", "STANDARD_CONTENT", "", "Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;", "ALL_CONTENT", "newInstance", "Lcom/google/android/libraries/places/widget/PlaceDetailsFragment;", "content", "orientation", "Lcom/google/android/libraries/places/widget/model/Orientation;", "theme", "", "java.com.google.android.libraries.places.widget_place_details_3p"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
            throw null;
        }

        @RecentlyNonNull
        public static /* synthetic */ PlaceDetailsFragment newInstance$default(@RecentlyNonNull Companion companion, @RecentlyNonNull List list, @RecentlyNonNull Orientation orientation, int i10, int i11, @RecentlyNonNull Object obj) {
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
        public final PlaceDetailsFragment newInstance(@RecentlyNonNull List<? extends Content> content) {
            Intrinsics.p(content, "content");
            return newInstance$default(this, content, null, 0, 6, null);
        }

        public /* synthetic */ Companion(@RecentlyNonNull DefaultConstructorMarker defaultConstructorMarker) {
        }

        @JvmStatic
        @JvmOverloads
        @l
        public final PlaceDetailsFragment newInstance(@RecentlyNonNull List<? extends Content> content, @RecentlyNonNull Orientation orientation) {
            Intrinsics.p(content, "content");
            Intrinsics.p(orientation, "orientation");
            return newInstance$default(this, content, orientation, 0, 4, null);
        }

        @JvmStatic
        @JvmOverloads
        @l
        public final PlaceDetailsFragment newInstance(@RecentlyNonNull List<? extends Content> content, @RecentlyNonNull Orientation orientation, @h1 int i10) {
            Intrinsics.p(content, "content");
            Intrinsics.p(orientation, "orientation");
            PlaceDetailsFragment placeDetailsFragment = new PlaceDetailsFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("arg-content", new zzr(content));
            bundle.putParcelable("arg-orientation", orientation);
            bundle.putInt("arg-theme-res-id", i10);
            placeDetailsFragment.setArguments(bundle);
            return placeDetailsFragment;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0013\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lcom/google/android/libraries/places/widget/PlaceDetailsFragment$Content;", "", "<init>", "(Ljava/lang/String;I)V", "MEDIA", "ADDRESS", "RATING", "PRICE", "TYPE", "ACCESSIBLE_ENTRANCE_ICON", "OPEN_NOW_STATUS", "SUMMARY", "OPENING_HOURS", "WEBSITE", "PHONE_NUMBER", "TYPE_SPECIFIC_HIGHLIGHTS", "REVIEWS", "PLUS_CODE", "FEATURES", "GENERATIVE_SUMMARY", "java.com.google.android.libraries.places.widget_place_details_3p"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Content {

        @RecentlyNonNull
        public static final Content ACCESSIBLE_ENTRANCE_ICON;

        @RecentlyNonNull
        public static final Content ADDRESS;

        @RecentlyNonNull
        public static final Content FEATURES;

        @RecentlyNonNull
        public static final Content GENERATIVE_SUMMARY;

        @RecentlyNonNull
        public static final Content MEDIA;

        @RecentlyNonNull
        public static final Content OPENING_HOURS;

        @RecentlyNonNull
        public static final Content OPEN_NOW_STATUS;

        @RecentlyNonNull
        public static final Content PHONE_NUMBER;

        @RecentlyNonNull
        public static final Content PLUS_CODE;

        @RecentlyNonNull
        public static final Content PRICE;

        @RecentlyNonNull
        public static final Content RATING;

        @RecentlyNonNull
        public static final Content REVIEWS;

        @RecentlyNonNull
        public static final Content SUMMARY;

        @RecentlyNonNull
        public static final Content TYPE;

        @RecentlyNonNull
        public static final Content TYPE_SPECIFIC_HIGHLIGHTS;

        @RecentlyNonNull
        public static final Content WEBSITE;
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
            Content content8 = new Content("SUMMARY", 7);
            SUMMARY = content8;
            Content content9 = new Content("OPENING_HOURS", 8);
            OPENING_HOURS = content9;
            Content content10 = new Content("WEBSITE", 9);
            WEBSITE = content10;
            Content content11 = new Content("PHONE_NUMBER", 10);
            PHONE_NUMBER = content11;
            Content content12 = new Content("TYPE_SPECIFIC_HIGHLIGHTS", 11);
            TYPE_SPECIFIC_HIGHLIGHTS = content12;
            Content content13 = new Content("REVIEWS", 12);
            REVIEWS = content13;
            Content content14 = new Content("PLUS_CODE", 13);
            PLUS_CODE = content14;
            Content content15 = new Content("FEATURES", 14);
            FEATURES = content15;
            Content content16 = new Content("GENERATIVE_SUMMARY", 15);
            GENERATIVE_SUMMARY = content16;
            Content[] contentArr = {content, content2, content3, content4, content5, content6, content7, content8, content9, content10, content11, content12, content13, content14, content15, content16};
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
    public static final PlaceDetailsFragment newInstance(@RecentlyNonNull List<? extends Content> list) {
        return Companion.newInstance(list);
    }

    private final void zzA(final zzbq zzbqVar, final ImageView imageView, final View... viewArr) {
        requireView().post(new Runnable() { // from class: com.google.android.libraries.places.widget.zzab
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                PlaceDetailsFragment.zzo(this.zza, zzbqVar, imageView, viewArr);
            }
        });
    }

    private final void zzB(ImageView imageView, boolean z10) {
        if (z10) {
            imageView.setImportantForAccessibility(1);
            imageView.setContentDescription(requireContext().getString(R.string.place_details_image_content_description));
        } else {
            imageView.setImportantForAccessibility(4);
            imageView.setContentDescription(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzC() {
        ViewPager2 viewPager2 = this.zzo;
        if (viewPager2 == null) {
            Intrinsics.S("viewPager");
            throw null;
        }
        int iH = viewPager2.h();
        FragmentManager childFragmentManager = getChildFragmentManager();
        StringBuilder sb2 = new StringBuilder(String.valueOf(iH).length() + 1);
        sb2.append("f");
        sb2.append(iH);
        Fragment fragmentW0 = childFragmentManager.w0(sb2.toString());
        final View view = fragmentW0 != null ? fragmentW0.getView() : null;
        if (view != null) {
            view.post(new Runnable() { // from class: com.google.android.libraries.places.widget.zzt
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    PlaceDetailsFragment.zzq(view, this);
                }
            });
        } else {
            new StringBuilder(String.valueOf(iH).length() + 34);
        }
    }

    public static final /* synthetic */ void zza(@RecentlyNonNull final PlaceDetailsFragment placeDetailsFragment, @RecentlyNonNull Place place) {
        ProgressBar progressBar = placeDetailsFragment.zzq;
        if (progressBar == null) {
            Intrinsics.S("loadingProgressBar");
            throw null;
        }
        progressBar.setVisibility(8);
        TextView textView = placeDetailsFragment.zzf;
        if (textView == null) {
            Intrinsics.S("displayName");
            throw null;
        }
        placeDetailsFragment.zzz(textView, place.getDisplayName(), true);
        com.google.android.libraries.places.widget.internal.placedetails.zzad zzadVar = placeDetailsFragment.zzs;
        if (zzadVar == null) {
            Intrinsics.S("metadataViewController");
            throw null;
        }
        List list = placeDetailsFragment.zzB;
        if (list == null) {
            Intrinsics.S("content");
            throw null;
        }
        boolean zContains = list.contains(Content.RATING);
        List list2 = placeDetailsFragment.zzB;
        if (list2 == null) {
            Intrinsics.S("content");
            throw null;
        }
        boolean zContains2 = list2.contains(Content.TYPE);
        List list3 = placeDetailsFragment.zzB;
        if (list3 == null) {
            Intrinsics.S("content");
            throw null;
        }
        boolean zContains3 = list3.contains(Content.PRICE);
        List list4 = placeDetailsFragment.zzB;
        if (list4 == null) {
            Intrinsics.S("content");
            throw null;
        }
        boolean zContains4 = list4.contains(Content.ACCESSIBLE_ENTRANCE_ICON);
        List list5 = placeDetailsFragment.zzB;
        if (list5 == null) {
            Intrinsics.S("content");
            throw null;
        }
        boolean zContains5 = list5.contains(Content.OPEN_NOW_STATUS);
        com.google.android.libraries.places.widget.internal.placedetails.zzo zzoVar = placeDetailsFragment.zzC;
        if (zzoVar == null) {
            Intrinsics.S("analyticsReporter");
            throw null;
        }
        zzadVar.zza(place, zContains, zContains2, zContains3, zContains4, zContains5, zzoVar);
        com.google.android.libraries.places.widget.internal.placedetails.zzad zzadVar2 = placeDetailsFragment.zzs;
        if (zzadVar2 == null) {
            Intrinsics.S("metadataViewController");
            throw null;
        }
        com.google.android.libraries.places.widget.internal.placedetails.zzo zzoVar2 = placeDetailsFragment.zzC;
        if (zzoVar2 == null) {
            Intrinsics.S("analyticsReporter");
            throw null;
        }
        zzadVar2.zzb(place, zzoVar2);
        List list6 = placeDetailsFragment.zzB;
        if (list6 == null) {
            Intrinsics.S("content");
            throw null;
        }
        if (list6.contains(Content.GENERATIVE_SUMMARY) && placeDetailsFragment.zzx()) {
            TextView textView2 = placeDetailsFragment.zzg;
            if (textView2 == null) {
                Intrinsics.S("summary");
                throw null;
            }
            textView2.setVisibility(8);
            View view = placeDetailsFragment.zzh;
            if (view == null) {
                Intrinsics.S("genAiContent");
                throw null;
            }
            view.setVisibility(0);
        } else {
            TextView textView3 = placeDetailsFragment.zzg;
            if (textView3 == null) {
                Intrinsics.S("summary");
                throw null;
            }
            String editorialSummary = place.getEditorialSummary();
            List list7 = placeDetailsFragment.zzB;
            if (list7 == null) {
                Intrinsics.S("content");
                throw null;
            }
            placeDetailsFragment.zzz(textView3, editorialSummary, list7.contains(Content.SUMMARY));
            View view2 = placeDetailsFragment.zzh;
            if (view2 == null) {
                Intrinsics.S("genAiContent");
                throw null;
            }
            view2.setVisibility(8);
        }
        FragmentManager childFragmentManager = placeDetailsFragment.getChildFragmentManager();
        Intrinsics.o(childFragmentManager, "getChildFragmentManager(...)");
        d0 lifecycle = placeDetailsFragment.getLifecycle();
        Intrinsics.o(lifecycle, "<get-lifecycle>(...)");
        Context contextRequireContext = placeDetailsFragment.requireContext();
        Intrinsics.o(contextRequireContext, "requireContext(...)");
        List list8 = placeDetailsFragment.zzB;
        if (list8 == null) {
            Intrinsics.S("content");
            throw null;
        }
        boolean zContains6 = list8.contains(Content.FEATURES);
        List list9 = placeDetailsFragment.zzB;
        if (list9 == null) {
            Intrinsics.S("content");
            throw null;
        }
        zzck zzckVar = new zzck(childFragmentManager, lifecycle, contextRequireContext, zContains6, list9.contains(Content.OPENING_HOURS), place, placeDetailsFragment.zzr());
        placeDetailsFragment.zzp = zzckVar;
        ViewPager2 viewPager2 = placeDetailsFragment.zzo;
        if (viewPager2 == null) {
            Intrinsics.S("viewPager");
            throw null;
        }
        viewPager2.z(zzckVar);
        ViewPager2 viewPager22 = placeDetailsFragment.zzo;
        if (viewPager22 == null) {
            Intrinsics.S("viewPager");
            throw null;
        }
        viewPager22.u(new zzah(placeDetailsFragment));
        zzck zzckVar2 = placeDetailsFragment.zzp;
        if (zzckVar2 == null) {
            Intrinsics.S("pagerAdapter");
            throw null;
        }
        int itemCount = zzckVar2.getItemCount();
        if (itemCount < 2) {
            TabLayout tabLayout = placeDetailsFragment.zzm;
            if (tabLayout == null) {
                Intrinsics.S("tabLayout");
                throw null;
            }
            tabLayout.setVisibility(8);
            View view3 = placeDetailsFragment.zzn;
            if (view3 == null) {
                Intrinsics.S("tabsAndTabContentDivider");
                throw null;
            }
            view3.setVisibility(8);
        } else {
            TabLayout tabLayout2 = placeDetailsFragment.zzm;
            if (tabLayout2 == null) {
                Intrinsics.S("tabLayout");
                throw null;
            }
            tabLayout2.setVisibility(0);
            View view4 = placeDetailsFragment.zzn;
            if (view4 == null) {
                Intrinsics.S("tabsAndTabContentDivider");
                throw null;
            }
            view4.setVisibility(0);
        }
        if (itemCount == 0) {
            ViewPager2 viewPager23 = placeDetailsFragment.zzo;
            if (viewPager23 == null) {
                Intrinsics.S("viewPager");
                throw null;
            }
            viewPager23.setVisibility(8);
            View view5 = placeDetailsFragment.zzl;
            if (view5 == null) {
                Intrinsics.S("summaryAndTabsDivider");
                throw null;
            }
            view5.setVisibility(8);
        } else {
            ViewPager2 viewPager24 = placeDetailsFragment.zzo;
            if (viewPager24 == null) {
                Intrinsics.S("viewPager");
                throw null;
            }
            viewPager24.setVisibility(0);
            View view6 = placeDetailsFragment.zzl;
            if (view6 == null) {
                Intrinsics.S("summaryAndTabsDivider");
                throw null;
            }
            view6.setVisibility(0);
        }
        TabLayout tabLayout3 = placeDetailsFragment.zzm;
        if (tabLayout3 == null) {
            Intrinsics.S("tabLayout");
            throw null;
        }
        ViewPager2 viewPager25 = placeDetailsFragment.zzo;
        if (viewPager25 == null) {
            Intrinsics.S("viewPager");
            throw null;
        }
        new d(tabLayout3, viewPager25, new d.b() { // from class: com.google.android.libraries.places.widget.zzac
            @Override // com.google.android.material.tabs.d.b
            public final /* synthetic */ void onConfigureTab(TabLayout.i iVar, int i10) {
                PlaceDetailsFragment.zzp(this.zza, iVar, i10);
            }
        }).a();
        ImageView imageView = placeDetailsFragment.zzc;
        if (imageView == null) {
            Intrinsics.S("image");
            throw null;
        }
        View.OnClickListener onClickListener = placeDetailsFragment.zzI;
        imageView.setOnClickListener(onClickListener);
        ImageView imageView2 = placeDetailsFragment.zzd;
        if (imageView2 == null) {
            Intrinsics.S("image2");
            throw null;
        }
        imageView2.setOnClickListener(onClickListener);
        ImageView imageView3 = placeDetailsFragment.zze;
        if (imageView3 == null) {
            Intrinsics.S("image3");
            throw null;
        }
        imageView3.setOnClickListener(onClickListener);
        Place.Builder builder = Place.builder();
        builder.setId(place.getId());
        builder.setViewport(place.getViewport());
        builder.setLocation(place.getLocation());
        Place placeBuild = builder.build();
        PlaceLoadListener placeLoadListener = placeDetailsFragment.zzF;
        if (placeLoadListener != null) {
            Intrinsics.m(placeBuild);
            placeLoadListener.onSuccess(placeBuild);
        }
        com.google.android.libraries.places.widget.internal.placedetails.zzo zzoVar3 = placeDetailsFragment.zzC;
        if (zzoVar3 == null) {
            Intrinsics.S("analyticsReporter");
            throw null;
        }
        Context contextRequireContext2 = placeDetailsFragment.requireContext();
        Intrinsics.o(contextRequireContext2, "requireContext(...)");
        zzoVar3.zzc(contextRequireContext2);
    }

    public static final /* synthetic */ void zzb(@RecentlyNonNull PlaceDetailsFragment placeDetailsFragment, @RecentlyNonNull Exception exc) {
        ProgressBar progressBar = placeDetailsFragment.zzq;
        if (progressBar == null) {
            Intrinsics.S("loadingProgressBar");
            throw null;
        }
        progressBar.setVisibility(8);
        View view = placeDetailsFragment.zzb;
        if (view == null) {
            Intrinsics.S("collageLayout");
            throw null;
        }
        view.setVisibility(8);
        TextView textView = placeDetailsFragment.zzr;
        if (textView == null) {
            Intrinsics.S("loadingFailedMessage");
            throw null;
        }
        textView.setVisibility(0);
        PlaceLoadListener placeLoadListener = placeDetailsFragment.zzF;
        if (placeLoadListener != null) {
            placeLoadListener.onFailure(exc);
        }
        com.google.android.libraries.places.widget.internal.placedetails.zzo zzoVar = placeDetailsFragment.zzC;
        if (zzoVar == null) {
            Intrinsics.S("analyticsReporter");
            throw null;
        }
        Context contextRequireContext = placeDetailsFragment.requireContext();
        Intrinsics.o(contextRequireContext, "requireContext(...)");
        zzoVar.zzd(contextRequireContext);
    }

    public static final /* synthetic */ void zze(@RecentlyNonNull PlaceDetailsFragment placeDetailsFragment, @RecentlyNonNull ImageView imageView) {
        ImageView imageView2 = placeDetailsFragment.zzc;
        if (imageView2 == null) {
            Intrinsics.S("image");
            throw null;
        }
        if (Intrinsics.g(imageView, imageView2)) {
            View view = placeDetailsFragment.zzx;
            if (view != null) {
                view.setVisibility(0);
                return;
            } else {
                Intrinsics.S("loadFailureUi");
                throw null;
            }
        }
        ImageView imageView3 = placeDetailsFragment.zzd;
        if (imageView3 == null) {
            Intrinsics.S("image2");
            throw null;
        }
        if (Intrinsics.g(imageView, imageView3)) {
            View view2 = placeDetailsFragment.zzy;
            if (view2 != null) {
                view2.setVisibility(8);
                return;
            } else {
                Intrinsics.S("image2CardView");
                throw null;
            }
        }
        ImageView imageView4 = placeDetailsFragment.zze;
        if (imageView4 == null) {
            Intrinsics.S("image3");
            throw null;
        }
        if (Intrinsics.g(imageView, imageView4)) {
            View view3 = placeDetailsFragment.zzz;
            if (view3 != null) {
                view3.setVisibility(8);
            } else {
                Intrinsics.S("image3CardView");
                throw null;
            }
        }
    }

    static /* synthetic */ void zzf(PlaceDetailsFragment placeDetailsFragment, View view) {
        ImageView imageView = placeDetailsFragment.zzc;
        if (imageView == null) {
            Intrinsics.S("image");
            throw null;
        }
        if (Intrinsics.g(view, imageView)) {
            placeDetailsFragment.zzw(0);
            return;
        }
        ImageView imageView2 = placeDetailsFragment.zzd;
        if (imageView2 == null) {
            Intrinsics.S("image2");
            throw null;
        }
        if (Intrinsics.g(view, imageView2)) {
            placeDetailsFragment.zzw(1);
            return;
        }
        ImageView imageView3 = placeDetailsFragment.zze;
        if (imageView3 == null) {
            Intrinsics.S("image3");
            throw null;
        }
        if (Intrinsics.g(view, imageView3)) {
            placeDetailsFragment.zzw(2);
        }
    }

    static /* synthetic */ Unit zzh(PlaceDetailsFragment placeDetailsFragment, Unit unit) {
        placeDetailsFragment.zzC();
        return Unit.f107790a;
    }

    static /* synthetic */ Unit zzi(PlaceDetailsFragment placeDetailsFragment, zzbq zzbqVar) {
        List photoMetadatas;
        zzbj zzbjVar = placeDetailsFragment.zzE;
        if (zzbjVar == null) {
            Intrinsics.S("viewModel");
            throw null;
        }
        Place place = (Place) zzbjVar.zza().f();
        int size = (place == null || (photoMetadatas = place.getPhotoMetadatas()) == null) ? 0 : photoMetadatas.size();
        if (size == 0) {
            View view = placeDetailsFragment.zzw;
            if (view == null) {
                Intrinsics.S("numberOfPhotosChip");
                throw null;
            }
            view.setVisibility(8);
        } else {
            TextView textView = placeDetailsFragment.zzv;
            if (textView == null) {
                Intrinsics.S("numberOfPhotosChipLabel");
                throw null;
            }
            textView.setText(placeDetailsFragment.getResources().getQuantityString(R.plurals.place_details_photo_count, size, Integer.valueOf(size)));
            View view2 = placeDetailsFragment.zzw;
            if (view2 == null) {
                Intrinsics.S("numberOfPhotosChip");
                throw null;
            }
            view2.setVisibility(0);
        }
        Intrinsics.m(zzbqVar);
        ImageView imageView = placeDetailsFragment.zzc;
        if (imageView == null) {
            Intrinsics.S("image");
            throw null;
        }
        View view3 = placeDetailsFragment.zzb;
        if (view3 == null) {
            Intrinsics.S("collageLayout");
            throw null;
        }
        if (imageView == null) {
            Intrinsics.S("image");
            throw null;
        }
        Object parent = imageView.getParent();
        Intrinsics.n(parent, "null cannot be cast to non-null type android.view.View");
        placeDetailsFragment.zzA(zzbqVar, imageView, view3, (View) parent);
        return Unit.f107790a;
    }

    static /* synthetic */ Unit zzj(PlaceDetailsFragment placeDetailsFragment, zzbq zzbqVar) {
        Intrinsics.m(zzbqVar);
        ImageView imageView = placeDetailsFragment.zzd;
        if (imageView == null) {
            Intrinsics.S("image2");
            throw null;
        }
        View view = placeDetailsFragment.zzy;
        if (view != null) {
            placeDetailsFragment.zzA(zzbqVar, imageView, view);
            return Unit.f107790a;
        }
        Intrinsics.S("image2CardView");
        throw null;
    }

    static /* synthetic */ Unit zzk(PlaceDetailsFragment placeDetailsFragment, zzbq zzbqVar) {
        Intrinsics.m(zzbqVar);
        ImageView imageView = placeDetailsFragment.zze;
        if (imageView == null) {
            Intrinsics.S("image3");
            throw null;
        }
        View view = placeDetailsFragment.zzz;
        if (view != null) {
            placeDetailsFragment.zzA(zzbqVar, imageView, view);
            return Unit.f107790a;
        }
        Intrinsics.S("image3CardView");
        throw null;
    }

    static /* synthetic */ void zzl(final PlaceDetailsFragment placeDetailsFragment, View view) {
        Intrinsics.m(view);
        PopupMenu popupMenu = new PopupMenu(new ContextThemeWrapper(placeDetailsFragment.requireContext(), placeDetailsFragment.zzr()), view);
        popupMenu.getMenuInflater().inflate(R.menu.gen_ai_options_menu, popupMenu.getMenu());
        popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() { // from class: com.google.android.libraries.places.widget.zzz
            @Override // android.widget.PopupMenu.OnMenuItemClickListener
            public final /* synthetic */ boolean onMenuItemClick(MenuItem menuItem) {
                return PlaceDetailsFragment.zzm(this.zza, menuItem);
            }
        });
        popupMenu.show();
    }

    static /* synthetic */ boolean zzm(PlaceDetailsFragment placeDetailsFragment, MenuItem menuItem) {
        GenerativeSummary generativeSummary;
        Uri flagContentUri;
        int itemId = menuItem.getItemId();
        if (itemId == R.id.about_ai_summary) {
            placeDetailsFragment.zzs(zzJ);
            return true;
        }
        if (itemId != R.id.report_gen_ai_summary) {
            return false;
        }
        zzbj zzbjVar = placeDetailsFragment.zzE;
        if (zzbjVar == null) {
            Intrinsics.S("viewModel");
            throw null;
        }
        Place place = (Place) zzbjVar.zza().f();
        if (place != null && (generativeSummary = place.getGenerativeSummary()) != null && (flagContentUri = generativeSummary.getFlagContentUri()) != null) {
            placeDetailsFragment.zzs(flagContentUri);
        }
        return true;
    }

    static /* synthetic */ void zzo(PlaceDetailsFragment placeDetailsFragment, zzbq zzbqVar, ImageView imageView, View[] viewArr) {
        List list = placeDetailsFragment.zzB;
        if (list == null) {
            Intrinsics.S("content");
            throw null;
        }
        if (list.contains(Content.MEDIA)) {
            if (zzbqVar instanceof zzbm) {
                placeDetailsFragment.zzB(imageView, true);
                for (View view : viewArr) {
                    view.setVisibility(0);
                }
                k.f(p0.a(placeDetailsFragment), null, null, new zzaj(placeDetailsFragment, zzbqVar, imageView, null), 3, null);
                return;
            }
            if (zzbqVar instanceof zzbn) {
                for (View view2 : viewArr) {
                    view2.setVisibility(0);
                }
                imageView.setImageDrawable(placeDetailsFragment.getResources().getDrawable(R.drawable.place_details_image_loading_background, new ContextThemeWrapper(placeDetailsFragment.requireContext(), placeDetailsFragment.zzr()).getTheme()));
                return;
            }
            if (zzbqVar instanceof zzbo) {
                for (View view3 : viewArr) {
                    view3.setVisibility(8);
                }
                return;
            }
            if (!(zzbqVar instanceof zzbp) && !(zzbqVar instanceof zzbl)) {
                throw new NoWhenBranchMatchedException();
            }
            Orientation orientation = placeDetailsFragment.zzA;
            if (orientation == null) {
                Intrinsics.S("orientation");
                throw null;
            }
            imageView.setImageDrawable(placeDetailsFragment.getResources().getDrawable(orientation == Orientation.HORIZONTAL ? R.drawable.place_details_placeholder_horizontal : R.drawable.place_details_placeholder_vertical, placeDetailsFragment.requireContext().getTheme()));
            placeDetailsFragment.zzB(imageView, false);
        }
    }

    static /* synthetic */ void zzp(PlaceDetailsFragment placeDetailsFragment, TabLayout.i tab, int i10) {
        Intrinsics.p(tab, "tab");
        zzck zzckVar = placeDetailsFragment.zzp;
        String string = null;
        if (zzckVar == null) {
            Intrinsics.S("pagerAdapter");
            throw null;
        }
        int itemViewType = zzckVar.getItemViewType(i10);
        if (itemViewType == 1) {
            string = placeDetailsFragment.getString(R.string.place_details_overview_tab_name);
        } else if (itemViewType == 2) {
            string = placeDetailsFragment.getString(R.string.place_details_reviews_tab_name);
        } else if (itemViewType == 3) {
            string = placeDetailsFragment.getString(R.string.place_details_about_tab_name);
        }
        tab.D(string);
    }

    static /* synthetic */ void zzq(View view, PlaceDetailsFragment placeDetailsFragment) {
        view.measure(View.MeasureSpec.makeMeasureSpec(view.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        ViewPager2 viewPager2 = placeDetailsFragment.zzo;
        if (viewPager2 == null) {
            Intrinsics.S("viewPager");
            throw null;
        }
        if (viewPager2.getLayoutParams().height != view.getMeasuredHeight()) {
            ViewPager2 viewPager22 = placeDetailsFragment.zzo;
            if (viewPager22 == null) {
                Intrinsics.S("viewPager");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams = viewPager22.getLayoutParams();
            layoutParams.height = view.getMeasuredHeight();
            ViewPager2 viewPager23 = placeDetailsFragment.zzo;
            if (viewPager23 != null) {
                viewPager23.setLayoutParams(layoutParams);
            } else {
                Intrinsics.S("viewPager");
                throw null;
            }
        }
    }

    private final int zzr() {
        return ((Number) this.zzG.a(this, zza[0])).intValue();
    }

    private final void zzs(Uri uri) {
        try {
            requireActivity().startActivity(new Intent("android.intent.action.VIEW", uri));
        } catch (ActivityNotFoundException unused) {
            Context contextRequireContext = requireContext();
            Intrinsics.o(contextRequireContext, "requireContext(...)");
            new zzph(contextRequireContext, zzr()).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzt() {
        Integer userRatingCount;
        this.zzH = true;
        List listU = CollectionsKt.U(zzpe.zzd);
        List list = this.zzB;
        if (list == null) {
            Intrinsics.S("content");
            throw null;
        }
        if (list.contains(Content.REVIEWS)) {
            zzbj zzbjVar = this.zzE;
            if (zzbjVar == null) {
                Intrinsics.S("viewModel");
                throw null;
            }
            Place place = (Place) zzbjVar.zza().f();
            List reviews = place != null ? place.getReviews() : null;
            if (reviews != null && !reviews.isEmpty()) {
                ArrayList arrayList = (ArrayList) listU;
                arrayList.add(zzpe.zza);
                arrayList.add(zzpe.zzc);
            }
        } else {
            List list2 = this.zzB;
            if (list2 == null) {
                Intrinsics.S("content");
                throw null;
            }
            if (list2.contains(Content.RATING)) {
                zzbj zzbjVar2 = this.zzE;
                if (zzbjVar2 == null) {
                    Intrinsics.S("viewModel");
                    throw null;
                }
                Place place2 = (Place) zzbjVar2.zza().f();
                if ((place2 != null ? place2.getRating() : null) != null) {
                    zzbj zzbjVar3 = this.zzE;
                    if (zzbjVar3 == null) {
                        Intrinsics.S("viewModel");
                        throw null;
                    }
                    Place place3 = (Place) zzbjVar3.zza().f();
                    if ((place3 != null ? place3.getUserRatingCount() : null) != null) {
                        zzbj zzbjVar4 = this.zzE;
                        if (zzbjVar4 == null) {
                            Intrinsics.S("viewModel");
                            throw null;
                        }
                        Place place4 = (Place) zzbjVar4.zza().f();
                        if (place4 == null || (userRatingCount = place4.getUserRatingCount()) == null || userRatingCount.intValue() != 0) {
                            ((ArrayList) listU).add(zzpe.zza);
                        }
                    }
                }
            }
        }
        Context contextRequireContext = requireContext();
        Intrinsics.o(contextRequireContext, "requireContext(...)");
        zzpf zzpfVar = new zzpf(contextRequireContext, zzr(), listU);
        zzpfVar.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.google.android.libraries.places.widget.zzaa
            @Override // android.content.DialogInterface.OnDismissListener
            public final /* synthetic */ void onDismiss(DialogInterface dialogInterface) {
                this.zza.zzH = false;
            }
        });
        zzpfVar.show();
    }

    private final zzbd zzu() {
        List list = this.zzB;
        if (list == null) {
            Intrinsics.S("content");
            throw null;
        }
        boolean zContains = list.contains(Content.MEDIA);
        List list2 = this.zzD;
        if (list2 == null) {
            Intrinsics.S("fieldsToLoad");
            throw null;
        }
        Context contextRequireContext = requireContext();
        Intrinsics.o(contextRequireContext, "requireContext(...)");
        return zzbc.zza(zContains, list2, contextRequireContext);
    }

    private final void zzv() {
        zzy();
        ProgressBar progressBar = this.zzq;
        if (progressBar == null) {
            Intrinsics.S("loadingProgressBar");
            throw null;
        }
        progressBar.setVisibility(0);
        List list = this.zzB;
        if (list == null) {
            Intrinsics.S("content");
            throw null;
        }
        if (list.contains(Content.MEDIA)) {
            View view = this.zzb;
            if (view != null) {
                view.setVisibility(0);
            } else {
                Intrinsics.S("collageLayout");
                throw null;
            }
        }
    }

    private final void zzw(int i10) {
        zzbj zzbjVar = this.zzE;
        if (zzbjVar == null) {
            Intrinsics.S("viewModel");
            throw null;
        }
        ArrayList arrayListZzj = zzbjVar.zzj();
        if (arrayListZzj.isEmpty()) {
            return;
        }
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        PlacesLightboxActivity.Companion companion = PlacesLightboxActivity.Companion;
        Context contextRequireContext = requireContext();
        Intrinsics.o(contextRequireContext, "requireContext(...)");
        com.google.android.libraries.places.widget.internal.photoviewer.zzo zzoVar = new com.google.android.libraries.places.widget.internal.photoviewer.zzo(arrayListZzj);
        int iZzr = zzr();
        com.google.android.libraries.places.widget.internal.placedetails.zzo zzoVar2 = this.zzC;
        if (zzoVar2 == null) {
            Intrinsics.S("analyticsReporter");
            throw null;
        }
        Intent intent = new Intent(contextRequireContext, (Class<?>) PlacesLightboxActivity.class);
        intent.putExtra("extra-photo-page-data-list", zzoVar);
        intent.putExtra("extra-start-index", i10);
        intent.putExtra("extra-theme-res-id", iZzr);
        intent.putExtra("extra-analytics-reporter", zzoVar2);
        fragmentActivityRequireActivity.startActivity(intent);
        com.google.android.libraries.places.widget.internal.placedetails.zzo zzoVar3 = this.zzC;
        if (zzoVar3 == null) {
            Intrinsics.S("analyticsReporter");
            throw null;
        }
        Context contextRequireContext2 = requireContext();
        Intrinsics.o(contextRequireContext2, "requireContext(...)");
        zzoVar3.zzg(contextRequireContext2);
    }

    private final boolean zzx() {
        GenerativeSummary generativeSummary;
        zzbj zzbjVar = this.zzE;
        if (zzbjVar == null) {
            Intrinsics.S("viewModel");
            throw null;
        }
        Place place = (Place) zzbjVar.zza().f();
        if (place == null || (generativeSummary = place.getGenerativeSummary()) == null) {
            return false;
        }
        String overview = generativeSummary.getOverview();
        String disclosureText = generativeSummary.getDisclosureText();
        if (overview == null || StringsKt.O3(overview) || disclosureText == null || StringsKt.O3(disclosureText)) {
            return false;
        }
        TextView textView = this.zzi;
        if (textView == null) {
            Intrinsics.S("genAiSummary");
            throw null;
        }
        List list = this.zzB;
        if (list == null) {
            Intrinsics.S("content");
            throw null;
        }
        Content content = Content.GENERATIVE_SUMMARY;
        zzz(textView, overview, list.contains(content));
        TextView textView2 = this.zzj;
        if (textView2 == null) {
            Intrinsics.S("genAiDisclosure");
            throw null;
        }
        List list2 = this.zzB;
        if (list2 != null) {
            zzz(textView2, disclosureText, list2.contains(content));
            return true;
        }
        Intrinsics.S("content");
        throw null;
    }

    private final void zzy() {
        TextView textView = this.zzf;
        if (textView == null) {
            Intrinsics.S("displayName");
            throw null;
        }
        textView.setVisibility(8);
        com.google.android.libraries.places.widget.internal.placedetails.zzad zzadVar = this.zzs;
        if (zzadVar == null) {
            Intrinsics.S("metadataViewController");
            throw null;
        }
        zzadVar.zzc();
        TextView textView2 = this.zzg;
        if (textView2 == null) {
            Intrinsics.S("summary");
            throw null;
        }
        textView2.setVisibility(8);
        View view = this.zzl;
        if (view == null) {
            Intrinsics.S("summaryAndTabsDivider");
            throw null;
        }
        view.setVisibility(8);
        TabLayout tabLayout = this.zzm;
        if (tabLayout == null) {
            Intrinsics.S("tabLayout");
            throw null;
        }
        tabLayout.setVisibility(8);
        View view2 = this.zzn;
        if (view2 == null) {
            Intrinsics.S("tabsAndTabContentDivider");
            throw null;
        }
        view2.setVisibility(8);
        ViewPager2 viewPager2 = this.zzo;
        if (viewPager2 == null) {
            Intrinsics.S("viewPager");
            throw null;
        }
        viewPager2.setVisibility(8);
        ProgressBar progressBar = this.zzq;
        if (progressBar == null) {
            Intrinsics.S("loadingProgressBar");
            throw null;
        }
        progressBar.setVisibility(8);
        TextView textView3 = this.zzr;
        if (textView3 != null) {
            textView3.setVisibility(8);
        } else {
            Intrinsics.S("loadingFailedMessage");
            throw null;
        }
    }

    private final void zzz(View view, CharSequence charSequence, boolean z10) {
        if (!z10 || charSequence == null || StringsKt.O3(charSequence)) {
            view.setVisibility(8);
            return;
        }
        if (view instanceof TextView) {
            ((TextView) view).setText(charSequence);
        }
        view.setVisibility(0);
    }

    public final void loadWithCoordinates(@RecentlyNonNull LatLng coordinates) {
        Intrinsics.p(coordinates, "coordinates");
        zzv();
        zzbj zzbjVar = this.zzE;
        if (zzbjVar != null) {
            zzbjVar.zzg(coordinates, zzu());
        } else {
            Intrinsics.S("viewModel");
            throw null;
        }
    }

    public final void loadWithPlaceId(@RecentlyNonNull String placeId) {
        Intrinsics.p(placeId, "placeId");
        zzv();
        zzbj zzbjVar = this.zzE;
        if (zzbjVar != null) {
            zzbjVar.zzf(placeId, zzu());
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
        this.zzE = (zzbj) new k2(this, com.google.android.libraries.places.widget.internal.placedetails.zzau.zza(application)).c(zzbj.class);
    }

    @Override // androidx.fragment.app.Fragment
    @l
    public final View onCreateView(@RecentlyNonNull LayoutInflater inflater, @m ViewGroup viewGroup, @m Bundle bundle) {
        Intrinsics.p(inflater, "inflater");
        Bundle bundleRequireArguments = requireArguments();
        Intrinsics.o(bundleRequireArguments, "requireArguments(...)");
        this.zzB = ((zzr) zzoq.zza(bundleRequireArguments, "arg-content", zzr.class)).zza();
        zzbk zzbkVar = new zzbk();
        zzbkVar.zzn();
        List list = this.zzB;
        if (list == null) {
            Intrinsics.S("content");
            throw null;
        }
        if (list.contains(Content.MEDIA)) {
            zzbkVar.zza();
        }
        List list2 = this.zzB;
        if (list2 == null) {
            Intrinsics.S("content");
            throw null;
        }
        if (list2.contains(Content.ADDRESS)) {
            zzbkVar.zzb();
        }
        List list3 = this.zzB;
        if (list3 == null) {
            Intrinsics.S("content");
            throw null;
        }
        if (list3.contains(Content.RATING)) {
            zzbkVar.zzc();
        }
        List list4 = this.zzB;
        if (list4 == null) {
            Intrinsics.S("content");
            throw null;
        }
        if (list4.contains(Content.PRICE)) {
            zzbkVar.zzd();
        }
        List list5 = this.zzB;
        if (list5 == null) {
            Intrinsics.S("content");
            throw null;
        }
        if (list5.contains(Content.TYPE)) {
            zzbkVar.zze();
        }
        List list6 = this.zzB;
        if (list6 == null) {
            Intrinsics.S("content");
            throw null;
        }
        if (list6.contains(Content.ACCESSIBLE_ENTRANCE_ICON)) {
            zzbkVar.zzf();
        }
        List list7 = this.zzB;
        if (list7 == null) {
            Intrinsics.S("content");
            throw null;
        }
        if (list7.contains(Content.OPEN_NOW_STATUS)) {
            zzbkVar.zzg();
        }
        List list8 = this.zzB;
        if (list8 == null) {
            Intrinsics.S("content");
            throw null;
        }
        if (list8.contains(Content.SUMMARY)) {
            zzbkVar.zzh();
        }
        List list9 = this.zzB;
        if (list9 == null) {
            Intrinsics.S("content");
            throw null;
        }
        if (list9.contains(Content.OPENING_HOURS)) {
            zzbkVar.zzg();
        }
        List list10 = this.zzB;
        if (list10 == null) {
            Intrinsics.S("content");
            throw null;
        }
        if (list10.contains(Content.WEBSITE)) {
            zzbkVar.zzi();
        }
        List list11 = this.zzB;
        if (list11 == null) {
            Intrinsics.S("content");
            throw null;
        }
        if (list11.contains(Content.PHONE_NUMBER)) {
            zzbkVar.zzj();
        }
        List list12 = this.zzB;
        if (list12 == null) {
            Intrinsics.S("content");
            throw null;
        }
        if (list12.contains(Content.TYPE_SPECIFIC_HIGHLIGHTS)) {
            zzbkVar.zzk();
        }
        List list13 = this.zzB;
        if (list13 == null) {
            Intrinsics.S("content");
            throw null;
        }
        if (list13.contains(Content.REVIEWS)) {
            zzbkVar.zzl();
        }
        List list14 = this.zzB;
        if (list14 == null) {
            Intrinsics.S("content");
            throw null;
        }
        if (list14.contains(Content.PLUS_CODE)) {
            zzbkVar.zzm();
        }
        List list15 = this.zzB;
        if (list15 == null) {
            Intrinsics.S("content");
            throw null;
        }
        if (list15.contains(Content.FEATURES)) {
            zzbkVar.zzo();
        }
        List list16 = this.zzB;
        if (list16 == null) {
            Intrinsics.S("content");
            throw null;
        }
        if (list16.contains(Content.GENERATIVE_SUMMARY)) {
            zzbkVar.zzp();
        }
        this.zzD = zzbkVar.zzq();
        Bundle bundleRequireArguments2 = requireArguments();
        Intrinsics.o(bundleRequireArguments2, "requireArguments(...)");
        this.zzA = (Orientation) zzoq.zza(bundleRequireArguments2, "arg-orientation", Orientation.class);
        this.zzG.b(this, zza[0], Integer.valueOf(requireArguments().getInt("arg-theme-res-id")));
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(getContext(), zzr());
        if (this.zzA == null) {
            Intrinsics.S("orientation");
            throw null;
        }
        Orientation orientation = Orientation.HORIZONTAL;
        View viewInflate = inflater.cloneInContext(contextThemeWrapper).inflate(R.layout.place_details_vertical_fragment, viewGroup, false);
        Intrinsics.m(viewInflate);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(@RecentlyNonNull Bundle outState) {
        Intrinsics.p(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putBoolean("arg-show-legal-disclosures", this.zzH);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(@RecentlyNonNull View view, @m Bundle bundle) {
        zzamc zzamcVar;
        Intrinsics.p(view, "view");
        super.onViewCreated(view, bundle);
        if (bundle != null) {
            boolean z10 = bundle.getBoolean("arg-show-legal-disclosures");
            this.zzH = z10;
            if (z10) {
                zzt();
            }
        }
        this.zzb = view.findViewById(R.id.place_collage_card);
        this.zzc = (ImageView) view.findViewById(R.id.place_image);
        this.zzd = (ImageView) view.findViewById(R.id.place_image2);
        this.zze = (ImageView) view.findViewById(R.id.place_image3);
        this.zzf = (TextView) view.findViewById(R.id.place_name);
        this.zzg = (TextView) view.findViewById(R.id.place_summary);
        this.zzh = view.findViewById(R.id.gen_ai_summary_container);
        this.zzi = (TextView) view.findViewById(R.id.gen_ai_summary);
        this.zzj = (TextView) view.findViewById(R.id.gen_ai_disclosure);
        this.zzk = (ImageButton) view.findViewById(R.id.gen_ai_options_button);
        this.zzl = view.findViewById(R.id.summary_and_tabs_divider);
        this.zzo = (ViewPager2) view.findViewById(R.id.tabs_view_pager);
        this.zzn = view.findViewById(R.id.tabs_and_tab_content_divider);
        TabLayout tabLayout = (TabLayout) view.findViewById(R.id.tab_layout);
        this.zzm = tabLayout;
        if (tabLayout == null) {
            Intrinsics.S("tabLayout");
            throw null;
        }
        tabLayout.w0(0);
        this.zzq = (ProgressBar) view.findViewById(R.id.loading_indicator);
        this.zzr = (TextView) view.findViewById(R.id.loading_failed_message);
        this.zzt = (ImageView) view.findViewById(R.id.google_maps_attribution);
        this.zzu = (ImageView) view.findViewById(R.id.legal_disclosures_icon);
        this.zzv = (TextView) view.findViewById(R.id.place_image_card_number_of_photos_text);
        this.zzw = view.findViewById(R.id.place_image_card_number_of_photos);
        this.zzx = view.findViewById(R.id.place_collage_error);
        this.zzy = view.findViewById(R.id.place_image_card2);
        this.zzz = view.findViewById(R.id.place_image_card3);
        Context contextRequireContext = requireContext();
        Intrinsics.o(contextRequireContext, "requireContext(...)");
        int iZzr = zzr();
        zzbj zzbjVar = this.zzE;
        if (zzbjVar == null) {
            Intrinsics.S("viewModel");
            throw null;
        }
        zzpp zzppVarZze = zzbjVar.zze();
        this.zzs = new com.google.android.libraries.places.widget.internal.placedetails.zzad(view, contextRequireContext, iZzr, zzppVarZze != null ? zzppVarZze.zzb() : null, com.google.android.libraries.places.widget.internal.placedetails.zzab.zzb);
        zzy();
        zzop zzopVar = zzop.zza;
        Context contextRequireContext2 = requireContext();
        Intrinsics.o(contextRequireContext2, "requireContext(...)");
        int iZza = zzoo.zza(contextRequireContext2, zzr());
        ImageView imageView = this.zzt;
        if (imageView == null) {
            Intrinsics.S("attributionImage");
            throw null;
        }
        imageView.setColorFilter(iZza);
        ImageView imageView2 = this.zzu;
        if (imageView2 == null) {
            Intrinsics.S("legalDisclosuresIcon");
            throw null;
        }
        imageView2.setColorFilter(iZza);
        ImageView imageView3 = this.zzu;
        if (imageView3 == null) {
            Intrinsics.S("legalDisclosuresIcon");
            throw null;
        }
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.libraries.places.widget.zzs
            @Override // android.view.View.OnClickListener
            public final /* synthetic */ void onClick(View view2) {
                this.zza.zzt();
            }
        });
        zzbj zzbjVar2 = this.zzE;
        if (zzbjVar2 == null) {
            Intrinsics.S("viewModel");
            throw null;
        }
        zzbjVar2.zza().k(getViewLifecycleOwner(), new zzag(new zzae(this)));
        zzbj zzbjVar3 = this.zzE;
        if (zzbjVar3 == null) {
            Intrinsics.S("viewModel");
            throw null;
        }
        zzbjVar3.zzb().k(getViewLifecycleOwner(), new zzag(new zzaf(this)));
        zzbj zzbjVar4 = this.zzE;
        if (zzbjVar4 == null) {
            Intrinsics.S("viewModel");
            throw null;
        }
        zzbjVar4.zzd().k(getViewLifecycleOwner(), new zzag(new Function1() { // from class: com.google.android.libraries.places.widget.zzu
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return PlaceDetailsFragment.zzh(this.zza, (Unit) obj);
            }
        }));
        zzbj zzbjVar5 = this.zzE;
        if (zzbjVar5 == null) {
            Intrinsics.S("viewModel");
            throw null;
        }
        ((v0) zzbjVar5.zzc().get(0)).k(getViewLifecycleOwner(), new zzag(new Function1() { // from class: com.google.android.libraries.places.widget.zzv
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return PlaceDetailsFragment.zzi(this.zza, (zzbq) obj);
            }
        }));
        zzbj zzbjVar6 = this.zzE;
        if (zzbjVar6 == null) {
            Intrinsics.S("viewModel");
            throw null;
        }
        ((v0) zzbjVar6.zzc().get(1)).k(getViewLifecycleOwner(), new zzag(new Function1() { // from class: com.google.android.libraries.places.widget.zzw
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return PlaceDetailsFragment.zzj(this.zza, (zzbq) obj);
            }
        }));
        zzbj zzbjVar7 = this.zzE;
        if (zzbjVar7 == null) {
            Intrinsics.S("viewModel");
            throw null;
        }
        ((v0) zzbjVar7.zzc().get(2)).k(getViewLifecycleOwner(), new zzag(new Function1() { // from class: com.google.android.libraries.places.widget.zzx
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return PlaceDetailsFragment.zzk(this.zza, (zzbq) obj);
            }
        }));
        zzamh zzamhVar = zzamh.VARIANT_FULL;
        Orientation orientation = this.zzA;
        if (orientation == null) {
            Intrinsics.S("orientation");
            throw null;
        }
        zzamf zzamfVar = orientation == Orientation.VERTICAL ? zzamf.ORIENTATION_VERTICAL : zzamf.ORIENTATION_HORIZONTAL;
        List list = this.zzB;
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
                case 7:
                    zzamcVar = zzamc.SUMMARY;
                    break;
                case 8:
                    zzamcVar = zzamc.OPENING_HOURS;
                    break;
                case 9:
                    zzamcVar = zzamc.WEBSITE;
                    break;
                case 10:
                    zzamcVar = zzamc.PHONE_NUMBER;
                    break;
                case 11:
                    zzamcVar = zzamc.TYPE_SPECIFIC_HIGHLIGHTS;
                    break;
                case 12:
                    zzamcVar = zzamc.REVIEWS;
                    break;
                case 13:
                    zzamcVar = zzamc.PLUS_CODE;
                    break;
                case 14:
                    zzamcVar = zzamc.FEATURES;
                    break;
                case 15:
                    zzamcVar = zzamc.GENERATIVE_SUMMARY;
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            arrayList.add(zzamcVar);
        }
        com.google.android.libraries.places.widget.internal.placedetails.zzo zzoVar = new com.google.android.libraries.places.widget.internal.placedetails.zzo(zzamhVar, zzamfVar, arrayList, zzr());
        this.zzC = zzoVar;
        zzbj zzbjVar8 = this.zzE;
        if (zzbjVar8 == null) {
            Intrinsics.S("viewModel");
            throw null;
        }
        zzoVar.zza(zzbjVar8.zzi());
        com.google.android.libraries.places.widget.internal.placedetails.zzo zzoVar2 = this.zzC;
        if (zzoVar2 == null) {
            Intrinsics.S("analyticsReporter");
            throw null;
        }
        Context contextRequireContext3 = requireContext();
        Intrinsics.o(contextRequireContext3, "requireContext(...)");
        zzoVar2.zzb(contextRequireContext3);
        ImageButton imageButton = this.zzk;
        if (imageButton == null) {
            Intrinsics.S("genAiMenu");
            throw null;
        }
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.libraries.places.widget.zzy
            @Override // android.view.View.OnClickListener
            public final /* synthetic */ void onClick(View view2) {
                PlaceDetailsFragment.zzl(this.zza, view2);
            }
        });
    }

    public final void setPlaceLoadListener(@RecentlyNonNull PlaceLoadListener listener) {
        Intrinsics.p(listener, "listener");
        this.zzF = listener;
    }

    @JvmStatic
    @JvmOverloads
    @l
    public static final PlaceDetailsFragment newInstance(@RecentlyNonNull List<? extends Content> list, @RecentlyNonNull Orientation orientation) {
        return Companion.newInstance(list, orientation);
    }

    @JvmStatic
    @JvmOverloads
    @l
    public static final PlaceDetailsFragment newInstance(@RecentlyNonNull List<? extends Content> list, @RecentlyNonNull Orientation orientation, @h1 int i10) {
        return Companion.newInstance(list, orientation, i10);
    }
}