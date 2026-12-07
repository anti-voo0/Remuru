package com.google.android.libraries.places.widget.internal.photoviewer;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.TextView;
import androidx.activity.j0;
import androidx.annotation.RecentlyNonNull;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.compose.f;
import androidx.core.graphics.m;
import androidx.core.view.d1;
import androidx.core.view.o3;
import androidx.core.view.y1;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.bumptech.glide.b;
import com.bumptech.glide.j;
import com.google.android.libraries.places.R;
import com.google.android.libraries.places.internal.zzoq;
import com.google.android.libraries.places.internal.zzph;
import com.google.android.libraries.places.widget.internal.photoviewer.PlacesLightboxActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.Delegates;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import qd.l;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 H2\u00020\u00012\u00020\u0002:\u0003IJHB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u000b\u0010\tJ\u000f\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0004J\u0017\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001a\u0010\u0014J\u0017\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001b\u0010\u0014J\u0017\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001c\u0010\u0014J\u001f\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u0011H\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010\"\u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\"\u0010!J\u0017\u0010#\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0011H\u0002¢\u0006\u0004\b#\u0010\u0014J\u0017\u0010%\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u001fH\u0002¢\u0006\u0004\b%\u0010&J%\u0010+\u001a\u00020\u00072\f\u0010)\u001a\b\u0012\u0004\u0012\u00020(0'2\u0006\u0010*\u001a\u00020\u001fH\u0002¢\u0006\u0004\b+\u0010,R\u0016\u0010.\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00101\u001a\u0002008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00104\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00105R\u001c\u00106\u001a\b\u0012\u0004\u0012\u00020(0'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u00109\u001a\u0002088\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010;\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010=\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010<R+\u0010D\u001a\u00020\u001f2\u0006\u0010>\u001a\u00020\u001f8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010&R\u0016\u0010F\u001a\u00020E8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bF\u0010G¨\u0006K"}, d2 = {"Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "Lcom/google/android/libraries/places/widget/internal/photoviewer/PhotoViewerFragment$PhotoNavigationListener;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "onGoToPreviousImage", "onGoToNextImage", "onDestroy", "finish", "openUserProfile", "Landroid/view/View;", "anchorView", "showPopupMenu", "(Landroid/view/View;)V", "", "uri", "openUriInBrowser", "(Ljava/lang/String;)V", "view", "adjustBottomMarginForEdgeToEdge", "adjustStartMargin", "adjustEndMargin", "Landroidx/core/graphics/m;", "insets", "", "getStartInset", "(Landroidx/core/graphics/m;Landroid/view/View;)I", "getEndInset", "adjustIndicatorMargins", "selectedItem", "updateUI", "(I)V", "", "Lcom/google/android/libraries/places/widget/internal/photoviewer/PhotoPageData;", "photoPageDataList", "initialIndex", "hookupThePhotos", "(Ljava/util/List;I)V", "Landroidx/viewpager2/widget/ViewPager2;", "viewPager", "Landroidx/viewpager2/widget/ViewPager2;", "Landroid/widget/ImageView;", "userProfileImageView", "Landroid/widget/ImageView;", "Landroid/widget/TextView;", "userName", "Landroid/widget/TextView;", "pageDataList", "Ljava/util/List;", "Lcom/google/android/libraries/places/widget/internal/placedetails/AnalyticsReporter;", "analyticsReporter", "Lcom/google/android/libraries/places/widget/internal/placedetails/AnalyticsReporter;", "numberOfPhotosShownInGallery", "I", "previousPhotoIndex", "<set-?>", "themeResId$delegate", "Lkotlin/properties/ReadWriteProperty;", "getThemeResId", "()I", "setThemeResId", "themeResId", "Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity$ThemeDimensionHelper;", "themeDimensionHelper", "Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity$ThemeDimensionHelper;", "Companion", "ParcelablePhotoPageDataList", "ThemeDimensionHelper", "java.com.google.android.libraries.places.widget.internal.photoviewer_ui_3p"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlacesLightboxActivity extends AppCompatActivity implements zze {
    private ViewPager2 zzb;
    private ImageView zzc;
    private TextView zzd;
    private List zze;
    private com.google.android.libraries.places.widget.internal.placedetails.zzo zzf;
    private int zzg;
    private int zzh = -1;

    @l
    private final ReadWriteProperty zzi = Delegates.f108397a.a();
    private zzx zzj;
    static final /* synthetic */ KProperty[] zza = {f.a(PlacesLightboxActivity.class, "themeResId", "getThemeResId()I", 0)};

    @l
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00132\b\b\u0001\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity$Companion;", "", "<init>", "()V", "EXTRA_PHOTO_PAGE_DATA_LIST", "", "EXTRA_START_INDEX", "EXTRA_ANALYTICS_REPORTER", "EXTRA_NUMBER_OF_PHOTOS_SHOWN_IN_GALLERY", "EXTRA_THEME_RES_ID", "EXTRA_PREVIOUS_PHOTO_INDEX", "NO_PREVIOUS_PHOTO_INDEX", "", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "index", "pageDataList", "Lcom/google/android/libraries/places/widget/internal/photoviewer/PlacesLightboxActivity$ParcelablePhotoPageDataList;", "theme", "analyticsReporter", "Lcom/google/android/libraries/places/widget/internal/placedetails/AnalyticsReporter;", "java.com.google.android.libraries.places.widget.internal.photoviewer_ui_3p"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
            throw null;
        }

        public /* synthetic */ Companion(@RecentlyNonNull DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static /* synthetic */ void zza(PlacesLightboxActivity placesLightboxActivity, View view) {
        com.google.android.libraries.places.widget.internal.placedetails.zzo zzoVar = placesLightboxActivity.zzf;
        if (zzoVar == null) {
            Intrinsics.S("analyticsReporter");
            throw null;
        }
        zzoVar.zzh(placesLightboxActivity);
        placesLightboxActivity.finish();
    }

    static /* synthetic */ o3 zzd(PlacesLightboxActivity placesLightboxActivity, float f10, View v10, o3 insets) {
        Intrinsics.p(v10, "v");
        Intrinsics.p(insets, "insets");
        m mVarF = insets.f(519);
        Intrinsics.o(mVarF, "getInsets(...)");
        ViewGroup.LayoutParams layoutParams = v10.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMarginStart(zzm(mVarF, v10) + ((int) f10));
        v10.setLayoutParams(marginLayoutParams);
        return insets;
    }

    static /* synthetic */ o3 zze(PlacesLightboxActivity placesLightboxActivity, float f10, View v10, o3 insets) {
        Intrinsics.p(v10, "v");
        Intrinsics.p(insets, "insets");
        m mVarF = insets.f(519);
        Intrinsics.o(mVarF, "getInsets(...)");
        ViewGroup.LayoutParams layoutParams = v10.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMarginEnd(zzl(mVarF, v10) + ((int) f10));
        v10.setLayoutParams(marginLayoutParams);
        return insets;
    }

    static /* synthetic */ o3 zzf(PlacesLightboxActivity placesLightboxActivity, float f10, View v10, o3 insets) {
        Intrinsics.p(v10, "v");
        Intrinsics.p(insets, "insets");
        m mVarF = insets.f(519);
        Intrinsics.o(mVarF, "getInsets(...)");
        ViewGroup.LayoutParams layoutParams = v10.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = mVarF.f43021b;
        int i10 = (int) f10;
        marginLayoutParams.setMarginStart(zzm(mVarF, v10) + i10);
        marginLayoutParams.setMarginEnd(zzl(mVarF, v10) + i10);
        v10.setLayoutParams(marginLayoutParams);
        return insets;
    }

    private final int zzg() {
        return ((Number) this.zzi.a(this, zza[0])).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzh() {
        String strZzf;
        List list = this.zze;
        if (list == null) {
            Intrinsics.S("pageDataList");
            throw null;
        }
        ViewPager2 viewPager2 = this.zzb;
        if (viewPager2 == null) {
            Intrinsics.S("viewPager");
            throw null;
        }
        zzd zzdVar = (zzd) CollectionsKt.b3(list, viewPager2.h());
        if (zzdVar == null || (strZzf = zzdVar.zzf()) == null) {
            return;
        }
        zzi(strZzf);
    }

    private final void zzi(String str) {
        try {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        } catch (ActivityNotFoundException unused) {
            new zzph(this, zzg()).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzj(int i10) {
        List list = this.zze;
        if (list == null) {
            Intrinsics.S("pageDataList");
            throw null;
        }
        zzd zzdVar = (zzd) CollectionsKt.b3(list, i10);
        if (zzdVar != null) {
            TextView textView = this.zzd;
            if (textView == null) {
                Intrinsics.S("userName");
                throw null;
            }
            textView.setText(zzdVar.zzd());
            j jVar = (j) b.G(this).load(zzdVar.zze()).m();
            ImageView imageView = this.zzc;
            if (imageView != null) {
                jVar.n1(imageView);
            } else {
                Intrinsics.S("userProfileImageView");
                throw null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean zzk(PlacesLightboxActivity placesLightboxActivity, MenuItem menuItem) {
        String strZzc;
        Intrinsics.p(menuItem, "menuItem");
        if (menuItem.getItemId() != R.id.report_a_photo) {
            return false;
        }
        List list = placesLightboxActivity.zze;
        if (list == null) {
            Intrinsics.S("pageDataList");
            throw null;
        }
        ViewPager2 viewPager2 = placesLightboxActivity.zzb;
        if (viewPager2 == null) {
            Intrinsics.S("viewPager");
            throw null;
        }
        zzd zzdVar = (zzd) CollectionsKt.b3(list, viewPager2.h());
        if (zzdVar == null || (strZzc = zzdVar.zzc()) == null) {
            return true;
        }
        com.google.android.libraries.places.widget.internal.placedetails.zzo zzoVar = placesLightboxActivity.zzf;
        if (zzoVar == null) {
            Intrinsics.S("analyticsReporter");
            throw null;
        }
        zzoVar.zzi(placesLightboxActivity);
        placesLightboxActivity.zzi(strZzc);
        return true;
    }

    private static final int zzl(m mVar, View view) {
        return view.getLayoutDirection() == 1 ? mVar.f43020a : mVar.f43022c;
    }

    private static final int zzm(m mVar, View view) {
        return view.getLayoutDirection() == 1 ? mVar.f43022c : mVar.f43020a;
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        com.google.android.libraries.places.widget.internal.placedetails.zzo zzoVar = this.zzf;
        if (zzoVar != null) {
            zzoVar.zzj(this, this.zzg);
        } else {
            Intrinsics.S("analyticsReporter");
            throw null;
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@qd.m Bundle bundle) {
        RecyclerView.h hVarG;
        this.zzg = bundle != null ? bundle.getInt("extra-number-of-photos-shown-in-gallery") : 0;
        this.zzh = bundle != null ? bundle.getInt("extra-previous-photo-index") : -1;
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        this.zzi.b(this, zza[0], Integer.valueOf(extras.getInt("extra-theme-res-id")));
        setTheme(zzg());
        super.onCreate(bundle);
        setContentView(R.layout.places_lightbox_activity);
        this.zzj = new zzx(this, zzg());
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.C();
        }
        j0.d(this, null, null, 3, null);
        this.zzb = (ViewPager2) findViewById(R.id.photo_pager);
        this.zzc = (ImageView) findViewById(R.id.profile_image);
        this.zzd = (TextView) findViewById(R.id.user_name);
        PageSelectionIndicator pageSelectionIndicator = (PageSelectionIndicator) findViewById(R.id.selection_indicator);
        View viewFindViewById = findViewById(R.id.close_button);
        View viewFindViewById2 = findViewById(R.id.more_button);
        View viewFindViewById3 = findViewById(R.id.user_profile_container);
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.libraries.places.widget.internal.photoviewer.zzw
            @Override // android.view.View.OnClickListener
            public final /* synthetic */ void onClick(View view) {
                PlacesLightboxActivity.zza(this.zza, view);
            }
        });
        viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.libraries.places.widget.internal.photoviewer.zzp
            @Override // android.view.View.OnClickListener
            public final /* synthetic */ void onClick(View view) {
                Intrinsics.m(view);
                final PlacesLightboxActivity placesLightboxActivity = this.zza;
                PopupMenu popupMenu = new PopupMenu(placesLightboxActivity, view);
                popupMenu.getMenuInflater().inflate(R.menu.photo_more_menu, popupMenu.getMenu());
                popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() { // from class: com.google.android.libraries.places.widget.internal.photoviewer.zzr
                    @Override // android.widget.PopupMenu.OnMenuItemClickListener
                    public final /* synthetic */ boolean onMenuItemClick(MenuItem menuItem) {
                        return PlacesLightboxActivity.zzk(placesLightboxActivity, menuItem);
                    }
                });
                popupMenu.show();
            }
        });
        viewFindViewById3.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.libraries.places.widget.internal.photoviewer.zzq
            @Override // android.view.View.OnClickListener
            public final /* synthetic */ void onClick(View view) {
                this.zza.zzh();
            }
        });
        Intrinsics.m(pageSelectionIndicator);
        zzx zzxVar = this.zzj;
        if (zzxVar == null) {
            Intrinsics.S("themeDimensionHelper");
            throw null;
        }
        final float fZza = zzxVar.zza();
        y1.l2(pageSelectionIndicator, new d1() { // from class: com.google.android.libraries.places.widget.internal.photoviewer.zzv
            @Override // androidx.core.view.d1
            public final /* synthetic */ o3 onApplyWindowInsets(View view, o3 o3Var) {
                PlacesLightboxActivity.zzf(this.zza, fZza, view, o3Var);
                return o3Var;
            }
        });
        zzx zzxVar2 = this.zzj;
        if (zzxVar2 == null) {
            Intrinsics.S("themeDimensionHelper");
            throw null;
        }
        final float fZza2 = zzxVar2.zza();
        y1.l2(viewFindViewById, new d1() { // from class: com.google.android.libraries.places.widget.internal.photoviewer.zzu
            @Override // androidx.core.view.d1
            public final /* synthetic */ o3 onApplyWindowInsets(View view, o3 o3Var) {
                PlacesLightboxActivity.zze(this.zza, fZza2, view, o3Var);
                return o3Var;
            }
        });
        zzx zzxVar3 = this.zzj;
        if (zzxVar3 == null) {
            Intrinsics.S("themeDimensionHelper");
            throw null;
        }
        final float fZza3 = zzxVar3.zza();
        y1.l2(viewFindViewById3, new d1() { // from class: com.google.android.libraries.places.widget.internal.photoviewer.zzt
            @Override // androidx.core.view.d1
            public final /* synthetic */ o3 onApplyWindowInsets(View view, o3 o3Var) {
                PlacesLightboxActivity.zzd(this.zza, fZza3, view, o3Var);
                return o3Var;
            }
        });
        final View viewFindViewById4 = findViewById(R.id.google_maps_logo);
        Intrinsics.o(viewFindViewById4, "findViewById(...)");
        int iZzg = zzg();
        int[] PlacesMaterialThemeAttrs = R.styleable.PlacesMaterialThemeAttrs;
        Intrinsics.o(PlacesMaterialThemeAttrs, "PlacesMaterialThemeAttrs");
        TypedArray typedArrayObtainStyledAttributes = obtainStyledAttributes(iZzg, PlacesMaterialThemeAttrs);
        zzx zzxVar4 = this.zzj;
        if (zzxVar4 == null) {
            Intrinsics.S("themeDimensionHelper");
            throw null;
        }
        final float fZzb = zzxVar4.zzb();
        y1.l2(viewFindViewById4, new d1() { // from class: com.google.android.libraries.places.widget.internal.photoviewer.zzs
            @Override // androidx.core.view.d1
            public final /* synthetic */ o3 onApplyWindowInsets(View view, o3 insets) {
                PlacesLightboxActivity.Companion companion = PlacesLightboxActivity.Companion;
                Intrinsics.p(view, "<unused var>");
                Intrinsics.p(insets, "insets");
                ViewGroup.LayoutParams layoutParams = viewFindViewById4.getLayoutParams();
                Intrinsics.n(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, insets.f(519).f43023d + ((int) fZzb));
                return insets;
            }
        });
        typedArrayObtainStyledAttributes.recycle();
        ViewPager2 viewPager2 = this.zzb;
        if (viewPager2 == null) {
            Intrinsics.S("viewPager");
            throw null;
        }
        viewPager2.D(4);
        ViewPager2 viewPager22 = this.zzb;
        if (viewPager22 == null) {
            Intrinsics.S("viewPager");
            throw null;
        }
        viewPager22.u(new zzy(this));
        ViewPager2 viewPager23 = this.zzb;
        if (viewPager23 == null) {
            Intrinsics.S("viewPager");
            throw null;
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.o(supportFragmentManager, "getSupportFragmentManager(...)");
        viewPager23.z(new zzm(supportFragmentManager, getLifecycle()));
        Bundle extras2 = getIntent().getExtras();
        if (extras2 != null) {
            int i10 = extras2.getInt("extra-start-index", 0);
            this.zzf = (com.google.android.libraries.places.widget.internal.placedetails.zzo) zzoq.zza(extras2, "extra-analytics-reporter", com.google.android.libraries.places.widget.internal.placedetails.zzo.class);
            int i11 = this.zzh;
            if (i11 != -1) {
                i10 = i11;
            }
            List listZza = ((zzo) zzoq.zza(extras2, "extra-photo-page-data-list", zzo.class)).zza();
            this.zze = listZza;
            if (listZza == null) {
                Intrinsics.S("pageDataList");
                throw null;
            }
            ViewPager2 viewPager24 = (ViewPager2) findViewById(R.id.photo_pager);
            if (viewPager24 != null && (hVarG = viewPager24.g()) != null && (hVarG instanceof zzm)) {
                zzm zzmVar = (zzm) hVarG;
                zzmVar.zza(listZza);
                zzmVar.notifyDataSetChanged();
                ViewPager2 viewPager25 = this.zzb;
                if (viewPager25 == null) {
                    Intrinsics.S("viewPager");
                    throw null;
                }
                viewPager25.B(i10, false);
                zzj(i10);
            }
            ViewPager2 viewPager26 = this.zzb;
            if (viewPager26 == null) {
                Intrinsics.S("viewPager");
                throw null;
            }
            com.google.android.libraries.places.widget.internal.placedetails.zzo zzoVar = this.zzf;
            if (zzoVar == null) {
                Intrinsics.S("analyticsReporter");
                throw null;
            }
            RecyclerView.h hVarG2 = viewPager26.g();
            Integer numValueOf = hVarG2 != null ? Integer.valueOf(hVarG2.getItemCount()) : null;
            if (numValueOf == null) {
                Context context = pageSelectionIndicator.getContext();
                Intrinsics.o(context, "getContext(...)");
                zzoVar.zzk(context);
            } else {
                pageSelectionIndicator.removeAllViews();
                int iIntValue = numValueOf.intValue();
                for (int i12 = 0; i12 < iIntValue; i12++) {
                    View viewInflate = LayoutInflater.from(pageSelectionIndicator.getContext()).inflate(R.layout.page_indicator, (ViewGroup) pageSelectionIndicator, false);
                    Intrinsics.n(viewInflate, "null cannot be cast to non-null type android.view.View");
                    pageSelectionIndicator.addView(viewInflate);
                }
                viewPager26.u(new zzb(pageSelectionIndicator));
            }
            pageSelectionIndicator.zza(i10);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        ViewPager2 viewPager2 = this.zzb;
        if (viewPager2 != null) {
            viewPager2.z(null);
        } else {
            Intrinsics.S("viewPager");
            throw null;
        }
    }

    @Override // com.google.android.libraries.places.widget.internal.photoviewer.zze
    public void onGoToNextImage() {
        ViewPager2 viewPager2 = this.zzb;
        if (viewPager2 == null) {
            Intrinsics.S("viewPager");
            throw null;
        }
        List list = this.zze;
        if (list == null) {
            Intrinsics.S("pageDataList");
            throw null;
        }
        int size = list.size() - 1;
        ViewPager2 viewPager22 = this.zzb;
        if (viewPager22 != null) {
            viewPager2.B(Math.min(size, viewPager22.h() + 1), false);
        } else {
            Intrinsics.S("viewPager");
            throw null;
        }
    }

    @Override // com.google.android.libraries.places.widget.internal.photoviewer.zze
    public void onGoToPreviousImage() {
        ViewPager2 viewPager2 = this.zzb;
        if (viewPager2 == null) {
            Intrinsics.S("viewPager");
            throw null;
        }
        if (viewPager2 != null) {
            viewPager2.B(Math.max(0, viewPager2.h() - 1), false);
        } else {
            Intrinsics.S("viewPager");
            throw null;
        }
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(@RecentlyNonNull Bundle outState) {
        Intrinsics.p(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putInt("extra-number-of-photos-shown-in-gallery", this.zzg);
        outState.putInt("extra-previous-photo-index", this.zzh);
    }
}