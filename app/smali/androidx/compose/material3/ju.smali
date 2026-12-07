.class public final Landroidx/compose/material3/ju;
.super Ljava/lang/Object;
.source "SearchBar.kt"


# annotations
.annotation build Landroidx/compose/material3/af;
.end annotation

.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSearchBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarDefaults\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n+ 5 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 6 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 7 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,2758:1\n1282#2,6:2759\n1282#2,6:2765\n1282#2,6:2773\n1282#2,3:2792\n1285#2,3:2796\n1282#2,6:2799\n1282#2,6:2805\n1282#2,6:2811\n1282#2,6:2817\n1282#2,6:2823\n1282#2,6:2829\n1282#2,6:2835\n1282#2,6:2842\n1282#2,6:2848\n1282#2,6:2859\n1282#2,6:2865\n1282#2,6:2871\n1282#2,6:2877\n1282#2,6:2883\n1282#2,6:2889\n1282#2,6:2901\n1282#2,6:2907\n1282#2,6:2914\n1282#2,6:2920\n75#3:2771\n75#3:2772\n75#3:2779\n75#3:2780\n75#3:2841\n75#3:2854\n75#3:2895\n75#3:2898\n75#3:2913\n75#3:2926\n75#3:2927\n81#4:2781\n84#4:2782\n81#4:2855\n84#4:2856\n81#4:2896\n84#4:2897\n646#5:2783\n635#5:2784\n646#5:2857\n635#5:2858\n646#5:2899\n635#5:2900\n607#6:2785\n604#6,6:2786\n605#7:2795\n85#8:2928\n*S KotlinDebug\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarDefaults\n*L\n1089#1:2759,6\n1106#1:2765,6\n1313#1:2773,6\n1337#1:2792,3\n1337#1:2796,3\n1343#1:2799,6\n1361#1:2805,6\n1366#1:2811,6\n1378#1:2817,6\n1422#1:2823,6\n1429#1:2829,6\n1447#1:2835,6\n1523#1:2842,6\n1526#1:2848,6\n1548#1:2859,6\n1549#1:2865,6\n1561#1:2871,6\n1603#1:2877,6\n1658#1:2883,6\n1661#1:2889,6\n1683#1:2901,6\n1684#1:2907,6\n1695#1:2914,6\n1738#1:2920,6\n1186#1:2771\n1299#1:2772\n1325#1:2779\n1326#1:2780\n1509#1:2841\n1527#1:2854\n1662#1:2895\n1668#1:2898\n1692#1:2913\n1775#1:2926\n1836#1:2927\n1328#1:2781\n1329#1:2782\n1529#1:2855\n1530#1:2856\n1664#1:2896\n1665#1:2897\n1332#1:2783\n1332#1:2784\n1533#1:2857\n1533#1:2858\n1668#1:2899\n1668#1:2900\n1337#1:2785\n1337#1:2786,6\n1337#1:2795\n1324#1:2928\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00b4\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0015\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0014\n\u0002\u0018\u0002\n\u0002\u0008\u0016\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J]\u0010\u0010\u001a\u00020\u000f2\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00042\u000e\u0008\u0002\u0010\t\u001a\u0008\u0012\u0004\u0012\u00020\u00080\u00072\u000e\u0008\u0002\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\u00040\n2\u000e\u0008\u0002\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u000c2\u0008\u0008\u0002\u0010\u000e\u001a\u00020\u0008H\u0007\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J-\u0010\u0018\u001a\u00020\u00172\u0008\u0008\u0002\u0010\u0013\u001a\u00020\u00122\u0008\u0008\u0002\u0010\u0014\u001a\u00020\u00122\u0008\u0008\u0002\u0010\u0016\u001a\u00020\u0015H\u0007\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u00f5\u0001\u00102\u001a\u00020\u00152\u0008\u0008\u0002\u0010\u001a\u001a\u00020\u00122\u0008\u0008\u0002\u0010\u001b\u001a\u00020\u00122\u0008\u0008\u0002\u0010\u001c\u001a\u00020\u00122\u0008\u0008\u0002\u0010\u001d\u001a\u00020\u00122\u0008\u0008\u0002\u0010\u001f\u001a\u00020\u001e2\u0008\u0008\u0002\u0010 \u001a\u00020\u00122\u0008\u0008\u0002\u0010!\u001a\u00020\u00122\u0008\u0008\u0002\u0010\"\u001a\u00020\u00122\u0008\u0008\u0002\u0010#\u001a\u00020\u00122\u0008\u0008\u0002\u0010$\u001a\u00020\u00122\u0008\u0008\u0002\u0010%\u001a\u00020\u00122\u0008\u0008\u0002\u0010&\u001a\u00020\u00122\u0008\u0008\u0002\u0010\'\u001a\u00020\u00122\u0008\u0008\u0002\u0010(\u001a\u00020\u00122\u0008\u0008\u0002\u0010)\u001a\u00020\u00122\u0008\u0008\u0002\u0010*\u001a\u00020\u00122\u0008\u0008\u0002\u0010+\u001a\u00020\u00122\u0008\u0008\u0002\u0010,\u001a\u00020\u00122\u0008\u0008\u0002\u0010-\u001a\u00020\u00122\u0008\u0008\u0002\u0010.\u001a\u00020\u00122\u0008\u0008\u0002\u0010/\u001a\u00020\u00122\u0008\u0008\u0002\u00100\u001a\u00020\u00122\u0008\u0008\u0002\u00101\u001a\u00020\u0012H\u0007\u00a2\u0006\u0004\u00082\u00103J\u0090\u0002\u0010S\u001a\u00020:2\u0006\u00105\u001a\u0002042\u0006\u00107\u001a\u0002062\u0012\u0010;\u001a\u000e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020:082\u0008\u0008\u0002\u0010=\u001a\u00020<2\u0008\u0008\u0002\u0010>\u001a\u00020\u00082\u0008\u0008\u0002\u0010?\u001a\u00020\u00082\u0008\u0008\u0002\u0010A\u001a\u00020@2\u0015\u0008\u0002\u0010C\u001a\u000f\u0012\u0004\u0012\u00020:\u0018\u00010\u0007\u00a2\u0006\u0002\u0008B2\u0015\u0008\u0002\u0010D\u001a\u000f\u0012\u0004\u0012\u00020:\u0018\u00010\u0007\u00a2\u0006\u0002\u0008B2\u0015\u0008\u0002\u0010E\u001a\u000f\u0012\u0004\u0012\u00020:\u0018\u00010\u0007\u00a2\u0006\u0002\u0008B2\u0015\u0008\u0002\u0010F\u001a\u000f\u0012\u0004\u0012\u00020:\u0018\u00010\u0007\u00a2\u0006\u0002\u0008B2\u0015\u0008\u0002\u0010G\u001a\u000f\u0012\u0004\u0012\u00020:\u0018\u00010\u0007\u00a2\u0006\u0002\u0008B2\n\u0008\u0002\u0010I\u001a\u0004\u0018\u00010H2\n\u0008\u0002\u0010K\u001a\u0004\u0018\u00010J2\u0008\u0008\u0002\u0010M\u001a\u00020L2\u0008\u0008\u0002\u0010O\u001a\u00020N2\u0008\u0008\u0002\u0010P\u001a\u00020\u00152\n\u0008\u0002\u0010R\u001a\u0004\u0018\u00010QH\u0007\u00a2\u0006\u0004\u0008S\u0010TJ\u00a4\u0002\u0010X\u001a\u00020:2\u0006\u0010U\u001a\u0002042\u0012\u0010;\u001a\u000e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020:082\u0006\u0010V\u001a\u00020\u00082\u0012\u0010W\u001a\u000e\u0012\u0004\u0012\u00020\u0008\u0012\u0004\u0012\u00020:082\u0008\u0008\u0002\u0010=\u001a\u00020<2\u0008\u0008\u0002\u0010>\u001a\u00020\u00082\u0008\u0008\u0002\u0010?\u001a\u00020\u00082\u0008\u0008\u0002\u0010A\u001a\u00020@2\u0015\u0008\u0002\u0010C\u001a\u000f\u0012\u0004\u0012\u00020:\u0018\u00010\u0007\u00a2\u0006\u0002\u0008B2\u0015\u0008\u0002\u0010D\u001a\u000f\u0012\u0004\u0012\u00020:\u0018\u00010\u0007\u00a2\u0006\u0002\u0008B2\u0015\u0008\u0002\u0010E\u001a\u000f\u0012\u0004\u0012\u00020:\u0018\u00010\u0007\u00a2\u0006\u0002\u0008B2\u0015\u0008\u0002\u0010F\u001a\u000f\u0012\u0004\u0012\u00020:\u0018\u00010\u0007\u00a2\u0006\u0002\u0008B2\u0015\u0008\u0002\u0010G\u001a\u000f\u0012\u0004\u0012\u00020:\u0018\u00010\u0007\u00a2\u0006\u0002\u0008B2\n\u0008\u0002\u0010I\u001a\u0004\u0018\u00010H2\n\u0008\u0002\u0010K\u001a\u0004\u0018\u00010J2\u0008\u0008\u0002\u0010M\u001a\u00020L2\u0008\u0008\u0002\u0010O\u001a\u00020N2\u0008\u0008\u0002\u0010P\u001a\u00020\u00152\n\u0008\u0002\u0010R\u001a\u0004\u0018\u00010QH\u0007\u00a2\u0006\u0004\u0008X\u0010YJ\u00ca\u0001\u0010\\\u001a\u00020:2\u0006\u0010Z\u001a\u0002092\u0012\u0010[\u001a\u000e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020:082\u0012\u0010;\u001a\u000e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020:082\u0006\u0010V\u001a\u00020\u00082\u0012\u0010W\u001a\u000e\u0012\u0004\u0012\u00020\u0008\u0012\u0004\u0012\u00020:082\u0008\u0008\u0002\u0010=\u001a\u00020<2\u0008\u0008\u0002\u0010>\u001a\u00020\u00082\u0015\u0008\u0002\u0010C\u001a\u000f\u0012\u0004\u0012\u00020:\u0018\u00010\u0007\u00a2\u0006\u0002\u0008B2\u0015\u0008\u0002\u0010D\u001a\u000f\u0012\u0004\u0012\u00020:\u0018\u00010\u0007\u00a2\u0006\u0002\u0008B2\u0015\u0008\u0002\u0010E\u001a\u000f\u0012\u0004\u0012\u00020:\u0018\u00010\u0007\u00a2\u0006\u0002\u0008B2\u0008\u0008\u0002\u0010P\u001a\u00020\u00152\n\u0008\u0002\u0010R\u001a\u0004\u0018\u00010QH\u0007\u00a2\u0006\u0004\u0008\\\u0010]J#\u0010^\u001a\u00020\u00172\u0008\u0008\u0002\u0010\u0013\u001a\u00020\u00122\u0008\u0008\u0002\u0010\u0014\u001a\u00020\u0012H\u0007\u00a2\u0006\u0004\u0008^\u0010_J\u009b\u0001\u0010`\u001a\u00020\u00152\u0008\u0008\u0002\u0010\u001a\u001a\u00020\u00122\u0008\u0008\u0002\u0010\u001b\u001a\u00020\u00122\u0008\u0008\u0002\u0010\u001c\u001a\u00020\u00122\u0008\u0008\u0002\u0010\u001d\u001a\u00020\u00122\u0008\u0008\u0002\u0010\u001f\u001a\u00020\u001e2\u0008\u0008\u0002\u0010 \u001a\u00020\u00122\u0008\u0008\u0002\u0010!\u001a\u00020\u00122\u0008\u0008\u0002\u0010\"\u001a\u00020\u00122\u0008\u0008\u0002\u0010#\u001a\u00020\u00122\u0008\u0008\u0002\u0010$\u001a\u00020\u00122\u0008\u0008\u0002\u0010%\u001a\u00020\u00122\u0008\u0008\u0002\u0010&\u001a\u00020\u00122\u0008\u0008\u0002\u0010\'\u001a\u00020\u00122\u0008\u0008\u0002\u0010(\u001a\u00020\u0012H\u0007\u00a2\u0006\u0004\u0008`\u0010aJ\u0087\u0001\u0010d\u001a\u00020\u00152\u0008\u0008\u0002\u0010b\u001a\u00020\u00122\u0008\u0008\u0002\u0010\u001c\u001a\u00020\u00122\u0008\u0008\u0002\u0010\u001d\u001a\u00020\u00122\u0008\u0008\u0002\u0010\u001f\u001a\u00020\u001e2\u0008\u0008\u0002\u0010 \u001a\u00020\u00122\u0008\u0008\u0002\u0010!\u001a\u00020\u00122\u0008\u0008\u0002\u0010\"\u001a\u00020\u00122\u0008\u0008\u0002\u0010#\u001a\u00020\u00122\u0008\u0008\u0002\u0010$\u001a\u00020\u00122\u0008\u0008\u0002\u0010%\u001a\u00020\u00122\u0008\u0008\u0002\u0010c\u001a\u00020\u00122\u0008\u0008\u0002\u0010(\u001a\u00020\u0012H\u0007\u00a2\u0006\u0004\u0008d\u0010eR\u0017\u0010k\u001a\u00020f8\u0006\u00a2\u0006\u000c\n\u0004\u0008g\u0010h\u001a\u0004\u0008i\u0010jR\u0017\u0010n\u001a\u00020f8\u0006\u00a2\u0006\u000c\n\u0004\u0008l\u0010h\u001a\u0004\u0008m\u0010jR \u0010r\u001a\u00020f8\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008o\u0010h\u0012\u0004\u0008q\u0010\u0003\u001a\u0004\u0008p\u0010jR\u0017\u0010u\u001a\u00020f8\u0006\u00a2\u0006\u000c\n\u0004\u0008s\u0010h\u001a\u0004\u0008t\u0010jR\u0011\u0010x\u001a\u00020N8G\u00a2\u0006\u0006\u001a\u0004\u0008v\u0010wR\u0011\u0010z\u001a\u00020N8G\u00a2\u0006\u0006\u001a\u0004\u0008y\u0010wR\u0011\u0010|\u001a\u00020N8G\u00a2\u0006\u0006\u001a\u0004\u0008{\u0010wR\u0012\u0010\u0080\u0001\u001a\u00020}8G\u00a2\u0006\u0006\u001a\u0004\u0008~\u0010\u007fR\u0013\u0010\u0082\u0001\u001a\u00020}8G\u00a2\u0006\u0007\u001a\u0005\u0008\u0081\u0001\u0010\u007f\u00a8\u0006\u0084\u0001\u00b2\u0006\r\u0010\u0083\u0001\u001a\u00020\u00088\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Landroidx/compose/material3/ju;",
        "",
        "<init>",
        "()V",
        "",
        "initialOffset",
        "initialOffsetLimit",
        "Lkotlin/Function0;",
        "",
        "canScroll",
        "Landroidx/compose/animation/core/n;",
        "snapAnimationSpec",
        "Landroidx/compose/animation/core/g0;",
        "flingAnimationSpec",
        "reverseLayout",
        "Landroidx/compose/material3/tv;",
        "J",
        "(FFLkotlin/jvm/functions/Function0;Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/g0;ZLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/tv;",
        "Landroidx/compose/ui/graphics/h2;",
        "containerColor",
        "dividerColor",
        "Landroidx/compose/material3/j40;",
        "inputFieldColors",
        "Landroidx/compose/material3/tt;",
        "H",
        "(JJLandroidx/compose/material3/j40;Landroidx/compose/runtime/h0;II)Landroidx/compose/material3/tt;",
        "focusedTextColor",
        "unfocusedTextColor",
        "disabledTextColor",
        "cursorColor",
        "Landroidx/compose/foundation/text/selection/v5;",
        "selectionColors",
        "focusedLeadingIconColor",
        "unfocusedLeadingIconColor",
        "disabledLeadingIconColor",
        "focusedTrailingIconColor",
        "unfocusedTrailingIconColor",
        "disabledTrailingIconColor",
        "focusedPlaceholderColor",
        "unfocusedPlaceholderColor",
        "disabledPlaceholderColor",
        "focusedPrefixColor",
        "unfocusedPrefixColor",
        "disabledPrefixColor",
        "focusedSuffixColor",
        "unfocusedSuffixColor",
        "disabledSuffixColor",
        "focusedContainerColor",
        "unfocusedContainerColor",
        "disabledContainerColor",
        "Y",
        "(JJJJLandroidx/compose/foundation/text/selection/v5;JJJJJJJJJJJJJJJJJJLandroidx/compose/runtime/h0;IIII)Landroidx/compose/material3/j40;",
        "Landroidx/compose/foundation/text/input/q;",
        "textFieldState",
        "Landroidx/compose/material3/xv;",
        "searchBarState",
        "Lkotlin/Function1;",
        "",
        "",
        "onSearch",
        "Landroidx/compose/ui/g0;",
        "modifier",
        "enabled",
        "readOnly",
        "Landroidx/compose/ui/text/v4;",
        "textStyle",
        "Landroidx/compose/runtime/q;",
        "placeholder",
        "leadingIcon",
        "trailingIcon",
        "prefix",
        "suffix",
        "Landroidx/compose/foundation/text/input/c;",
        "inputTransformation",
        "Landroidx/compose/foundation/text/input/h;",
        "outputTransformation",
        "Landroidx/compose/foundation/m6;",
        "scrollState",
        "Landroidx/compose/ui/graphics/j5;",
        "shape",
        "colors",
        "Landroidx/compose/foundation/interaction/j;",
        "interactionSource",
        "p",
        "(Landroidx/compose/foundation/text/input/q;Landroidx/compose/material3/xv;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZZLandroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/text/input/c;Landroidx/compose/foundation/text/input/h;Landroidx/compose/foundation/m6;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/j40;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;III)V",
        "state",
        "expanded",
        "onExpandedChange",
        "q",
        "(Landroidx/compose/foundation/text/input/q;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZZLandroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/text/input/c;Landroidx/compose/foundation/text/input/h;Landroidx/compose/foundation/m6;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/j40;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;III)V",
        "query",
        "onQueryChange",
        "r",
        "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/j40;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;III)V",
        "I",
        "(JJLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/tt;",
        "X",
        "(JJJJLandroidx/compose/foundation/text/selection/v5;JJJJJJJJJLandroidx/compose/runtime/h0;III)Landroidx/compose/material3/j40;",
        "textColor",
        "placeholderColor",
        "W",
        "(JJJLandroidx/compose/foundation/text/selection/v5;JJJJJJJJLandroidx/compose/runtime/h0;III)Landroidx/compose/material3/j40;",
        "Landroidx/compose/ui/unit/i;",
        "b",
        "F",
        "U",
        "()F",
        "TonalElevation",
        "c",
        "T",
        "ShadowElevation",
        "d",
        "N",
        "O",
        "Elevation",
        "e",
        "R",
        "InputFieldHeight",
        "S",
        "(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;",
        "inputFieldShape",
        "P",
        "fullScreenShape",
        "M",
        "dockedShape",
        "Landroidx/compose/foundation/layout/qa;",
        "V",
        "(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/qa;",
        "windowInsets",
        "Q",
        "fullScreenWindowInsets",
        "focused",
        "material3"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nSearchBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarDefaults\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n+ 5 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 6 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 7 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,2758:1\n1282#2,6:2759\n1282#2,6:2765\n1282#2,6:2773\n1282#2,3:2792\n1285#2,3:2796\n1282#2,6:2799\n1282#2,6:2805\n1282#2,6:2811\n1282#2,6:2817\n1282#2,6:2823\n1282#2,6:2829\n1282#2,6:2835\n1282#2,6:2842\n1282#2,6:2848\n1282#2,6:2859\n1282#2,6:2865\n1282#2,6:2871\n1282#2,6:2877\n1282#2,6:2883\n1282#2,6:2889\n1282#2,6:2901\n1282#2,6:2907\n1282#2,6:2914\n1282#2,6:2920\n75#3:2771\n75#3:2772\n75#3:2779\n75#3:2780\n75#3:2841\n75#3:2854\n75#3:2895\n75#3:2898\n75#3:2913\n75#3:2926\n75#3:2927\n81#4:2781\n84#4:2782\n81#4:2855\n84#4:2856\n81#4:2896\n84#4:2897\n646#5:2783\n635#5:2784\n646#5:2857\n635#5:2858\n646#5:2899\n635#5:2900\n607#6:2785\n604#6,6:2786\n605#7:2795\n85#8:2928\n*S KotlinDebug\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarDefaults\n*L\n1089#1:2759,6\n1106#1:2765,6\n1313#1:2773,6\n1337#1:2792,3\n1337#1:2796,3\n1343#1:2799,6\n1361#1:2805,6\n1366#1:2811,6\n1378#1:2817,6\n1422#1:2823,6\n1429#1:2829,6\n1447#1:2835,6\n1523#1:2842,6\n1526#1:2848,6\n1548#1:2859,6\n1549#1:2865,6\n1561#1:2871,6\n1603#1:2877,6\n1658#1:2883,6\n1661#1:2889,6\n1683#1:2901,6\n1684#1:2907,6\n1695#1:2914,6\n1738#1:2920,6\n1186#1:2771\n1299#1:2772\n1325#1:2779\n1326#1:2780\n1509#1:2841\n1527#1:2854\n1662#1:2895\n1668#1:2898\n1692#1:2913\n1775#1:2926\n1836#1:2927\n1328#1:2781\n1329#1:2782\n1529#1:2855\n1530#1:2856\n1664#1:2896\n1665#1:2897\n1332#1:2783\n1332#1:2784\n1533#1:2857\n1533#1:2858\n1668#1:2899\n1668#1:2900\n1337#1:2785\n1337#1:2786,6\n1337#1:2795\n1324#1:2928\n*E\n"
    }
.end annotation


# static fields
.field public static final a:Landroidx/compose/material3/ju;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:F

.field private static final c:F

.field private static final d:F

.field private static final e:F

.field public static final f:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/ju;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/material3/ju;->a:Landroidx/compose/material3/ju;

    .line 8
    sget-object v0, Lc0/e0;->a:Lc0/e0;

    .line 10
    invoke-virtual {v0}, Lc0/e0;->a()F

    .line 13
    move-result v1

    .line 14
    sput v1, Landroidx/compose/material3/ju;->b:F

    .line 16
    invoke-virtual {v0}, Lc0/e0;->a()F

    .line 19
    move-result v0

    .line 20
    sput v0, Landroidx/compose/material3/ju;->c:F

    .line 22
    sput v1, Landroidx/compose/material3/ju;->d:F

    .line 24
    sget-object v0, Lc0/g2;->a:Lc0/g2;

    .line 26
    invoke-virtual {v0}, Lc0/g2;->e()F

    .line 29
    move-result v0

    .line 30
    sput v0, Landroidx/compose/material3/ju;->e:F

    .line 32
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method private static final A(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/focus/v0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/compose/ui/focus/v0;->a()Z

    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 9
    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p0
.end method

.method private static final B(Ljava/lang/String;ZLjava/lang/String;Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p3, p0}, Landroidx/compose/ui/semantics/h0;->D1(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;)V

    .line 4
    if-eqz p1, :cond_0

    .line 6
    invoke-static {p3, p2}, Landroidx/compose/ui/semantics/h0;->b2(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;)V

    .line 9
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    return-object p0
.end method

.method private static final C(Lkotlin/jvm/functions/Function1;Ljava/lang/String;Landroidx/compose/foundation/text/j5;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private static final D(Landroidx/compose/material3/ju;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/j40;Landroidx/compose/foundation/interaction/j;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 18

    .prologue
    .line 1
    or-int/lit8 v0, p13, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v15

    .line 7
    invoke-static/range {p14 .. p14}, Landroidx/compose/runtime/n6;->a(I)I

    .line 10
    move-result v16

    .line 11
    move-object/from16 v1, p0

    .line 13
    move-object/from16 v2, p1

    .line 15
    move-object/from16 v3, p2

    .line 17
    move-object/from16 v4, p3

    .line 19
    move/from16 v5, p4

    .line 21
    move-object/from16 v6, p5

    .line 23
    move-object/from16 v7, p6

    .line 25
    move/from16 v8, p7

    .line 27
    move-object/from16 v9, p8

    .line 29
    move-object/from16 v10, p9

    .line 31
    move-object/from16 v11, p10

    .line 33
    move-object/from16 v12, p11

    .line 35
    move-object/from16 v13, p12

    .line 37
    move/from16 v17, p15

    .line 39
    move-object/from16 v14, p16

    .line 41
    invoke-virtual/range {v1 .. v17}, Landroidx/compose/material3/ju;->r(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/j40;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;III)V

    .line 44
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 46
    return-object v0
.end method

.method private static final E(Landroidx/compose/runtime/d9;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/d9<",
            "Ljava/lang/Boolean;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/Boolean;

    .line 7
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method private static final F(ZLkotlinx/coroutines/r0;Landroidx/compose/material3/xv;Landroidx/compose/ui/focus/v0;)Lkotlin/Unit;
    .locals 6

    .prologue
    .line 1
    invoke-interface {p3}, Landroidx/compose/ui/focus/v0;->a()Z

    .line 4
    move-result p3

    .line 5
    if-eqz p3, :cond_0

    .line 7
    if-eqz p0, :cond_0

    .line 9
    new-instance v3, Landroidx/compose/material3/ju$g;

    .line 11
    const/4 p0, 0x0

    .line 12
    invoke-direct {v3, p2, p0}, Landroidx/compose/material3/ju$g;-><init>(Landroidx/compose/material3/xv;Lkotlin/coroutines/Continuation;)V

    .line 15
    const/4 v4, 0x3

    .line 16
    const/4 v5, 0x0

    .line 17
    const/4 v1, 0x0

    .line 18
    const/4 v2, 0x0

    .line 19
    move-object v0, p1

    .line 20
    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 23
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    return-object p0
.end method

.method public static final synthetic G(Landroidx/compose/runtime/d9;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/material3/ju;->E(Landroidx/compose/runtime/d9;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final K()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method private static final L(FFLkotlin/jvm/functions/Function0;ZLandroidx/compose/animation/core/n;Landroidx/compose/animation/core/g0;)Landroidx/compose/material3/ue;
    .locals 7

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/ue;

    .line 3
    move v1, p0

    .line 4
    move v2, p1

    .line 5
    move-object v3, p2

    .line 6
    move v4, p3

    .line 7
    move-object v5, p4

    .line 8
    move-object v6, p5

    .line 9
    invoke-direct/range {v0 .. v6}, Landroidx/compose/material3/ue;-><init>(FFLkotlin/jvm/functions/Function0;ZLandroidx/compose/animation/core/n;Landroidx/compose/animation/core/g0;)V

    .line 12
    return-object v0
.end method

.method public static synthetic O()V
    .locals 0
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->WARNING:Lkotlin/DeprecationLevel;
        message = "Renamed to TonalElevation. Not to be confused with ShadowElevation."
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "TonalElevation"
            imports = {}
        .end subannotation
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic a(Landroidx/compose/material3/xv;Lkotlinx/coroutines/r0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material3/ju;->u(Landroidx/compose/material3/xv;Lkotlinx/coroutines/r0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/focus/v0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material3/ju;->A(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/focus/v0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Ljava/lang/String;ZLjava/lang/String;Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/material3/ju;->B(Ljava/lang/String;ZLjava/lang/String;Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static d(Lkotlin/jvm/functions/Function1;Ljava/lang/String;Landroidx/compose/foundation/text/j5;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method public static synthetic e(Landroidx/compose/material3/ju;Landroidx/compose/foundation/text/input/q;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZZLandroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/text/input/c;Landroidx/compose/foundation/text/input/h;Landroidx/compose/foundation/m6;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/j40;Landroidx/compose/foundation/interaction/j;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p24}, Landroidx/compose/material3/ju;->z(Landroidx/compose/material3/ju;Landroidx/compose/foundation/text/input/q;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZZLandroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/text/input/c;Landroidx/compose/foundation/text/input/h;Landroidx/compose/foundation/m6;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/j40;Landroidx/compose/foundation/interaction/j;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic f(Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/input/q;Lkotlin/jvm/functions/Function0;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/material3/ju;->y(Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/input/q;Lkotlin/jvm/functions/Function0;)V

    .line 4
    return-void
.end method

.method public static synthetic g(Ljava/lang/String;ZLjava/lang/String;Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/material3/ju;->x(Ljava/lang/String;ZLjava/lang/String;Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic h(Ljava/lang/String;Landroidx/compose/material3/xv;Ljava/lang/String;Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/material3/ju;->s(Ljava/lang/String;Landroidx/compose/material3/xv;Ljava/lang/String;Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic i()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public static synthetic j(Landroidx/compose/material3/ju;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/j40;Landroidx/compose/foundation/interaction/j;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p17}, Landroidx/compose/material3/ju;->D(Landroidx/compose/material3/ju;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/j40;Landroidx/compose/foundation/interaction/j;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static k(FFLkotlin/jvm/functions/Function0;ZLandroidx/compose/animation/core/n;Landroidx/compose/animation/core/g0;)Landroidx/compose/material3/ue;
    .locals 7

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/ue;

    .line 3
    move v1, p0

    .line 4
    move v2, p1

    .line 5
    move-object v3, p2

    .line 6
    move v4, p3

    .line 7
    move-object v5, p4

    .line 8
    move-object v6, p5

    .line 9
    invoke-direct/range {v0 .. v6}, Landroidx/compose/material3/ue;-><init>(FFLkotlin/jvm/functions/Function0;ZLandroidx/compose/animation/core/n;Landroidx/compose/animation/core/g0;)V

    .line 12
    return-object v0
.end method

.method public static synthetic l(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/focus/v0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material3/ju;->w(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/focus/v0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic m(Landroidx/compose/material3/ju;Landroidx/compose/foundation/text/input/q;Landroidx/compose/material3/xv;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZZLandroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/text/input/c;Landroidx/compose/foundation/text/input/h;Landroidx/compose/foundation/m6;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/j40;Landroidx/compose/foundation/interaction/j;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p23}, Landroidx/compose/material3/ju;->v(Landroidx/compose/material3/ju;Landroidx/compose/foundation/text/input/q;Landroidx/compose/material3/xv;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZZLandroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/text/input/c;Landroidx/compose/foundation/text/input/h;Landroidx/compose/foundation/m6;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/j40;Landroidx/compose/foundation/interaction/j;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic n(Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/input/q;Lkotlin/jvm/functions/Function0;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/material3/ju;->t(Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/input/q;Lkotlin/jvm/functions/Function0;)V

    .line 4
    return-void
.end method

.method public static synthetic o(ZLkotlinx/coroutines/r0;Landroidx/compose/material3/xv;Landroidx/compose/ui/focus/v0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/material3/ju;->F(ZLkotlinx/coroutines/r0;Landroidx/compose/material3/xv;Landroidx/compose/ui/focus/v0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final s(Ljava/lang/String;Landroidx/compose/material3/xv;Ljava/lang/String;Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p3, p0}, Landroidx/compose/ui/semantics/h0;->D1(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;)V

    .line 4
    invoke-static {p1}, Landroidx/compose/material3/nv;->K0(Landroidx/compose/material3/xv;)Z

    .line 7
    move-result p0

    .line 8
    if-eqz p0, :cond_0

    .line 10
    invoke-static {p3, p2}, Landroidx/compose/ui/semantics/h0;->b2(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;)V

    .line 13
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 15
    return-object p0
.end method

.method private static final t(Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/input/q;Lkotlin/jvm/functions/Function0;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/q;->q()Ljava/lang/CharSequence;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 8
    move-result-object p1

    .line 9
    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    return-void
.end method

.method private static final u(Landroidx/compose/material3/xv;Lkotlinx/coroutines/r0;)Lkotlin/Unit;
    .locals 7

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/material3/nv;->K0(Landroidx/compose/material3/xv;)Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    new-instance v4, Landroidx/compose/material3/ju$m;

    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-direct {v4, p0, v0}, Landroidx/compose/material3/ju$m;-><init>(Landroidx/compose/material3/xv;Lkotlin/coroutines/Continuation;)V

    .line 13
    const/4 v5, 0x3

    .line 14
    const/4 v6, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x0

    .line 17
    move-object v1, p1

    .line 18
    invoke-static/range {v1 .. v6}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 21
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 23
    return-object p0
.end method

.method private static final v(Landroidx/compose/material3/ju;Landroidx/compose/foundation/text/input/q;Landroidx/compose/material3/xv;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZZLandroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/text/input/c;Landroidx/compose/foundation/text/input/h;Landroidx/compose/foundation/m6;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/j40;Landroidx/compose/foundation/interaction/j;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 24

    .prologue
    .line 1
    or-int/lit8 v0, p19, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v21

    .line 7
    invoke-static/range {p20 .. p20}, Landroidx/compose/runtime/n6;->a(I)I

    .line 10
    move-result v22

    .line 11
    move-object/from16 v1, p0

    .line 13
    move-object/from16 v2, p1

    .line 15
    move-object/from16 v3, p2

    .line 17
    move-object/from16 v4, p3

    .line 19
    move-object/from16 v5, p4

    .line 21
    move/from16 v6, p5

    .line 23
    move/from16 v7, p6

    .line 25
    move-object/from16 v8, p7

    .line 27
    move-object/from16 v9, p8

    .line 29
    move-object/from16 v10, p9

    .line 31
    move-object/from16 v11, p10

    .line 33
    move-object/from16 v12, p11

    .line 35
    move-object/from16 v13, p12

    .line 37
    move-object/from16 v14, p13

    .line 39
    move-object/from16 v15, p14

    .line 41
    move-object/from16 v16, p15

    .line 43
    move-object/from16 v17, p16

    .line 45
    move-object/from16 v18, p17

    .line 47
    move-object/from16 v19, p18

    .line 49
    move/from16 v23, p21

    .line 51
    move-object/from16 v20, p22

    .line 53
    invoke-virtual/range {v1 .. v23}, Landroidx/compose/material3/ju;->p(Landroidx/compose/foundation/text/input/q;Landroidx/compose/material3/xv;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZZLandroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/text/input/c;Landroidx/compose/foundation/text/input/h;Landroidx/compose/foundation/m6;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/j40;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;III)V

    .line 56
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 58
    return-object v0
.end method

.method private static final w(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/focus/v0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/compose/ui/focus/v0;->a()Z

    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 9
    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p0
.end method

.method private static final x(Ljava/lang/String;ZLjava/lang/String;Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p3, p0}, Landroidx/compose/ui/semantics/h0;->D1(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;)V

    .line 4
    if-eqz p1, :cond_0

    .line 6
    invoke-static {p3, p2}, Landroidx/compose/ui/semantics/h0;->b2(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;)V

    .line 9
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    return-object p0
.end method

.method private static final y(Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/input/q;Lkotlin/jvm/functions/Function0;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/q;->q()Ljava/lang/CharSequence;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 8
    move-result-object p1

    .line 9
    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    return-void
.end method

.method private static final z(Landroidx/compose/material3/ju;Landroidx/compose/foundation/text/input/q;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZZLandroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/text/input/c;Landroidx/compose/foundation/text/input/h;Landroidx/compose/foundation/m6;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/j40;Landroidx/compose/foundation/interaction/j;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 25

    .prologue
    .line 1
    or-int/lit8 v0, p20, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v22

    .line 7
    invoke-static/range {p21 .. p21}, Landroidx/compose/runtime/n6;->a(I)I

    .line 10
    move-result v23

    .line 11
    move-object/from16 v1, p0

    .line 13
    move-object/from16 v2, p1

    .line 15
    move-object/from16 v3, p2

    .line 17
    move/from16 v4, p3

    .line 19
    move-object/from16 v5, p4

    .line 21
    move-object/from16 v6, p5

    .line 23
    move/from16 v7, p6

    .line 25
    move/from16 v8, p7

    .line 27
    move-object/from16 v9, p8

    .line 29
    move-object/from16 v10, p9

    .line 31
    move-object/from16 v11, p10

    .line 33
    move-object/from16 v12, p11

    .line 35
    move-object/from16 v13, p12

    .line 37
    move-object/from16 v14, p13

    .line 39
    move-object/from16 v15, p14

    .line 41
    move-object/from16 v16, p15

    .line 43
    move-object/from16 v17, p16

    .line 45
    move-object/from16 v18, p17

    .line 47
    move-object/from16 v19, p18

    .line 49
    move-object/from16 v20, p19

    .line 51
    move/from16 v24, p22

    .line 53
    move-object/from16 v21, p23

    .line 55
    invoke-virtual/range {v1 .. v24}, Landroidx/compose/material3/ju;->q(Landroidx/compose/foundation/text/input/q;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZZLandroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/text/input/c;Landroidx/compose/foundation/text/input/h;Landroidx/compose/foundation/m6;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/j40;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;III)V

    .line 58
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 60
    return-object v0
.end method


# virtual methods
.method public final H(JJLandroidx/compose/material3/j40;Landroidx/compose/runtime/h0;II)Landroidx/compose/material3/tt;
    .locals 54
    .param p5    # Landroidx/compose/material3/j40;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p6

    .line 3
    move/from16 v1, p7

    .line 5
    and-int/lit8 v2, p8, 0x1

    .line 7
    const/4 v3, 0x6

    .line 8
    if-eqz v2, :cond_0

    .line 10
    sget-object v2, Lc0/g2;->a:Lc0/g2;

    .line 12
    invoke-virtual {v2}, Lc0/g2;->c()Lc0/u;

    .line 15
    move-result-object v2

    .line 16
    invoke-static {v2, v0, v3}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    .line 19
    move-result-wide v4

    .line 20
    move-wide/from16 v41, v4

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move-wide/from16 v41, p1

    .line 25
    :goto_0
    and-int/lit8 v2, p8, 0x2

    .line 27
    if-eqz v2, :cond_1

    .line 29
    sget-object v2, Lc0/h2;->a:Lc0/h2;

    .line 31
    invoke-virtual {v2}, Lc0/h2;->c()Lc0/u;

    .line 34
    move-result-object v2

    .line 35
    invoke-static {v2, v0, v3}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    .line 38
    move-result-wide v2

    .line 39
    move-wide/from16 v52, v2

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    move-wide/from16 v52, p3

    .line 44
    :goto_1
    and-int/lit8 v2, p8, 0x4

    .line 46
    if-eqz v2, :cond_2

    .line 48
    and-int/lit8 v2, v1, 0xe

    .line 50
    shl-int/lit8 v3, v1, 0x3

    .line 52
    and-int/lit8 v3, v3, 0x70

    .line 54
    or-int/2addr v2, v3

    .line 55
    shl-int/lit8 v3, v1, 0x6

    .line 57
    and-int/lit16 v3, v3, 0x380

    .line 59
    or-int/2addr v2, v3

    .line 60
    and-int/lit16 v3, v1, 0x1c00

    .line 62
    or-int v50, v2, v3

    .line 64
    const v51, 0xfffff

    .line 67
    const-wide/16 v2, 0x0

    .line 69
    const-wide/16 v4, 0x0

    .line 71
    const-wide/16 v6, 0x0

    .line 73
    const-wide/16 v8, 0x0

    .line 75
    const/4 v10, 0x0

    .line 76
    const-wide/16 v11, 0x0

    .line 78
    const-wide/16 v13, 0x0

    .line 80
    const-wide/16 v15, 0x0

    .line 82
    const-wide/16 v17, 0x0

    .line 84
    const-wide/16 v19, 0x0

    .line 86
    const-wide/16 v21, 0x0

    .line 88
    const-wide/16 v23, 0x0

    .line 90
    const-wide/16 v25, 0x0

    .line 92
    const-wide/16 v27, 0x0

    .line 94
    const-wide/16 v29, 0x0

    .line 96
    const-wide/16 v31, 0x0

    .line 98
    const-wide/16 v33, 0x0

    .line 100
    const-wide/16 v35, 0x0

    .line 102
    const-wide/16 v37, 0x0

    .line 104
    const-wide/16 v39, 0x0

    .line 106
    const/16 v48, 0x0

    .line 108
    const/16 v49, 0x0

    .line 110
    move-wide/from16 v43, v41

    .line 112
    move-wide/from16 v45, v41

    .line 114
    move-object/from16 v47, v0

    .line 116
    move v0, v1

    .line 117
    move-object/from16 v1, p0

    .line 119
    invoke-virtual/range {v1 .. v51}, Landroidx/compose/material3/ju;->Y(JJJJLandroidx/compose/foundation/text/selection/v5;JJJJJJJJJJJJJJJJJJLandroidx/compose/runtime/h0;IIII)Landroidx/compose/material3/j40;

    .line 122
    move-result-object v2

    .line 123
    goto :goto_2

    .line 124
    :cond_2
    move v0, v1

    .line 125
    move-object/from16 v2, p5

    .line 127
    :goto_2
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 130
    move-result v1

    .line 131
    if-eqz v1, :cond_3

    .line 133
    const/4 v1, -0x1

    .line 134
    const-string v3, "androidx.compose.material3.SearchBarDefaults.colors (SearchBar.kt:1137)"

    .line 136
    const v4, 0x29d6871d

    .line 139
    invoke-static {v4, v0, v1, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 142
    :cond_3
    new-instance v0, Landroidx/compose/material3/tt;

    .line 144
    const/4 v1, 0x0

    .line 145
    move-object/from16 p1, v0

    .line 147
    move-object/from16 p7, v1

    .line 149
    move-object/from16 p6, v2

    .line 151
    move-wide/from16 p2, v41

    .line 153
    move-wide/from16 p4, v52

    .line 155
    invoke-direct/range {p1 .. p7}, Landroidx/compose/material3/tt;-><init>(JJLandroidx/compose/material3/j40;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 158
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 161
    move-result v1

    .line 162
    if-eqz v1, :cond_4

    .line 164
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 167
    :cond_4
    return-object v0
.end method

.method public final synthetic I(JJLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/tt;
    .locals 55
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Maintained for binary compatibility"
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p5

    .line 3
    move/from16 v1, p6

    .line 5
    and-int/lit8 v2, p7, 0x1

    .line 7
    const/4 v3, 0x6

    .line 8
    if-eqz v2, :cond_0

    .line 10
    sget-object v2, Lc0/g2;->a:Lc0/g2;

    .line 12
    invoke-virtual {v2}, Lc0/g2;->c()Lc0/u;

    .line 15
    move-result-object v2

    .line 16
    invoke-static {v2, v0, v3}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    .line 19
    move-result-wide v4

    .line 20
    move-wide/from16 v41, v4

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move-wide/from16 v41, p1

    .line 25
    :goto_0
    and-int/lit8 v2, p7, 0x2

    .line 27
    if-eqz v2, :cond_1

    .line 29
    sget-object v2, Lc0/h2;->a:Lc0/h2;

    .line 31
    invoke-virtual {v2}, Lc0/h2;->c()Lc0/u;

    .line 34
    move-result-object v2

    .line 35
    invoke-static {v2, v0, v3}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    .line 38
    move-result-wide v4

    .line 39
    move-wide/from16 v52, v4

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    move-wide/from16 v52, p3

    .line 44
    :goto_1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 47
    move-result v2

    .line 48
    if-eqz v2, :cond_2

    .line 50
    const/4 v2, -0x1

    .line 51
    const-string v4, "androidx.compose.material3.SearchBarDefaults.colors (SearchBar.kt:1753)"

    .line 53
    const v5, 0x351f77ce

    .line 56
    invoke-static {v5, v1, v2, v4}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 59
    :cond_2
    new-instance v54, Landroidx/compose/material3/tt;

    .line 61
    and-int/lit8 v2, v1, 0xe

    .line 63
    shl-int/lit8 v4, v1, 0x3

    .line 65
    and-int/lit8 v5, v4, 0x70

    .line 67
    or-int/2addr v2, v5

    .line 68
    shl-int/2addr v1, v3

    .line 69
    and-int/lit16 v1, v1, 0x380

    .line 71
    or-int/2addr v1, v2

    .line 72
    and-int/lit16 v2, v4, 0x1c00

    .line 74
    or-int v50, v1, v2

    .line 76
    const v51, 0xfffff

    .line 79
    const-wide/16 v2, 0x0

    .line 81
    const-wide/16 v4, 0x0

    .line 83
    const-wide/16 v6, 0x0

    .line 85
    const-wide/16 v8, 0x0

    .line 87
    const/4 v10, 0x0

    .line 88
    const-wide/16 v11, 0x0

    .line 90
    const-wide/16 v13, 0x0

    .line 92
    const-wide/16 v15, 0x0

    .line 94
    const-wide/16 v17, 0x0

    .line 96
    const-wide/16 v19, 0x0

    .line 98
    const-wide/16 v21, 0x0

    .line 100
    const-wide/16 v23, 0x0

    .line 102
    const-wide/16 v25, 0x0

    .line 104
    const-wide/16 v27, 0x0

    .line 106
    const-wide/16 v29, 0x0

    .line 108
    const-wide/16 v31, 0x0

    .line 110
    const-wide/16 v33, 0x0

    .line 112
    const-wide/16 v35, 0x0

    .line 114
    const-wide/16 v37, 0x0

    .line 116
    const-wide/16 v39, 0x0

    .line 118
    const/16 v48, 0x0

    .line 120
    const/16 v49, 0x0

    .line 122
    move-wide/from16 v43, v41

    .line 124
    move-wide/from16 v45, v41

    .line 126
    move-object/from16 v1, p0

    .line 128
    move-object/from16 v47, v0

    .line 130
    invoke-virtual/range {v1 .. v51}, Landroidx/compose/material3/ju;->Y(JJJJLandroidx/compose/foundation/text/selection/v5;JJJJJJJJJJJJJJJJJJLandroidx/compose/runtime/h0;IIII)Landroidx/compose/material3/j40;

    .line 133
    move-result-object v0

    .line 134
    const/4 v1, 0x0

    .line 135
    move-object/from16 p6, v0

    .line 137
    move-object/from16 p7, v1

    .line 139
    move-wide/from16 p2, v41

    .line 141
    move-wide/from16 p4, v52

    .line 143
    move-object/from16 p1, v54

    .line 145
    invoke-direct/range {p1 .. p7}, Landroidx/compose/material3/tt;-><init>(JJLandroidx/compose/material3/j40;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 148
    move-object/from16 v0, p1

    .line 150
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 153
    move-result v1

    .line 154
    if-eqz v1, :cond_3

    .line 156
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 159
    :cond_3
    return-object v0
.end method

.method public final J(FFLkotlin/jvm/functions/Function0;Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/g0;ZLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/tv;
    .locals 16
    .param p3    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/animation/core/n;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/animation/core/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/material3/af;
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(FF",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Boolean;",
            ">;",
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;",
            "Landroidx/compose/animation/core/g0<",
            "Ljava/lang/Float;",
            ">;Z",
            "Landroidx/compose/runtime/h0;",
            "II)",
            "Landroidx/compose/material3/tv;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p7

    .line 3
    move/from16 v1, p8

    .line 5
    and-int/lit8 v2, p9, 0x1

    .line 7
    if-eqz v2, :cond_0

    .line 9
    const/4 v2, 0x0

    .line 10
    move v4, v2

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move/from16 v4, p1

    .line 14
    :goto_0
    and-int/lit8 v2, p9, 0x2

    .line 16
    if-eqz v2, :cond_1

    .line 18
    const v2, -0x800001

    .line 21
    move v5, v2

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move/from16 v5, p2

    .line 25
    :goto_1
    and-int/lit8 v2, p9, 0x4

    .line 27
    if-eqz v2, :cond_3

    .line 29
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 32
    move-result-object v2

    .line 33
    sget-object v3, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 35
    invoke-virtual {v3}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 38
    move-result-object v3

    .line 39
    if-ne v2, v3, :cond_2

    .line 41
    new-instance v2, Landroidx/compose/material3/yt;

    .line 43
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 46
    invoke-interface {v0, v2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 49
    :cond_2
    check-cast v2, Lkotlin/jvm/functions/Function0;

    .line 51
    move-object v6, v2

    .line 52
    goto :goto_2

    .line 53
    :cond_3
    move-object/from16 v6, p3

    .line 55
    :goto_2
    and-int/lit8 v2, p9, 0x8

    .line 57
    const/4 v3, 0x6

    .line 58
    if-eqz v2, :cond_4

    .line 60
    sget-object v2, Lc0/h1;->DefaultEffects:Lc0/h1;

    .line 62
    invoke-static {v2, v0, v3}, Landroidx/compose/material3/jm;->b(Lc0/h1;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/core/z0;

    .line 65
    move-result-object v2

    .line 66
    move-object v8, v2

    .line 67
    goto :goto_3

    .line 68
    :cond_4
    move-object/from16 v8, p4

    .line 70
    :goto_3
    and-int/lit8 v2, p9, 0x10

    .line 72
    const/4 v10, 0x0

    .line 73
    if-eqz v2, :cond_5

    .line 75
    invoke-static {v0, v10}, Landroidx/compose/animation/v2;->b(Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/core/g0;

    .line 78
    move-result-object v2

    .line 79
    move-object v9, v2

    .line 80
    goto :goto_4

    .line 81
    :cond_5
    move-object/from16 v9, p5

    .line 83
    :goto_4
    const/16 v2, 0x20

    .line 85
    and-int/lit8 v7, p9, 0x20

    .line 87
    if-eqz v7, :cond_6

    .line 89
    move v7, v10

    .line 90
    goto :goto_5

    .line 91
    :cond_6
    move/from16 v7, p6

    .line 93
    :goto_5
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 96
    move-result v11

    .line 97
    if-eqz v11, :cond_7

    .line 99
    const-string v11, "androidx.compose.material3.SearchBarDefaults.enterAlwaysSearchBarScrollBehavior (SearchBar.kt:1094)"

    .line 101
    const v12, 0x48dde1b6

    .line 104
    const/4 v13, -0x1

    .line 105
    invoke-static {v12, v1, v13, v11}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 108
    :cond_7
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 111
    move-result-object v11

    .line 112
    filled-new-array {v8, v9, v6, v11}, [Ljava/lang/Object;

    .line 115
    move-result-object v11

    .line 116
    sget-object v12, Landroidx/compose/material3/ue;->h:Landroidx/compose/material3/ue$a;

    .line 118
    invoke-virtual {v12, v6, v8, v9}, Landroidx/compose/material3/ue$a;->c(Lkotlin/jvm/functions/Function0;Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/g0;)Landroidx/compose/runtime/saveable/d0;

    .line 121
    move-result-object v12

    .line 122
    and-int/lit8 v13, v1, 0xe

    .line 124
    xor-int/2addr v3, v13

    .line 125
    const/4 v13, 0x4

    .line 126
    const/4 v14, 0x1

    .line 127
    if-le v3, v13, :cond_8

    .line 129
    invoke-interface {v0, v4}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 132
    move-result v3

    .line 133
    if-nez v3, :cond_9

    .line 135
    :cond_8
    and-int/lit8 v3, v1, 0x6

    .line 137
    if-ne v3, v13, :cond_a

    .line 139
    :cond_9
    move v3, v14

    .line 140
    goto :goto_6

    .line 141
    :cond_a
    move v3, v10

    .line 142
    :goto_6
    and-int/lit8 v13, v1, 0x70

    .line 144
    xor-int/lit8 v13, v13, 0x30

    .line 146
    if-le v13, v2, :cond_b

    .line 148
    invoke-interface {v0, v5}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 151
    move-result v13

    .line 152
    if-nez v13, :cond_c

    .line 154
    :cond_b
    and-int/lit8 v13, v1, 0x30

    .line 156
    if-ne v13, v2, :cond_d

    .line 158
    :cond_c
    move v2, v14

    .line 159
    goto :goto_7

    .line 160
    :cond_d
    move v2, v10

    .line 161
    :goto_7
    or-int/2addr v2, v3

    .line 162
    and-int/lit16 v3, v1, 0x380

    .line 164
    xor-int/lit16 v3, v3, 0x180

    .line 166
    const/16 v13, 0x100

    .line 168
    if-le v3, v13, :cond_e

    .line 170
    invoke-interface {v0, v6}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 173
    move-result v3

    .line 174
    if-nez v3, :cond_f

    .line 176
    :cond_e
    and-int/lit16 v3, v1, 0x180

    .line 178
    if-ne v3, v13, :cond_10

    .line 180
    :cond_f
    move v3, v14

    .line 181
    goto :goto_8

    .line 182
    :cond_10
    move v3, v10

    .line 183
    :goto_8
    or-int/2addr v2, v3

    .line 184
    const/high16 v3, 0x70000

    .line 186
    and-int/2addr v3, v1

    .line 187
    const/high16 v13, 0x30000

    .line 189
    xor-int/2addr v3, v13

    .line 190
    const/high16 v15, 0x20000

    .line 192
    if-le v3, v15, :cond_11

    .line 194
    invoke-interface {v0, v7}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 197
    move-result v3

    .line 198
    if-nez v3, :cond_13

    .line 200
    :cond_11
    and-int/2addr v1, v13

    .line 201
    if-ne v1, v15, :cond_12

    .line 203
    goto :goto_9

    .line 204
    :cond_12
    move v14, v10

    .line 205
    :cond_13
    :goto_9
    or-int v1, v2, v14

    .line 207
    invoke-interface {v0, v8}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 210
    move-result v2

    .line 211
    or-int/2addr v1, v2

    .line 212
    invoke-interface {v0, v9}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 215
    move-result v2

    .line 216
    or-int/2addr v1, v2

    .line 217
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 220
    move-result-object v2

    .line 221
    if-nez v1, :cond_14

    .line 223
    sget-object v1, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 225
    invoke-virtual {v1}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 228
    move-result-object v1

    .line 229
    if-ne v2, v1, :cond_15

    .line 231
    :cond_14
    new-instance v3, Landroidx/compose/material3/zt;

    .line 233
    invoke-direct/range {v3 .. v9}, Landroidx/compose/material3/zt;-><init>(FFLkotlin/jvm/functions/Function0;ZLandroidx/compose/animation/core/n;Landroidx/compose/animation/core/g0;)V

    .line 236
    invoke-interface {v0, v3}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 239
    move-object v2, v3

    .line 240
    :cond_15
    check-cast v2, Lkotlin/jvm/functions/Function0;

    .line 242
    invoke-static {v11, v12, v2, v0, v10}, Landroidx/compose/runtime/saveable/j;->l([Ljava/lang/Object;Landroidx/compose/runtime/saveable/d0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)Ljava/lang/Object;

    .line 245
    move-result-object v0

    .line 246
    check-cast v0, Landroidx/compose/material3/ue;

    .line 248
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 251
    move-result v1

    .line 252
    if-eqz v1, :cond_16

    .line 254
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 257
    :cond_16
    return-object v0
.end method

.method public final M(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;
    .locals 3
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getDockedShape"
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, -0x1

    .line 8
    const-string v1, "androidx.compose.material3.SearchBarDefaults.<get-dockedShape> (SearchBar.kt:1047)"

    .line 10
    const v2, -0x5644df09

    .line 13
    invoke-static {v2, p2, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p2, Lc0/h2;->a:Lc0/h2;

    .line 18
    invoke-virtual {p2}, Lc0/h2;->d()Lc0/j2;

    .line 21
    move-result-object p2

    .line 22
    const/4 v0, 0x6

    .line 23
    invoke-static {p2, p1, v0}, Landroidx/compose/material3/dx;->i(Lc0/j2;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;

    .line 26
    move-result-object p1

    .line 27
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 30
    move-result p2

    .line 31
    if-eqz p2, :cond_1

    .line 33
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 36
    :cond_1
    return-object p1
.end method

.method public final N()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/ju;->d:F

    .line 3
    return v0
.end method

.method public final P(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;
    .locals 3
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getFullScreenShape"
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, -0x1

    .line 8
    const-string v1, "androidx.compose.material3.SearchBarDefaults.<get-fullScreenShape> (SearchBar.kt:1043)"

    .line 10
    const v2, -0x77cd8077

    .line 13
    invoke-static {v2, p2, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p2, Lc0/h2;->a:Lc0/h2;

    .line 18
    invoke-virtual {p2}, Lc0/h2;->f()Lc0/j2;

    .line 21
    move-result-object p2

    .line 22
    const/4 v0, 0x6

    .line 23
    invoke-static {p2, p1, v0}, Landroidx/compose/material3/dx;->i(Lc0/j2;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;

    .line 26
    move-result-object p1

    .line 27
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 30
    move-result p2

    .line 31
    if-eqz p2, :cond_1

    .line 33
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 36
    :cond_1
    return-object p1
.end method

.method public final Q(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/qa;
    .locals 3
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getFullScreenWindowInsets"
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, -0x1

    .line 8
    const-string v1, "androidx.compose.material3.SearchBarDefaults.<get-fullScreenWindowInsets> (SearchBar.kt:1059)"

    .line 10
    const v2, -0x68052b48

    .line 13
    invoke-static {v2, p2, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p2, Landroidx/compose/foundation/layout/qa;->a:Landroidx/compose/foundation/layout/qa$a;

    .line 18
    const/4 v0, 0x6

    .line 19
    invoke-static {p2, p1, v0}, Landroidx/compose/foundation/layout/jc;->A(Landroidx/compose/foundation/layout/qa$a;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/qa;

    .line 22
    move-result-object p1

    .line 23
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 26
    move-result p2

    .line 27
    if-eqz p2, :cond_1

    .line 29
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 32
    :cond_1
    return-object p1
.end method

.method public final R()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/ju;->e:F

    .line 3
    return v0
.end method

.method public final S(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;
    .locals 3
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getInputFieldShape"
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, -0x1

    .line 8
    const-string v1, "androidx.compose.material3.SearchBarDefaults.<get-inputFieldShape> (SearchBar.kt:1039)"

    .line 10
    const v2, -0x6988c70d

    .line 13
    invoke-static {v2, p2, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p2, Lc0/g2;->a:Lc0/g2;

    .line 18
    invoke-virtual {p2}, Lc0/g2;->f()Lc0/j2;

    .line 21
    move-result-object p2

    .line 22
    const/4 v0, 0x6

    .line 23
    invoke-static {p2, p1, v0}, Landroidx/compose/material3/dx;->i(Lc0/j2;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;

    .line 26
    move-result-object p1

    .line 27
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 30
    move-result p2

    .line 31
    if-eqz p2, :cond_1

    .line 33
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 36
    :cond_1
    return-object p1
.end method

.method public final T()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/ju;->c:F

    .line 3
    return v0
.end method

.method public final U()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/ju;->b:F

    .line 3
    return v0
.end method

.method public final V(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/qa;
    .locals 3
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getWindowInsets"
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, -0x1

    .line 8
    const-string v1, "androidx.compose.material3.SearchBarDefaults.<get-windowInsets> (SearchBar.kt:1053)"

    .line 10
    const v2, -0x6b0ba792

    .line 13
    invoke-static {v2, p2, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p2, Landroidx/compose/foundation/layout/qa;->a:Landroidx/compose/foundation/layout/qa$a;

    .line 18
    const/4 v0, 0x6

    .line 19
    invoke-static {p2, p1, v0}, Landroidx/compose/material3/internal/o3;->a(Landroidx/compose/foundation/layout/qa$a;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/qa;

    .line 22
    move-result-object p1

    .line 23
    sget-object p2, Landroidx/compose/foundation/layout/cc;->b:Landroidx/compose/foundation/layout/cc$a;

    .line 25
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    invoke-static {}, Landroidx/compose/foundation/layout/cc;->g()I

    .line 31
    move-result v0

    .line 32
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    invoke-static {}, Landroidx/compose/foundation/layout/cc;->k()I

    .line 38
    move-result p2

    .line 39
    or-int/2addr p2, v0

    .line 40
    invoke-static {p1, p2}, Landroidx/compose/foundation/layout/ya;->k(Landroidx/compose/foundation/layout/qa;I)Landroidx/compose/foundation/layout/qa;

    .line 43
    move-result-object p1

    .line 44
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 47
    move-result p2

    .line 48
    if-eqz p2, :cond_1

    .line 50
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 53
    :cond_1
    return-object p1
.end method

.method public final synthetic W(JJJLandroidx/compose/foundation/text/selection/v5;JJJJJJJJLandroidx/compose/runtime/h0;III)Landroidx/compose/material3/j40;
    .locals 52
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Maintained for binary compatibility"
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p24

    .line 3
    move/from16 v1, p25

    .line 5
    move/from16 v2, p26

    .line 7
    move/from16 v3, p27

    .line 9
    and-int/lit8 v4, v3, 0x1

    .line 11
    const/4 v5, 0x6

    .line 12
    if-eqz v4, :cond_0

    .line 14
    sget-object v4, Lc0/g2;->a:Lc0/g2;

    .line 16
    invoke-virtual {v4}, Lc0/g2;->i()Lc0/u;

    .line 19
    move-result-object v4

    .line 20
    invoke-static {v4, v0, v5}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    .line 23
    move-result-wide v6

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move-wide/from16 v6, p1

    .line 27
    :goto_0
    and-int/lit8 v4, v3, 0x2

    .line 29
    if-eqz v4, :cond_1

    .line 31
    sget-object v4, Lc0/v0;->a:Lc0/v0;

    .line 33
    invoke-virtual {v4}, Lc0/v0;->k()Lc0/u;

    .line 36
    move-result-object v8

    .line 37
    invoke-static {v8, v0, v5}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    .line 40
    move-result-wide v9

    .line 41
    invoke-virtual {v4}, Lc0/v0;->l()F

    .line 44
    move-result v11

    .line 45
    const/16 v15, 0xe

    .line 47
    const/16 v16, 0x0

    .line 49
    const/4 v12, 0x0

    .line 50
    const/4 v13, 0x0

    .line 51
    const/4 v14, 0x0

    .line 52
    invoke-static/range {v9 .. v16}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 55
    move-result-wide v8

    .line 56
    goto :goto_1

    .line 57
    :cond_1
    move-wide/from16 v8, p3

    .line 59
    :goto_1
    and-int/lit8 v4, v3, 0x4

    .line 61
    if-eqz v4, :cond_2

    .line 63
    sget-object v4, Lc0/v0;->a:Lc0/v0;

    .line 65
    invoke-virtual {v4}, Lc0/v0;->c()Lc0/u;

    .line 68
    move-result-object v4

    .line 69
    invoke-static {v4, v0, v5}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    .line 72
    move-result-wide v10

    .line 73
    goto :goto_2

    .line 74
    :cond_2
    move-wide/from16 v10, p5

    .line 76
    :goto_2
    and-int/lit8 v4, v3, 0x8

    .line 78
    if-eqz v4, :cond_3

    .line 80
    invoke-static {}, Landroidx/compose/foundation/text/selection/x5;->c()Landroidx/compose/runtime/g6;

    .line 83
    move-result-object v4

    .line 84
    invoke-interface {v0, v4}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 87
    move-result-object v4

    .line 88
    check-cast v4, Landroidx/compose/foundation/text/selection/v5;

    .line 90
    goto :goto_3

    .line 91
    :cond_3
    move-object/from16 v4, p7

    .line 93
    :goto_3
    and-int/lit8 v12, v3, 0x10

    .line 95
    if-eqz v12, :cond_4

    .line 97
    sget-object v12, Lc0/g2;->a:Lc0/g2;

    .line 99
    invoke-virtual {v12}, Lc0/g2;->k()Lc0/u;

    .line 102
    move-result-object v12

    .line 103
    invoke-static {v12, v0, v5}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    .line 106
    move-result-wide v12

    .line 107
    goto :goto_4

    .line 108
    :cond_4
    move-wide/from16 v12, p8

    .line 110
    :goto_4
    and-int/lit8 v14, v3, 0x20

    .line 112
    if-eqz v14, :cond_5

    .line 114
    sget-object v14, Lc0/g2;->a:Lc0/g2;

    .line 116
    invoke-virtual {v14}, Lc0/g2;->k()Lc0/u;

    .line 119
    move-result-object v14

    .line 120
    invoke-static {v14, v0, v5}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    .line 123
    move-result-wide v14

    .line 124
    goto :goto_5

    .line 125
    :cond_5
    move-wide/from16 v14, p10

    .line 127
    :goto_5
    and-int/lit8 v16, v3, 0x40

    .line 129
    if-eqz v16, :cond_6

    .line 131
    sget-object v16, Lc0/v0;->a:Lc0/v0;

    .line 133
    move-object/from16 p1, v4

    .line 135
    invoke-virtual/range {v16 .. v16}, Lc0/v0;->o()Lc0/u;

    .line 138
    move-result-object v4

    .line 139
    invoke-static {v4, v0, v5}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    .line 142
    move-result-wide v17

    .line 143
    invoke-virtual/range {v16 .. v16}, Lc0/v0;->p()F

    .line 146
    move-result v4

    .line 147
    const/16 v16, 0xe

    .line 149
    const/16 v19, 0x0

    .line 151
    const/16 v20, 0x0

    .line 153
    const/16 v21, 0x0

    .line 155
    const/16 v22, 0x0

    .line 157
    move/from16 p4, v4

    .line 159
    move/from16 p8, v16

    .line 161
    move-wide/from16 p2, v17

    .line 163
    move-object/from16 p9, v19

    .line 165
    move/from16 p5, v20

    .line 167
    move/from16 p6, v21

    .line 169
    move/from16 p7, v22

    .line 171
    invoke-static/range {p2 .. p9}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 174
    move-result-wide v16

    .line 175
    goto :goto_6

    .line 176
    :cond_6
    move-object/from16 p1, v4

    .line 178
    move-wide/from16 v16, p12

    .line 180
    :goto_6
    and-int/lit16 v4, v3, 0x80

    .line 182
    if-eqz v4, :cond_7

    .line 184
    sget-object v4, Lc0/g2;->a:Lc0/g2;

    .line 186
    invoke-virtual {v4}, Lc0/g2;->o()Lc0/u;

    .line 189
    move-result-object v4

    .line 190
    invoke-static {v4, v0, v5}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    .line 193
    move-result-wide v18

    .line 194
    goto :goto_7

    .line 195
    :cond_7
    move-wide/from16 v18, p14

    .line 197
    :goto_7
    and-int/lit16 v4, v3, 0x100

    .line 199
    if-eqz v4, :cond_8

    .line 201
    sget-object v4, Lc0/g2;->a:Lc0/g2;

    .line 203
    invoke-virtual {v4}, Lc0/g2;->o()Lc0/u;

    .line 206
    move-result-object v4

    .line 207
    invoke-static {v4, v0, v5}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    .line 210
    move-result-wide v20

    .line 211
    goto :goto_8

    .line 212
    :cond_8
    move-wide/from16 v20, p16

    .line 214
    :goto_8
    and-int/lit16 v4, v3, 0x200

    .line 216
    if-eqz v4, :cond_9

    .line 218
    sget-object v4, Lc0/v0;->a:Lc0/v0;

    .line 220
    move-object/from16 p2, v4

    .line 222
    invoke-virtual/range {p2 .. p2}, Lc0/v0;->s()Lc0/u;

    .line 225
    move-result-object v4

    .line 226
    invoke-static {v4, v0, v5}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    .line 229
    move-result-wide v22

    .line 230
    invoke-virtual/range {p2 .. p2}, Lc0/v0;->t()F

    .line 233
    move-result v4

    .line 234
    const/16 v24, 0xe

    .line 236
    const/16 v25, 0x0

    .line 238
    const/16 v26, 0x0

    .line 240
    const/16 v27, 0x0

    .line 242
    const/16 v28, 0x0

    .line 244
    move/from16 p5, v4

    .line 246
    move-wide/from16 p3, v22

    .line 248
    move/from16 p9, v24

    .line 250
    move-object/from16 p10, v25

    .line 252
    move/from16 p6, v26

    .line 254
    move/from16 p7, v27

    .line 256
    move/from16 p8, v28

    .line 258
    invoke-static/range {p3 .. p10}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 261
    move-result-wide v22

    .line 262
    goto :goto_9

    .line 263
    :cond_9
    move-wide/from16 v22, p18

    .line 265
    :goto_9
    and-int/lit16 v4, v3, 0x400

    .line 267
    if-eqz v4, :cond_a

    .line 269
    sget-object v4, Lc0/g2;->a:Lc0/g2;

    .line 271
    invoke-virtual {v4}, Lc0/g2;->m()Lc0/u;

    .line 274
    move-result-object v4

    .line 275
    invoke-static {v4, v0, v5}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    .line 278
    move-result-wide v24

    .line 279
    goto :goto_a

    .line 280
    :cond_a
    move-wide/from16 v24, p20

    .line 282
    :goto_a
    and-int/lit16 v3, v3, 0x800

    .line 284
    if-eqz v3, :cond_b

    .line 286
    sget-object v3, Lc0/v0;->a:Lc0/v0;

    .line 288
    invoke-virtual {v3}, Lc0/v0;->k()Lc0/u;

    .line 291
    move-result-object v4

    .line 292
    invoke-static {v4, v0, v5}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    .line 295
    move-result-wide v26

    .line 296
    invoke-virtual {v3}, Lc0/v0;->l()F

    .line 299
    move-result v3

    .line 300
    const/16 v4, 0xe

    .line 302
    const/16 v28, 0x0

    .line 304
    const/16 v29, 0x0

    .line 306
    const/16 v30, 0x0

    .line 308
    const/16 v31, 0x0

    .line 310
    move/from16 p4, v3

    .line 312
    move/from16 p8, v4

    .line 314
    move-wide/from16 p2, v26

    .line 316
    move-object/from16 p9, v28

    .line 318
    move/from16 p5, v29

    .line 320
    move/from16 p6, v30

    .line 322
    move/from16 p7, v31

    .line 324
    invoke-static/range {p2 .. p9}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 327
    move-result-wide v3

    .line 328
    move-wide/from16 v27, v3

    .line 330
    goto :goto_b

    .line 331
    :cond_b
    move-wide/from16 v27, p22

    .line 333
    :goto_b
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 336
    move-result v3

    .line 337
    if-eqz v3, :cond_c

    .line 339
    const v3, 0x6dd3292a

    .line 342
    const-string v4, "androidx.compose.material3.SearchBarDefaults.inputFieldColors (SearchBar.kt:1854)"

    .line 344
    invoke-static {v3, v1, v2, v4}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 347
    :cond_c
    and-int/lit8 v3, v1, 0xe

    .line 349
    shl-int/lit8 v4, v1, 0x3

    .line 351
    and-int/lit8 v26, v4, 0x70

    .line 353
    or-int v3, v3, v26

    .line 355
    move/from16 v26, v5

    .line 357
    and-int/lit16 v5, v4, 0x380

    .line 359
    or-int/2addr v3, v5

    .line 360
    and-int/lit16 v5, v4, 0x1c00

    .line 362
    or-int/2addr v3, v5

    .line 363
    const v5, 0xe000

    .line 366
    and-int/2addr v5, v4

    .line 367
    or-int/2addr v3, v5

    .line 368
    const/high16 v5, 0x70000

    .line 370
    and-int/2addr v5, v4

    .line 371
    or-int/2addr v3, v5

    .line 372
    const/high16 v5, 0x380000

    .line 374
    and-int/2addr v5, v4

    .line 375
    or-int/2addr v3, v5

    .line 376
    const/high16 v5, 0x1c00000

    .line 378
    and-int/2addr v5, v4

    .line 379
    or-int/2addr v3, v5

    .line 380
    const/high16 v5, 0xe000000

    .line 382
    and-int/2addr v5, v4

    .line 383
    or-int/2addr v3, v5

    .line 384
    const/high16 v5, 0x70000000

    .line 386
    and-int/2addr v4, v5

    .line 387
    or-int v48, v3, v4

    .line 389
    shr-int/lit8 v1, v1, 0x1b

    .line 391
    and-int/lit8 v1, v1, 0xe

    .line 393
    shl-int/lit8 v3, v2, 0x3

    .line 395
    and-int/lit8 v4, v3, 0x70

    .line 397
    or-int/2addr v1, v4

    .line 398
    shl-int/lit8 v2, v2, 0x6

    .line 400
    and-int/lit16 v4, v2, 0x380

    .line 402
    or-int/2addr v1, v4

    .line 403
    and-int/lit16 v2, v2, 0x1c00

    .line 405
    or-int v49, v1, v2

    .line 407
    and-int/lit16 v1, v3, 0x1c00

    .line 409
    const v51, 0x7fc000

    .line 412
    const-wide/16 v29, 0x0

    .line 414
    const-wide/16 v31, 0x0

    .line 416
    const-wide/16 v33, 0x0

    .line 418
    const-wide/16 v35, 0x0

    .line 420
    const-wide/16 v37, 0x0

    .line 422
    const-wide/16 v39, 0x0

    .line 424
    const-wide/16 v41, 0x0

    .line 426
    const-wide/16 v43, 0x0

    .line 428
    const-wide/16 v45, 0x0

    .line 430
    move-wide v4, v6

    .line 431
    move-wide v2, v6

    .line 432
    move-wide v6, v8

    .line 433
    move-wide v8, v10

    .line 434
    move-wide v11, v12

    .line 435
    move-wide v13, v14

    .line 436
    move-wide/from16 v15, v16

    .line 438
    move-wide/from16 v17, v18

    .line 440
    move-wide/from16 v19, v20

    .line 442
    move-wide/from16 v21, v22

    .line 444
    move-wide/from16 v23, v24

    .line 446
    move-wide/from16 v25, v23

    .line 448
    move-object/from16 v10, p1

    .line 450
    move-object/from16 v47, v0

    .line 452
    move/from16 v50, v1

    .line 454
    move-object/from16 v1, p0

    .line 456
    invoke-virtual/range {v1 .. v51}, Landroidx/compose/material3/ju;->Y(JJJJLandroidx/compose/foundation/text/selection/v5;JJJJJJJJJJJJJJJJJJLandroidx/compose/runtime/h0;IIII)Landroidx/compose/material3/j40;

    .line 459
    move-result-object v0

    .line 460
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 463
    move-result v1

    .line 464
    if-eqz v1, :cond_d

    .line 466
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 469
    :cond_d
    return-object v0
.end method

.method public final synthetic X(JJJJLandroidx/compose/foundation/text/selection/v5;JJJJJJJJJLandroidx/compose/runtime/h0;III)Landroidx/compose/material3/j40;
    .locals 58
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Maintained for binary compatibility"
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p28

    .line 3
    move/from16 v1, p29

    .line 5
    move/from16 v2, p30

    .line 7
    move/from16 v3, p31

    .line 9
    and-int/lit8 v4, v3, 0x1

    .line 11
    const/4 v5, 0x6

    .line 12
    if-eqz v4, :cond_0

    .line 14
    sget-object v4, Lc0/g2;->a:Lc0/g2;

    .line 16
    invoke-virtual {v4}, Lc0/g2;->i()Lc0/u;

    .line 19
    move-result-object v4

    .line 20
    invoke-static {v4, v0, v5}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    .line 23
    move-result-wide v6

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move-wide/from16 v6, p1

    .line 27
    :goto_0
    and-int/lit8 v4, v3, 0x2

    .line 29
    if-eqz v4, :cond_1

    .line 31
    sget-object v4, Lc0/g2;->a:Lc0/g2;

    .line 33
    invoke-virtual {v4}, Lc0/g2;->i()Lc0/u;

    .line 36
    move-result-object v4

    .line 37
    invoke-static {v4, v0, v5}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    .line 40
    move-result-wide v8

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    move-wide/from16 v8, p3

    .line 44
    :goto_1
    and-int/lit8 v4, v3, 0x4

    .line 46
    if-eqz v4, :cond_2

    .line 48
    sget-object v4, Lc0/v0;->a:Lc0/v0;

    .line 50
    invoke-virtual {v4}, Lc0/v0;->k()Lc0/u;

    .line 53
    move-result-object v10

    .line 54
    invoke-static {v10, v0, v5}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    .line 57
    move-result-wide v11

    .line 58
    invoke-virtual {v4}, Lc0/v0;->l()F

    .line 61
    move-result v13

    .line 62
    const/16 v17, 0xe

    .line 64
    const/16 v18, 0x0

    .line 66
    const/4 v14, 0x0

    .line 67
    const/4 v15, 0x0

    .line 68
    const/16 v16, 0x0

    .line 70
    invoke-static/range {v11 .. v18}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 73
    move-result-wide v10

    .line 74
    goto :goto_2

    .line 75
    :cond_2
    move-wide/from16 v10, p5

    .line 77
    :goto_2
    and-int/lit8 v4, v3, 0x8

    .line 79
    if-eqz v4, :cond_3

    .line 81
    sget-object v4, Lc0/v0;->a:Lc0/v0;

    .line 83
    invoke-virtual {v4}, Lc0/v0;->c()Lc0/u;

    .line 86
    move-result-object v4

    .line 87
    invoke-static {v4, v0, v5}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    .line 90
    move-result-wide v12

    .line 91
    goto :goto_3

    .line 92
    :cond_3
    move-wide/from16 v12, p7

    .line 94
    :goto_3
    and-int/lit8 v4, v3, 0x10

    .line 96
    if-eqz v4, :cond_4

    .line 98
    invoke-static {}, Landroidx/compose/foundation/text/selection/x5;->c()Landroidx/compose/runtime/g6;

    .line 101
    move-result-object v4

    .line 102
    invoke-interface {v0, v4}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 105
    move-result-object v4

    .line 106
    check-cast v4, Landroidx/compose/foundation/text/selection/v5;

    .line 108
    goto :goto_4

    .line 109
    :cond_4
    move-object/from16 v4, p9

    .line 111
    :goto_4
    and-int/lit8 v14, v3, 0x20

    .line 113
    if-eqz v14, :cond_5

    .line 115
    sget-object v14, Lc0/g2;->a:Lc0/g2;

    .line 117
    invoke-virtual {v14}, Lc0/g2;->k()Lc0/u;

    .line 120
    move-result-object v14

    .line 121
    invoke-static {v14, v0, v5}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    .line 124
    move-result-wide v14

    .line 125
    goto :goto_5

    .line 126
    :cond_5
    move-wide/from16 v14, p10

    .line 128
    :goto_5
    and-int/lit8 v16, v3, 0x40

    .line 130
    if-eqz v16, :cond_6

    .line 132
    sget-object v16, Lc0/g2;->a:Lc0/g2;

    .line 134
    move-object/from16 p1, v4

    .line 136
    invoke-virtual/range {v16 .. v16}, Lc0/g2;->k()Lc0/u;

    .line 139
    move-result-object v4

    .line 140
    invoke-static {v4, v0, v5}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    .line 143
    move-result-wide v16

    .line 144
    goto :goto_6

    .line 145
    :cond_6
    move-object/from16 p1, v4

    .line 147
    move-wide/from16 v16, p12

    .line 149
    :goto_6
    and-int/lit16 v4, v3, 0x80

    .line 151
    if-eqz v4, :cond_7

    .line 153
    sget-object v4, Lc0/v0;->a:Lc0/v0;

    .line 155
    move-object/from16 p2, v4

    .line 157
    invoke-virtual/range {p2 .. p2}, Lc0/v0;->o()Lc0/u;

    .line 160
    move-result-object v4

    .line 161
    invoke-static {v4, v0, v5}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    .line 164
    move-result-wide v18

    .line 165
    invoke-virtual/range {p2 .. p2}, Lc0/v0;->p()F

    .line 168
    move-result v4

    .line 169
    const/16 v20, 0xe

    .line 171
    const/16 v21, 0x0

    .line 173
    const/16 v22, 0x0

    .line 175
    const/16 v23, 0x0

    .line 177
    const/16 v24, 0x0

    .line 179
    move/from16 p5, v4

    .line 181
    move-wide/from16 p3, v18

    .line 183
    move/from16 p9, v20

    .line 185
    move-object/from16 p10, v21

    .line 187
    move/from16 p6, v22

    .line 189
    move/from16 p7, v23

    .line 191
    move/from16 p8, v24

    .line 193
    invoke-static/range {p3 .. p10}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 196
    move-result-wide v18

    .line 197
    goto :goto_7

    .line 198
    :cond_7
    move-wide/from16 v18, p14

    .line 200
    :goto_7
    and-int/lit16 v4, v3, 0x100

    .line 202
    if-eqz v4, :cond_8

    .line 204
    sget-object v4, Lc0/g2;->a:Lc0/g2;

    .line 206
    invoke-virtual {v4}, Lc0/g2;->o()Lc0/u;

    .line 209
    move-result-object v4

    .line 210
    invoke-static {v4, v0, v5}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    .line 213
    move-result-wide v20

    .line 214
    goto :goto_8

    .line 215
    :cond_8
    move-wide/from16 v20, p16

    .line 217
    :goto_8
    and-int/lit16 v4, v3, 0x200

    .line 219
    if-eqz v4, :cond_9

    .line 221
    sget-object v4, Lc0/g2;->a:Lc0/g2;

    .line 223
    invoke-virtual {v4}, Lc0/g2;->o()Lc0/u;

    .line 226
    move-result-object v4

    .line 227
    invoke-static {v4, v0, v5}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    .line 230
    move-result-wide v22

    .line 231
    goto :goto_9

    .line 232
    :cond_9
    move-wide/from16 v22, p18

    .line 234
    :goto_9
    and-int/lit16 v4, v3, 0x400

    .line 236
    if-eqz v4, :cond_a

    .line 238
    sget-object v4, Lc0/v0;->a:Lc0/v0;

    .line 240
    move-object/from16 p2, v4

    .line 242
    invoke-virtual/range {p2 .. p2}, Lc0/v0;->s()Lc0/u;

    .line 245
    move-result-object v4

    .line 246
    invoke-static {v4, v0, v5}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    .line 249
    move-result-wide v24

    .line 250
    invoke-virtual/range {p2 .. p2}, Lc0/v0;->t()F

    .line 253
    move-result v4

    .line 254
    const/16 v26, 0xe

    .line 256
    const/16 v27, 0x0

    .line 258
    const/16 v28, 0x0

    .line 260
    const/16 v29, 0x0

    .line 262
    const/16 v30, 0x0

    .line 264
    move/from16 p5, v4

    .line 266
    move-wide/from16 p3, v24

    .line 268
    move/from16 p9, v26

    .line 270
    move-object/from16 p10, v27

    .line 272
    move/from16 p6, v28

    .line 274
    move/from16 p7, v29

    .line 276
    move/from16 p8, v30

    .line 278
    invoke-static/range {p3 .. p10}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 281
    move-result-wide v24

    .line 282
    goto :goto_a

    .line 283
    :cond_a
    move-wide/from16 v24, p20

    .line 285
    :goto_a
    and-int/lit16 v4, v3, 0x800

    .line 287
    if-eqz v4, :cond_b

    .line 289
    sget-object v4, Lc0/g2;->a:Lc0/g2;

    .line 291
    invoke-virtual {v4}, Lc0/g2;->m()Lc0/u;

    .line 294
    move-result-object v4

    .line 295
    invoke-static {v4, v0, v5}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    .line 298
    move-result-wide v26

    .line 299
    goto :goto_b

    .line 300
    :cond_b
    move-wide/from16 v26, p22

    .line 302
    :goto_b
    and-int/lit16 v4, v3, 0x1000

    .line 304
    if-eqz v4, :cond_c

    .line 306
    sget-object v4, Lc0/g2;->a:Lc0/g2;

    .line 308
    invoke-virtual {v4}, Lc0/g2;->m()Lc0/u;

    .line 311
    move-result-object v4

    .line 312
    invoke-static {v4, v0, v5}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    .line 315
    move-result-wide v28

    .line 316
    goto :goto_c

    .line 317
    :cond_c
    move-wide/from16 v28, p24

    .line 319
    :goto_c
    and-int/lit16 v3, v3, 0x2000

    .line 321
    if-eqz v3, :cond_d

    .line 323
    sget-object v3, Lc0/v0;->a:Lc0/v0;

    .line 325
    invoke-virtual {v3}, Lc0/v0;->k()Lc0/u;

    .line 328
    move-result-object v4

    .line 329
    invoke-static {v4, v0, v5}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    .line 332
    move-result-wide v30

    .line 333
    invoke-virtual {v3}, Lc0/v0;->l()F

    .line 336
    move-result v3

    .line 337
    const/16 v4, 0xe

    .line 339
    const/16 v32, 0x0

    .line 341
    const/16 v33, 0x0

    .line 343
    const/16 v34, 0x0

    .line 345
    const/16 v35, 0x0

    .line 347
    move/from16 p4, v3

    .line 349
    move/from16 p8, v4

    .line 351
    move-wide/from16 p2, v30

    .line 353
    move-object/from16 p9, v32

    .line 355
    move/from16 p5, v33

    .line 357
    move/from16 p6, v34

    .line 359
    move/from16 p7, v35

    .line 361
    invoke-static/range {p2 .. p9}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 364
    move-result-wide v3

    .line 365
    goto :goto_d

    .line 366
    :cond_d
    move-wide/from16 v3, p26

    .line 368
    :goto_d
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 371
    move-result v30

    .line 372
    if-eqz v30, :cond_e

    .line 374
    const v5, -0x7a19b8c4

    .line 377
    move-wide/from16 p2, v3

    .line 379
    const-string v3, "androidx.compose.material3.SearchBarDefaults.inputFieldColors (SearchBar.kt:1794)"

    .line 381
    invoke-static {v5, v1, v2, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 384
    goto :goto_e

    .line 385
    :cond_e
    move-wide/from16 p2, v3

    .line 387
    :goto_e
    sget-object v3, Lc0/v0;->a:Lc0/v0;

    .line 389
    invoke-virtual {v3}, Lc0/v0;->e0()Lc0/u;

    .line 392
    move-result-object v4

    .line 393
    const/4 v5, 0x6

    .line 394
    invoke-static {v4, v0, v5}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    .line 397
    move-result-wide v30

    .line 398
    invoke-virtual {v3}, Lc0/v0;->e0()Lc0/u;

    .line 401
    move-result-object v4

    .line 402
    invoke-static {v4, v0, v5}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    .line 405
    move-result-wide v32

    .line 406
    invoke-virtual {v3}, Lc0/v0;->e0()Lc0/u;

    .line 409
    move-result-object v4

    .line 410
    invoke-static {v4, v0, v5}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    .line 413
    move-result-wide v34

    .line 414
    invoke-virtual {v3}, Lc0/v0;->l()F

    .line 417
    move-result v4

    .line 418
    const/16 v36, 0xe

    .line 420
    const/16 v37, 0x0

    .line 422
    const/16 v38, 0x0

    .line 424
    const/16 v39, 0x0

    .line 426
    const/16 v40, 0x0

    .line 428
    move/from16 p6, v4

    .line 430
    move-wide/from16 p4, v34

    .line 432
    move/from16 p10, v36

    .line 434
    move-object/from16 p11, v37

    .line 436
    move/from16 p7, v38

    .line 438
    move/from16 p8, v39

    .line 440
    move/from16 p9, v40

    .line 442
    invoke-static/range {p4 .. p11}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 445
    move-result-wide v34

    .line 446
    invoke-virtual {v3}, Lc0/v0;->f0()Lc0/u;

    .line 449
    move-result-object v4

    .line 450
    invoke-static {v4, v0, v5}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    .line 453
    move-result-wide v36

    .line 454
    invoke-virtual {v3}, Lc0/v0;->f0()Lc0/u;

    .line 457
    move-result-object v4

    .line 458
    invoke-static {v4, v0, v5}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    .line 461
    move-result-wide v38

    .line 462
    invoke-virtual {v3}, Lc0/v0;->f0()Lc0/u;

    .line 465
    move-result-object v4

    .line 466
    invoke-static {v4, v0, v5}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    .line 469
    move-result-wide v40

    .line 470
    invoke-virtual {v3}, Lc0/v0;->l()F

    .line 473
    move-result v3

    .line 474
    const/16 v4, 0xe

    .line 476
    const/16 v42, 0x0

    .line 478
    const/16 v43, 0x0

    .line 480
    const/16 v44, 0x0

    .line 482
    const/16 v45, 0x0

    .line 484
    move/from16 p6, v3

    .line 486
    move/from16 p10, v4

    .line 488
    move-wide/from16 p4, v40

    .line 490
    move-object/from16 p11, v42

    .line 492
    move/from16 p7, v43

    .line 494
    move/from16 p8, v44

    .line 496
    move/from16 p9, v45

    .line 498
    invoke-static/range {p4 .. p11}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 501
    move-result-wide v3

    .line 502
    sget-object v40, Lc0/g2;->a:Lc0/g2;

    .line 504
    invoke-virtual/range {v40 .. v40}, Lc0/g2;->c()Lc0/u;

    .line 507
    move-result-object v1

    .line 508
    invoke-static {v1, v0, v5}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    .line 511
    move-result-wide v41

    .line 512
    invoke-virtual/range {v40 .. v40}, Lc0/g2;->c()Lc0/u;

    .line 515
    move-result-object v1

    .line 516
    invoke-static {v1, v0, v5}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    .line 519
    move-result-wide v43

    .line 520
    invoke-virtual/range {v40 .. v40}, Lc0/g2;->c()Lc0/u;

    .line 523
    move-result-object v1

    .line 524
    invoke-static {v1, v0, v5}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    .line 527
    move-result-wide v45

    .line 528
    const v1, 0x7ffffffe

    .line 531
    and-int v48, p29, v1

    .line 533
    and-int/lit16 v1, v2, 0x1ffe

    .line 535
    shr-int/lit8 v2, v2, 0x3

    .line 537
    and-int/lit16 v2, v2, 0x1c00

    .line 539
    const/16 v51, 0x0

    .line 541
    move-object/from16 v47, v0

    .line 543
    move/from16 v49, v1

    .line 545
    move/from16 v50, v2

    .line 547
    move-object/from16 v1, p0

    .line 549
    move-wide/from16 v52, v10

    .line 551
    move-object/from16 v10, p1

    .line 553
    move-wide/from16 v54, v26

    .line 555
    move-wide/from16 v56, v28

    .line 557
    move-wide/from16 v27, p2

    .line 559
    move-wide/from16 v29, v30

    .line 561
    move-wide/from16 v31, v32

    .line 563
    move-wide/from16 v33, v34

    .line 565
    move-wide/from16 v35, v36

    .line 567
    move-wide/from16 v37, v38

    .line 569
    move-wide/from16 v39, v3

    .line 571
    move-wide v2, v6

    .line 572
    move-wide v4, v8

    .line 573
    move-wide/from16 v6, v52

    .line 575
    move-wide v8, v12

    .line 576
    move-wide v11, v14

    .line 577
    move-wide/from16 v13, v16

    .line 579
    move-wide/from16 v15, v18

    .line 581
    move-wide/from16 v17, v20

    .line 583
    move-wide/from16 v19, v22

    .line 585
    move-wide/from16 v21, v24

    .line 587
    move-wide/from16 v23, v54

    .line 589
    move-wide/from16 v25, v56

    .line 591
    invoke-virtual/range {v1 .. v51}, Landroidx/compose/material3/ju;->Y(JJJJLandroidx/compose/foundation/text/selection/v5;JJJJJJJJJJJJJJJJJJLandroidx/compose/runtime/h0;IIII)Landroidx/compose/material3/j40;

    .line 594
    move-result-object v0

    .line 595
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 598
    move-result v1

    .line 599
    if-eqz v1, :cond_f

    .line 601
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 604
    :cond_f
    return-object v0
.end method

.method public final Y(JJJJLandroidx/compose/foundation/text/selection/v5;JJJJJJJJJJJJJJJJJJLandroidx/compose/runtime/h0;IIII)Landroidx/compose/material3/j40;
    .locals 97
    .param p9    # Landroidx/compose/foundation/text/selection/v5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p46    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    move-object/from16 v0, p46

    move/from16 v1, p47

    move/from16 v2, p48

    move/from16 v3, p50

    and-int/lit8 v4, v3, 0x1

    const/4 v5, 0x6

    if-eqz v4, :cond_0

    .line 1
    sget-object v4, Lc0/g2;->a:Lc0/g2;

    invoke-virtual {v4}, Lc0/g2;->i()Lc0/u;

    move-result-object v4

    invoke-static {v4, v0, v5}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    move-result-wide v6

    goto :goto_0

    :cond_0
    move-wide/from16 v6, p1

    :goto_0
    and-int/lit8 v4, v3, 0x2

    if-eqz v4, :cond_1

    .line 2
    sget-object v4, Lc0/g2;->a:Lc0/g2;

    invoke-virtual {v4}, Lc0/g2;->i()Lc0/u;

    move-result-object v4

    invoke-static {v4, v0, v5}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    move-result-wide v8

    goto :goto_1

    :cond_1
    move-wide/from16 v8, p3

    :goto_1
    and-int/lit8 v4, v3, 0x4

    if-eqz v4, :cond_2

    .line 3
    sget-object v4, Lc0/v0;->a:Lc0/v0;

    invoke-virtual {v4}, Lc0/v0;->k()Lc0/u;

    move-result-object v10

    invoke-static {v10, v0, v5}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    move-result-wide v11

    .line 4
    invoke-virtual {v4}, Lc0/v0;->l()F

    move-result v13

    const/16 v17, 0xe

    const/16 v18, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    .line 5
    invoke-static/range {v11 .. v18}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    move-result-wide v10

    goto :goto_2

    :cond_2
    move-wide/from16 v10, p5

    :goto_2
    and-int/lit8 v4, v3, 0x8

    if-eqz v4, :cond_3

    .line 6
    sget-object v4, Lc0/v0;->a:Lc0/v0;

    invoke-virtual {v4}, Lc0/v0;->c()Lc0/u;

    move-result-object v4

    invoke-static {v4, v0, v5}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    move-result-wide v12

    move-wide/from16 v18, v12

    goto :goto_3

    :cond_3
    move-wide/from16 v18, p7

    :goto_3
    and-int/lit8 v4, v3, 0x10

    if-eqz v4, :cond_4

    .line 7
    invoke-static {}, Landroidx/compose/foundation/text/selection/x5;->c()Landroidx/compose/runtime/g6;

    move-result-object v4

    .line 8
    invoke-interface {v0, v4}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroidx/compose/foundation/text/selection/v5;

    move-object/from16 v22, v4

    goto :goto_4

    :cond_4
    move-object/from16 v22, p9

    :goto_4
    and-int/lit8 v4, v3, 0x20

    if-eqz v4, :cond_5

    .line 9
    sget-object v4, Lc0/g2;->a:Lc0/g2;

    invoke-virtual {v4}, Lc0/g2;->k()Lc0/u;

    move-result-object v4

    invoke-static {v4, v0, v5}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    move-result-wide v12

    move-wide/from16 v31, v12

    goto :goto_5

    :cond_5
    move-wide/from16 v31, p10

    :goto_5
    and-int/lit8 v4, v3, 0x40

    if-eqz v4, :cond_6

    .line 10
    sget-object v4, Lc0/g2;->a:Lc0/g2;

    invoke-virtual {v4}, Lc0/g2;->k()Lc0/u;

    move-result-object v4

    invoke-static {v4, v0, v5}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    move-result-wide v12

    move-wide/from16 v33, v12

    goto :goto_6

    :cond_6
    move-wide/from16 v33, p12

    :goto_6
    and-int/lit16 v4, v3, 0x80

    if-eqz v4, :cond_7

    .line 11
    sget-object v4, Lc0/v0;->a:Lc0/v0;

    invoke-virtual {v4}, Lc0/v0;->o()Lc0/u;

    move-result-object v12

    invoke-static {v12, v0, v5}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    move-result-wide v12

    .line 12
    invoke-virtual {v4}, Lc0/v0;->p()F

    move-result v4

    const/16 v14, 0xe

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v20, 0x0

    move/from16 p3, v4

    move-wide/from16 p1, v12

    move/from16 p7, v14

    move-object/from16 p8, v15

    move/from16 p4, v16

    move/from16 p5, v17

    move/from16 p6, v20

    .line 13
    invoke-static/range {p1 .. p8}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    move-result-wide v12

    move-wide/from16 v35, v12

    goto :goto_7

    :cond_7
    move-wide/from16 v35, p14

    :goto_7
    and-int/lit16 v4, v3, 0x100

    if-eqz v4, :cond_8

    .line 14
    sget-object v4, Lc0/g2;->a:Lc0/g2;

    invoke-virtual {v4}, Lc0/g2;->o()Lc0/u;

    move-result-object v4

    invoke-static {v4, v0, v5}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    move-result-wide v12

    move-wide/from16 v39, v12

    goto :goto_8

    :cond_8
    move-wide/from16 v39, p16

    :goto_8
    and-int/lit16 v4, v3, 0x200

    if-eqz v4, :cond_9

    .line 15
    sget-object v4, Lc0/g2;->a:Lc0/g2;

    invoke-virtual {v4}, Lc0/g2;->o()Lc0/u;

    move-result-object v4

    invoke-static {v4, v0, v5}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    move-result-wide v12

    move-wide/from16 v41, v12

    goto :goto_9

    :cond_9
    move-wide/from16 v41, p18

    :goto_9
    and-int/lit16 v4, v3, 0x400

    if-eqz v4, :cond_a

    .line 16
    sget-object v4, Lc0/v0;->a:Lc0/v0;

    invoke-virtual {v4}, Lc0/v0;->s()Lc0/u;

    move-result-object v12

    invoke-static {v12, v0, v5}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    move-result-wide v12

    .line 17
    invoke-virtual {v4}, Lc0/v0;->t()F

    move-result v4

    const/16 v14, 0xe

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v20, 0x0

    move/from16 p3, v4

    move-wide/from16 p1, v12

    move/from16 p7, v14

    move-object/from16 p8, v15

    move/from16 p4, v16

    move/from16 p5, v17

    move/from16 p6, v20

    .line 18
    invoke-static/range {p1 .. p8}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    move-result-wide v12

    move-wide/from16 v43, v12

    goto :goto_a

    :cond_a
    move-wide/from16 v43, p20

    :goto_a
    and-int/lit16 v4, v3, 0x800

    if-eqz v4, :cond_b

    .line 19
    sget-object v4, Lc0/g2;->a:Lc0/g2;

    invoke-virtual {v4}, Lc0/g2;->m()Lc0/u;

    move-result-object v4

    invoke-static {v4, v0, v5}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    move-result-wide v12

    move-wide/from16 v55, v12

    goto :goto_b

    :cond_b
    move-wide/from16 v55, p22

    :goto_b
    and-int/lit16 v4, v3, 0x1000

    if-eqz v4, :cond_c

    .line 20
    sget-object v4, Lc0/g2;->a:Lc0/g2;

    invoke-virtual {v4}, Lc0/g2;->m()Lc0/u;

    move-result-object v4

    invoke-static {v4, v0, v5}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    move-result-wide v12

    move-wide/from16 v57, v12

    goto :goto_c

    :cond_c
    move-wide/from16 v57, p24

    :goto_c
    and-int/lit16 v4, v3, 0x2000

    if-eqz v4, :cond_d

    .line 21
    sget-object v4, Lc0/v0;->a:Lc0/v0;

    invoke-virtual {v4}, Lc0/v0;->k()Lc0/u;

    move-result-object v12

    invoke-static {v12, v0, v5}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    move-result-wide v12

    .line 22
    invoke-virtual {v4}, Lc0/v0;->l()F

    move-result v4

    const/16 v14, 0xe

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v20, 0x0

    move/from16 p3, v4

    move-wide/from16 p1, v12

    move/from16 p7, v14

    move-object/from16 p8, v15

    move/from16 p4, v16

    move/from16 p5, v17

    move/from16 p6, v20

    .line 23
    invoke-static/range {p1 .. p8}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    move-result-wide v12

    move-wide/from16 v59, v12

    goto :goto_d

    :cond_d
    move-wide/from16 v59, p26

    :goto_d
    and-int/lit16 v4, v3, 0x4000

    if-eqz v4, :cond_e

    .line 24
    sget-object v4, Lc0/v0;->a:Lc0/v0;

    invoke-virtual {v4}, Lc0/v0;->e0()Lc0/u;

    move-result-object v4

    invoke-static {v4, v0, v5}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    move-result-wide v12

    move-wide/from16 v71, v12

    goto :goto_e

    :cond_e
    move-wide/from16 v71, p28

    :goto_e
    const v4, 0x8000

    and-int/2addr v4, v3

    if-eqz v4, :cond_f

    .line 25
    sget-object v4, Lc0/v0;->a:Lc0/v0;

    invoke-virtual {v4}, Lc0/v0;->e0()Lc0/u;

    move-result-object v4

    invoke-static {v4, v0, v5}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    move-result-wide v12

    move-wide/from16 v73, v12

    goto :goto_f

    :cond_f
    move-wide/from16 v73, p30

    :goto_f
    const/high16 v4, 0x10000

    and-int/2addr v4, v3

    if-eqz v4, :cond_10

    .line 26
    sget-object v4, Lc0/v0;->a:Lc0/v0;

    invoke-virtual {v4}, Lc0/v0;->e0()Lc0/u;

    move-result-object v12

    invoke-static {v12, v0, v5}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    move-result-wide v12

    .line 27
    invoke-virtual {v4}, Lc0/v0;->l()F

    move-result v4

    const/16 v14, 0xe

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v20, 0x0

    move/from16 p3, v4

    move-wide/from16 p1, v12

    move/from16 p7, v14

    move-object/from16 p8, v15

    move/from16 p4, v16

    move/from16 p5, v17

    move/from16 p6, v20

    .line 28
    invoke-static/range {p1 .. p8}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    move-result-wide v12

    move-wide/from16 v75, v12

    goto :goto_10

    :cond_10
    move-wide/from16 v75, p32

    :goto_10
    const/high16 v4, 0x20000

    and-int/2addr v4, v3

    if-eqz v4, :cond_11

    .line 29
    sget-object v4, Lc0/v0;->a:Lc0/v0;

    invoke-virtual {v4}, Lc0/v0;->f0()Lc0/u;

    move-result-object v4

    invoke-static {v4, v0, v5}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    move-result-wide v12

    move-wide/from16 v79, v12

    goto :goto_11

    :cond_11
    move-wide/from16 v79, p34

    :goto_11
    const/high16 v4, 0x40000

    and-int/2addr v4, v3

    if-eqz v4, :cond_12

    .line 30
    sget-object v4, Lc0/v0;->a:Lc0/v0;

    invoke-virtual {v4}, Lc0/v0;->f0()Lc0/u;

    move-result-object v4

    invoke-static {v4, v0, v5}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    move-result-wide v12

    move-wide/from16 v81, v12

    goto :goto_12

    :cond_12
    move-wide/from16 v81, p36

    :goto_12
    const/high16 v4, 0x80000

    and-int/2addr v4, v3

    if-eqz v4, :cond_13

    .line 31
    sget-object v4, Lc0/v0;->a:Lc0/v0;

    invoke-virtual {v4}, Lc0/v0;->f0()Lc0/u;

    move-result-object v12

    invoke-static {v12, v0, v5}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    move-result-wide v12

    .line 32
    invoke-virtual {v4}, Lc0/v0;->l()F

    move-result v4

    const/16 v14, 0xe

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v20, 0x0

    move/from16 p3, v4

    move-wide/from16 p1, v12

    move/from16 p7, v14

    move-object/from16 p8, v15

    move/from16 p4, v16

    move/from16 p5, v17

    move/from16 p6, v20

    .line 33
    invoke-static/range {p1 .. p8}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    move-result-wide v12

    move-wide/from16 v83, v12

    goto :goto_13

    :cond_13
    move-wide/from16 v83, p38

    :goto_13
    const/high16 v4, 0x100000

    and-int/2addr v4, v3

    if-eqz v4, :cond_14

    .line 34
    sget-object v4, Lc0/g2;->a:Lc0/g2;

    invoke-virtual {v4}, Lc0/g2;->c()Lc0/u;

    move-result-object v4

    invoke-static {v4, v0, v5}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    move-result-wide v12

    goto :goto_14

    :cond_14
    move-wide/from16 v12, p40

    :goto_14
    const/high16 v4, 0x200000

    and-int/2addr v4, v3

    if-eqz v4, :cond_15

    .line 35
    sget-object v4, Lc0/g2;->a:Lc0/g2;

    invoke-virtual {v4}, Lc0/g2;->c()Lc0/u;

    move-result-object v4

    invoke-static {v4, v0, v5}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    move-result-wide v14

    goto :goto_15

    :cond_15
    move-wide/from16 v14, p42

    :goto_15
    const/high16 v4, 0x400000

    and-int/2addr v3, v4

    if-eqz v3, :cond_16

    .line 36
    sget-object v3, Lc0/g2;->a:Lc0/g2;

    invoke-virtual {v3}, Lc0/g2;->c()Lc0/u;

    move-result-object v3

    invoke-static {v3, v0, v5}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    move-result-wide v3

    goto :goto_16

    :cond_16
    move-wide/from16 v3, p44

    :goto_16
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    move-result v5

    if-eqz v5, :cond_17

    const v5, -0x77377c33

    const-string v0, "androidx.compose.material3.SearchBarDefaults.inputFieldColors (SearchBar.kt:1220)"

    invoke-static {v5, v1, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 37
    :cond_17
    sget-object v0, Landroidx/compose/material3/n40;->a:Landroidx/compose/material3/n40;

    and-int/lit16 v5, v1, 0x3fe

    shl-int/lit8 v16, p49, 0xc

    const v17, 0xe000

    and-int v17, v16, v17

    or-int v5, v5, v17

    const/high16 v17, 0x70000

    and-int v20, v16, v17

    or-int v5, v5, v20

    const/high16 v20, 0x380000

    and-int v16, v16, v20

    or-int v5, v5, v16

    shl-int/lit8 v16, v1, 0xf

    const/high16 v21, 0xe000000

    and-int v16, v16, v21

    or-int v88, v5, v16

    shr-int/lit8 v5, v1, 0xc

    and-int/lit8 v5, v5, 0xe

    and-int v16, v1, v17

    or-int v5, v5, v16

    and-int v16, v1, v20

    or-int v5, v5, v16

    const/high16 v16, 0x1c00000

    and-int v17, v1, v16

    or-int v5, v5, v17

    shl-int/lit8 v17, v1, 0x3

    const/high16 v20, 0x70000000

    and-int v17, v17, v20

    or-int v89, v5, v17

    shr-int/lit8 v1, v1, 0x1b

    and-int/lit8 v1, v1, 0xe

    shl-int/lit8 v5, v2, 0x3

    and-int/lit8 v17, v5, 0x70

    or-int v1, v1, v17

    shl-int/lit8 v17, v2, 0x12

    and-int v16, v17, v16

    or-int v1, v1, v16

    and-int v16, v17, v21

    or-int v1, v1, v16

    and-int v16, v17, v20

    or-int v90, v1, v16

    const/high16 v1, 0x1ff0000

    and-int/2addr v1, v5

    shl-int/lit8 v5, v2, 0x6

    and-int v5, v5, v20

    or-int v91, v1, v5

    shr-int/lit8 v1, v2, 0x18

    and-int/lit8 v2, v1, 0xe

    or-int/lit16 v2, v2, 0xc00

    and-int/lit8 v1, v1, 0x70

    or-int v92, v2, v1

    const v93, 0x47c47a88

    const/16 v94, 0x88f

    move-wide/from16 v95, v14

    move-wide v14, v3

    move-wide v2, v6

    move-wide v6, v10

    move-wide v10, v12

    move-wide/from16 v12, v95

    move-wide v4, v8

    const-wide/16 v8, 0x0

    const-wide/16 v16, 0x0

    const-wide/16 v20, 0x0

    const-wide/16 v23, 0x0

    const-wide/16 v25, 0x0

    const-wide/16 v27, 0x0

    const-wide/16 v29, 0x0

    const-wide/16 v37, 0x0

    const-wide/16 v45, 0x0

    const-wide/16 v47, 0x0

    const-wide/16 v49, 0x0

    const-wide/16 v51, 0x0

    const-wide/16 v53, 0x0

    const-wide/16 v61, 0x0

    const-wide/16 v63, 0x0

    const-wide/16 v65, 0x0

    const-wide/16 v67, 0x0

    const-wide/16 v69, 0x0

    const-wide/16 v77, 0x0

    const-wide/16 v85, 0x0

    move-object/from16 v87, p46

    move-object v1, v0

    invoke-virtual/range {v1 .. v94}, Landroidx/compose/material3/n40;->k(JJJJJJJJJJLandroidx/compose/foundation/text/selection/v5;JJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJLandroidx/compose/runtime/h0;IIIIIII)Landroidx/compose/material3/j40;

    move-result-object v0

    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    move-result v1

    if-eqz v1, :cond_18

    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    :cond_18
    return-object v0
.end method

.method public final p(Landroidx/compose/foundation/text/input/q;Landroidx/compose/material3/xv;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZZLandroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/text/input/c;Landroidx/compose/foundation/text/input/h;Landroidx/compose/foundation/m6;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/j40;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;III)V
    .locals 81
    .param p1    # Landroidx/compose/foundation/text/input/q;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/material3/xv;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/ui/text/v4;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p8    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p9    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p10    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p11    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p12    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p13    # Landroidx/compose/foundation/text/input/c;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p14    # Landroidx/compose/foundation/text/input/h;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p15    # Landroidx/compose/foundation/m6;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p16    # Landroidx/compose/ui/graphics/j5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p17    # Landroidx/compose/material3/j40;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p18    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p19    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/material3/af;
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/text/input/q;",
            "Landroidx/compose/material3/xv;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/String;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/g0;",
            "ZZ",
            "Landroidx/compose/ui/text/v4;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/foundation/text/input/c;",
            "Landroidx/compose/foundation/text/input/h;",
            "Landroidx/compose/foundation/m6;",
            "Landroidx/compose/ui/graphics/j5;",
            "Landroidx/compose/material3/j40;",
            "Landroidx/compose/foundation/interaction/j;",
            "Landroidx/compose/runtime/h0;",
            "III)V"
        }
    .end annotation

    .prologue
    move-object/from16 v1, p0

    move-object/from16 v0, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    move/from16 v4, p20

    move/from16 v5, p21

    move/from16 v6, p22

    const v7, 0x2d41c906

    move-object/from16 v8, p19

    .line 1
    invoke-interface {v8, v7}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    move-result-object v15

    and-int/lit8 v8, v6, 0x1

    if-eqz v8, :cond_0

    or-int/lit8 v8, v4, 0x6

    goto :goto_1

    :cond_0
    and-int/lit8 v8, v4, 0x6

    if-nez v8, :cond_2

    invoke-interface {v15, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_1

    const/4 v8, 0x4

    goto :goto_0

    :cond_1
    const/4 v8, 0x2

    :goto_0
    or-int/2addr v8, v4

    goto :goto_1

    :cond_2
    move v8, v4

    :goto_1
    and-int/lit8 v11, v6, 0x2

    if-eqz v11, :cond_3

    or-int/lit8 v8, v8, 0x30

    goto :goto_3

    :cond_3
    and-int/lit8 v11, v4, 0x30

    if-nez v11, :cond_5

    invoke-interface {v15, v2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_4

    const/16 v11, 0x20

    goto :goto_2

    :cond_4
    const/16 v11, 0x10

    :goto_2
    or-int/2addr v8, v11

    :cond_5
    :goto_3
    and-int/lit8 v11, v6, 0x4

    if-eqz v11, :cond_6

    or-int/lit16 v8, v8, 0x180

    goto :goto_5

    :cond_6
    and-int/lit16 v11, v4, 0x180

    if-nez v11, :cond_8

    invoke-interface {v15, v3}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_7

    const/16 v11, 0x100

    goto :goto_4

    :cond_7
    const/16 v11, 0x80

    :goto_4
    or-int/2addr v8, v11

    :cond_8
    :goto_5
    and-int/lit8 v11, v6, 0x8

    const/16 v16, 0x400

    const/16 v17, 0x800

    if-eqz v11, :cond_a

    or-int/lit16 v8, v8, 0xc00

    :cond_9
    move-object/from16 v2, p4

    goto :goto_7

    :cond_a
    and-int/lit16 v2, v4, 0xc00

    if-nez v2, :cond_9

    move-object/from16 v2, p4

    invoke-interface {v15, v2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v18

    if-eqz v18, :cond_b

    move/from16 v18, v17

    goto :goto_6

    :cond_b
    move/from16 v18, v16

    :goto_6
    or-int v8, v8, v18

    :goto_7
    and-int/lit8 v18, v6, 0x10

    const/16 v19, 0x2000

    const/16 v20, 0x4000

    if-eqz v18, :cond_d

    or-int/lit16 v8, v8, 0x6000

    :cond_c
    move/from16 v7, p5

    goto :goto_9

    :cond_d
    and-int/lit16 v7, v4, 0x6000

    if-nez v7, :cond_c

    move/from16 v7, p5

    invoke-interface {v15, v7}, Landroidx/compose/runtime/h0;->P(Z)Z

    move-result v22

    if-eqz v22, :cond_e

    move/from16 v22, v20

    goto :goto_8

    :cond_e
    move/from16 v22, v19

    :goto_8
    or-int v8, v8, v22

    :goto_9
    and-int/lit8 v22, v6, 0x20

    const/high16 v23, 0x20000

    const/high16 v24, 0x30000

    const/high16 v25, 0x10000

    if-eqz v22, :cond_f

    or-int v8, v8, v24

    move/from16 v9, p6

    goto :goto_b

    :cond_f
    and-int v26, v4, v24

    move/from16 v9, p6

    if-nez v26, :cond_11

    invoke-interface {v15, v9}, Landroidx/compose/runtime/h0;->P(Z)Z

    move-result v27

    if-eqz v27, :cond_10

    move/from16 v27, v23

    goto :goto_a

    :cond_10
    move/from16 v27, v25

    :goto_a
    or-int v8, v8, v27

    :cond_11
    :goto_b
    const/high16 v27, 0x180000

    and-int v27, v4, v27

    if-nez v27, :cond_13

    and-int/lit8 v27, v6, 0x40

    move-object/from16 v10, p7

    if-nez v27, :cond_12

    invoke-interface {v15, v10}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v28

    if-eqz v28, :cond_12

    const/high16 v28, 0x100000

    goto :goto_c

    :cond_12
    const/high16 v28, 0x80000

    :goto_c
    or-int v8, v8, v28

    goto :goto_d

    :cond_13
    move-object/from16 v10, p7

    :goto_d
    and-int/lit16 v12, v6, 0x80

    const/high16 v29, 0xc00000

    if-eqz v12, :cond_14

    or-int v8, v8, v29

    move-object/from16 v13, p8

    goto :goto_f

    :cond_14
    and-int v30, v4, v29

    move-object/from16 v13, p8

    if-nez v30, :cond_16

    invoke-interface {v15, v13}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    move-result v31

    if-eqz v31, :cond_15

    const/high16 v31, 0x800000

    goto :goto_e

    :cond_15
    const/high16 v31, 0x400000

    :goto_e
    or-int v8, v8, v31

    :cond_16
    :goto_f
    and-int/lit16 v14, v6, 0x100

    const/high16 v32, 0x6000000

    if-eqz v14, :cond_17

    or-int v8, v8, v32

    move-object/from16 v2, p9

    goto :goto_11

    :cond_17
    and-int v33, v4, v32

    move-object/from16 v2, p9

    if-nez v33, :cond_19

    invoke-interface {v15, v2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    move-result v33

    if-eqz v33, :cond_18

    const/high16 v33, 0x4000000

    goto :goto_10

    :cond_18
    const/high16 v33, 0x2000000

    :goto_10
    or-int v8, v8, v33

    :cond_19
    :goto_11
    and-int/lit16 v2, v6, 0x200

    const/high16 v33, 0x30000000

    if-eqz v2, :cond_1b

    or-int v8, v8, v33

    :cond_1a
    move/from16 v33, v2

    move-object/from16 v2, p10

    goto :goto_13

    :cond_1b
    and-int v33, v4, v33

    if-nez v33, :cond_1a

    move/from16 v33, v2

    move-object/from16 v2, p10

    invoke-interface {v15, v2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    move-result v34

    if-eqz v34, :cond_1c

    const/high16 v34, 0x20000000

    goto :goto_12

    :cond_1c
    const/high16 v34, 0x10000000

    :goto_12
    or-int v8, v8, v34

    :goto_13
    and-int/lit16 v2, v6, 0x400

    if-eqz v2, :cond_1d

    or-int/lit8 v26, v5, 0x6

    move/from16 v34, v2

    move-object/from16 v2, p11

    goto :goto_15

    :cond_1d
    and-int/lit8 v34, v5, 0x6

    if-nez v34, :cond_1f

    move/from16 v34, v2

    move-object/from16 v2, p11

    invoke-interface {v15, v2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    move-result v35

    if-eqz v35, :cond_1e

    const/16 v26, 0x4

    goto :goto_14

    :cond_1e
    const/16 v26, 0x2

    :goto_14
    or-int v26, v5, v26

    goto :goto_15

    :cond_1f
    move/from16 v34, v2

    move-object/from16 v2, p11

    move/from16 v26, v5

    :goto_15
    and-int/lit16 v2, v6, 0x800

    if-eqz v2, :cond_20

    or-int/lit8 v26, v26, 0x30

    move/from16 v35, v2

    :goto_16
    move/from16 v2, v26

    goto :goto_18

    :cond_20
    and-int/lit8 v35, v5, 0x30

    if-nez v35, :cond_22

    move/from16 v35, v2

    move-object/from16 v2, p12

    invoke-interface {v15, v2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    move-result v36

    if-eqz v36, :cond_21

    const/16 v28, 0x20

    goto :goto_17

    :cond_21
    const/16 v28, 0x10

    :goto_17
    or-int v26, v26, v28

    goto :goto_16

    :cond_22
    move/from16 v35, v2

    move-object/from16 v2, p12

    goto :goto_16

    :goto_18
    and-int/lit16 v3, v6, 0x1000

    if-eqz v3, :cond_23

    or-int/lit16 v2, v2, 0x180

    goto :goto_1b

    :cond_23
    move/from16 v26, v2

    and-int/lit16 v2, v5, 0x180

    if-nez v2, :cond_25

    move-object/from16 v2, p13

    invoke-interface {v15, v2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v28

    if-eqz v28, :cond_24

    const/16 v31, 0x100

    goto :goto_19

    :cond_24
    const/16 v31, 0x80

    :goto_19
    or-int v26, v26, v31

    :goto_1a
    move/from16 v2, v26

    goto :goto_1b

    :cond_25
    move-object/from16 v2, p13

    goto :goto_1a

    :goto_1b
    move/from16 v26, v3

    and-int/lit16 v3, v6, 0x2000

    if-eqz v3, :cond_27

    or-int/lit16 v2, v2, 0xc00

    move/from16 v28, v2

    :cond_26
    move-object/from16 v2, p14

    goto :goto_1c

    :cond_27
    move/from16 v28, v2

    and-int/lit16 v2, v5, 0xc00

    if-nez v2, :cond_26

    move-object/from16 v2, p14

    invoke-interface {v15, v2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v31

    if-eqz v31, :cond_28

    move/from16 v16, v17

    :cond_28
    or-int v16, v28, v16

    move/from16 v28, v16

    :goto_1c
    and-int/lit16 v2, v5, 0x6000

    if-nez v2, :cond_2b

    and-int/lit16 v2, v6, 0x4000

    if-nez v2, :cond_29

    move-object/from16 v2, p15

    invoke-interface {v15, v2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_2a

    move/from16 v19, v20

    goto :goto_1d

    :cond_29
    move-object/from16 v2, p15

    :cond_2a
    :goto_1d
    or-int v28, v28, v19

    goto :goto_1e

    :cond_2b
    move-object/from16 v2, p15

    :goto_1e
    and-int v16, v5, v24

    const v17, 0x8000

    if-nez v16, :cond_2d

    and-int v16, v6, v17

    move-object/from16 v2, p16

    if-nez v16, :cond_2c

    invoke-interface {v15, v2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_2c

    move/from16 v16, v23

    goto :goto_1f

    :cond_2c
    move/from16 v16, v25

    :goto_1f
    or-int v28, v28, v16

    goto :goto_20

    :cond_2d
    move-object/from16 v2, p16

    :goto_20
    const/high16 v16, 0x180000

    and-int v16, v5, v16

    if-nez v16, :cond_2f

    and-int v16, v6, v25

    move-object/from16 v2, p17

    if-nez v16, :cond_2e

    invoke-interface {v15, v2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_2e

    const/high16 v16, 0x100000

    goto :goto_21

    :cond_2e
    const/high16 v16, 0x80000

    :goto_21
    or-int v28, v28, v16

    goto :goto_22

    :cond_2f
    move-object/from16 v2, p17

    :goto_22
    and-int v52, v6, v23

    if-eqz v52, :cond_30

    or-int v28, v28, v29

    move-object/from16 v2, p18

    goto :goto_24

    :cond_30
    and-int v16, v5, v29

    move-object/from16 v2, p18

    if-nez v16, :cond_32

    invoke-interface {v15, v2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_31

    const/high16 v16, 0x800000

    goto :goto_23

    :cond_31
    const/high16 v16, 0x400000

    :goto_23
    or-int v28, v28, v16

    :cond_32
    :goto_24
    const/high16 v16, 0x40000

    and-int v16, v6, v16

    if-eqz v16, :cond_33

    or-int v28, v28, v32

    goto :goto_26

    :cond_33
    and-int v16, v5, v32

    if-nez v16, :cond_35

    invoke-interface {v15, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_34

    const/high16 v16, 0x4000000

    goto :goto_25

    :cond_34
    const/high16 v16, 0x2000000

    :goto_25
    or-int v28, v28, v16

    :cond_35
    :goto_26
    const v16, 0x12492493

    and-int v2, v8, v16

    move/from16 v16, v3

    const v3, 0x12492492

    const/4 v4, 0x0

    if-ne v2, v3, :cond_37

    const v2, 0x2492493

    and-int v2, v28, v2

    const v3, 0x2492492

    if-eq v2, v3, :cond_36

    goto :goto_27

    :cond_36
    move v2, v4

    goto :goto_28

    :cond_37
    :goto_27
    const/4 v2, 0x1

    :goto_28
    and-int/lit8 v3, v8, 0x1

    invoke-interface {v15, v2, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    move-result v2

    if-eqz v2, :cond_6d

    invoke-interface {v15}, Landroidx/compose/runtime/h0;->u0()V

    and-int/lit8 v2, p20, 0x1

    const v53, -0x380001

    const/4 v3, 0x0

    if-eqz v2, :cond_3d

    invoke-interface {v15}, Landroidx/compose/runtime/h0;->H()Z

    move-result v2

    if-eqz v2, :cond_38

    goto :goto_29

    .line 2
    :cond_38
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->E()V

    and-int/lit8 v2, v6, 0x40

    if-eqz v2, :cond_39

    and-int v8, v8, v53

    :cond_39
    and-int/lit16 v2, v6, 0x4000

    if-eqz v2, :cond_3a

    const v2, -0xe001

    and-int v28, v28, v2

    :cond_3a
    and-int v2, v6, v17

    if-eqz v2, :cond_3b

    const v2, -0x70001

    and-int v28, v28, v2

    :cond_3b
    and-int v2, v6, v25

    if-eqz v2, :cond_3c

    and-int v28, v28, v53

    :cond_3c
    move-object/from16 v1, p4

    move-object/from16 v4, p9

    move-object/from16 v5, p10

    move-object/from16 v12, p11

    move-object/from16 v64, p13

    move-object/from16 v65, p14

    move-object/from16 v66, p15

    move-object/from16 v6, p16

    move-object/from16 v23, p18

    move v2, v7

    move/from16 v56, v9

    move-object v3, v10

    move-object v9, v13

    move/from16 v10, v28

    const v0, 0x2d41c906

    move-object/from16 v13, p12

    move-object/from16 v7, p17

    goto/16 :goto_3a

    :cond_3d
    :goto_29
    if-eqz v11, :cond_3e

    .line 3
    sget-object v2, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    move-object/from16 v54, v2

    goto :goto_2a

    :cond_3e
    move-object/from16 v54, p4

    :goto_2a
    if-eqz v18, :cond_3f

    const/16 v55, 0x1

    goto :goto_2b

    :cond_3f
    move/from16 v55, v7

    :goto_2b
    if-eqz v22, :cond_40

    move/from16 v56, v4

    goto :goto_2c

    :cond_40
    move/from16 v56, v9

    :goto_2c
    and-int/lit8 v2, v6, 0x40

    if-eqz v2, :cond_41

    .line 4
    invoke-static {}, Landroidx/compose/material3/q50;->I()Landroidx/compose/runtime/g6;

    move-result-object v2

    .line 5
    invoke-interface {v15, v2}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/compose/ui/text/v4;

    and-int v8, v8, v53

    move-object/from16 v57, v2

    :goto_2d
    move/from16 v58, v8

    goto :goto_2e

    :cond_41
    move-object/from16 v57, v10

    goto :goto_2d

    :goto_2e
    if-eqz v12, :cond_42

    move-object/from16 v59, v3

    goto :goto_2f

    :cond_42
    move-object/from16 v59, v13

    :goto_2f
    if-eqz v14, :cond_43

    move-object/from16 v60, v3

    goto :goto_30

    :cond_43
    move-object/from16 v60, p9

    :goto_30
    if-eqz v33, :cond_44

    move-object/from16 v61, v3

    goto :goto_31

    :cond_44
    move-object/from16 v61, p10

    :goto_31
    if-eqz v34, :cond_45

    move-object/from16 v62, v3

    goto :goto_32

    :cond_45
    move-object/from16 v62, p11

    :goto_32
    if-eqz v35, :cond_46

    move-object/from16 v63, v3

    goto :goto_33

    :cond_46
    move-object/from16 v63, p12

    :goto_33
    if-eqz v26, :cond_47

    move-object/from16 v64, v3

    goto :goto_34

    :cond_47
    move-object/from16 v64, p13

    :goto_34
    if-eqz v16, :cond_48

    move-object/from16 v65, v3

    goto :goto_35

    :cond_48
    move-object/from16 v65, p14

    :goto_35
    and-int/lit16 v2, v6, 0x4000

    if-eqz v2, :cond_49

    const/4 v2, 0x1

    .line 6
    invoke-static {v4, v15, v4, v2}, Landroidx/compose/foundation/b6;->f(ILandroidx/compose/runtime/h0;II)Landroidx/compose/foundation/m6;

    move-result-object v7

    const v8, -0xe001

    and-int v28, v28, v8

    move-object/from16 v66, v7

    goto :goto_36

    :cond_49
    const/4 v2, 0x1

    move-object/from16 v66, p15

    :goto_36
    and-int v7, v6, v17

    if-eqz v7, :cond_4a

    shr-int/lit8 v7, v28, 0x18

    and-int/lit8 v7, v7, 0xe

    .line 7
    invoke-virtual {v1, v15, v7}, Landroidx/compose/material3/ju;->S(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;

    move-result-object v7

    const v8, -0x70001

    and-int v28, v28, v8

    move-object/from16 v67, v7

    :goto_37
    move/from16 v68, v28

    goto :goto_38

    :cond_4a
    move-object/from16 v67, p16

    goto :goto_37

    :goto_38
    and-int v7, v6, v25

    if-eqz v7, :cond_4b

    shr-int/lit8 v7, v68, 0xf

    and-int/lit16 v7, v7, 0x1c00

    const/16 v48, 0x0

    const/16 v49, 0x0

    move/from16 v19, v2

    move-object v8, v3

    const-wide/16 v2, 0x0

    move v9, v4

    const-wide/16 v4, 0x0

    move/from16 v50, v7

    const-wide/16 v6, 0x0

    move-object v11, v8

    move v10, v9

    const-wide/16 v8, 0x0

    move v12, v10

    const/4 v10, 0x0

    move-object v14, v11

    move v13, v12

    const-wide/16 v11, 0x0

    move/from16 v16, v13

    move-object/from16 v17, v14

    const-wide/16 v13, 0x0

    move-object/from16 v47, v15

    move/from16 v18, v16

    const-wide/16 v15, 0x0

    move-object/from16 v22, v17

    move/from16 v20, v18

    const-wide/16 v17, 0x0

    move/from16 v23, v19

    move/from16 v24, v20

    const-wide/16 v19, 0x0

    move-object/from16 v26, v22

    const v25, 0x2d41c906

    const-wide/16 v21, 0x0

    move/from16 v28, v23

    move/from16 v29, v24

    const-wide/16 v23, 0x0

    move/from16 v31, v25

    move-object/from16 v32, v26

    const-wide/16 v25, 0x0

    move/from16 v34, v28

    const/16 v33, 0x4

    const-wide/16 v27, 0x0

    move/from16 v36, v29

    const/16 v35, 0x20

    const-wide/16 v29, 0x0

    move/from16 v37, v31

    move-object/from16 v38, v32

    const-wide/16 v31, 0x0

    move/from16 v39, v33

    move/from16 v40, v34

    const-wide/16 v33, 0x0

    move/from16 v41, v35

    move/from16 v42, v36

    const-wide/16 v35, 0x0

    move/from16 v43, v37

    move-object/from16 v44, v38

    const-wide/16 v37, 0x0

    move/from16 v45, v39

    move/from16 v46, v40

    const-wide/16 v39, 0x0

    move/from16 v51, v41

    move/from16 v69, v42

    const-wide/16 v41, 0x0

    move/from16 v70, v43

    move-object/from16 v71, v44

    const-wide/16 v43, 0x0

    move/from16 v72, v45

    move/from16 v73, v46

    const-wide/16 v45, 0x0

    move/from16 v74, v51

    const v51, 0x7fffff

    move/from16 v0, v70

    .line 8
    invoke-virtual/range {v1 .. v51}, Landroidx/compose/material3/ju;->Y(JJJJLandroidx/compose/foundation/text/selection/v5;JJJJJJJJJJJJJJJJJJLandroidx/compose/runtime/h0;IIII)Landroidx/compose/material3/j40;

    move-result-object v2

    move-object/from16 v15, v47

    and-int v1, v68, v53

    move/from16 v28, v1

    goto :goto_39

    :cond_4b
    const v0, 0x2d41c906

    move-object/from16 v2, p17

    move/from16 v28, v68

    :goto_39
    if-eqz v52, :cond_4c

    move-object v7, v2

    move/from16 v10, v28

    move-object/from16 v1, v54

    move/from16 v2, v55

    move-object/from16 v3, v57

    move/from16 v8, v58

    move-object/from16 v9, v59

    move-object/from16 v4, v60

    move-object/from16 v5, v61

    move-object/from16 v12, v62

    move-object/from16 v13, v63

    move-object/from16 v6, v67

    const/16 v23, 0x0

    goto :goto_3a

    :cond_4c
    move-object/from16 v23, p18

    move-object v7, v2

    move/from16 v10, v28

    move-object/from16 v1, v54

    move/from16 v2, v55

    move-object/from16 v3, v57

    move/from16 v8, v58

    move-object/from16 v9, v59

    move-object/from16 v4, v60

    move-object/from16 v5, v61

    move-object/from16 v12, v62

    move-object/from16 v13, v63

    move-object/from16 v6, v67

    .line 9
    :goto_3a
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->i0()V

    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    move-result v11

    if-eqz v11, :cond_4d

    const-string v11, "androidx.compose.material3.SearchBarDefaults.InputField (SearchBar.kt:1310)"

    invoke-static {v0, v8, v10, v11}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    :cond_4d
    if-nez v23, :cond_4f

    const v0, -0x6570034b

    .line 10
    invoke-interface {v15, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 11
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    move-result-object v0

    .line 12
    sget-object v11, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    invoke-virtual {v11}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    move-result-object v11

    if-ne v0, v11, :cond_4e

    .line 13
    invoke-static {}, Landroidx/compose/foundation/interaction/i;->a()Landroidx/compose/foundation/interaction/j;

    move-result-object v0

    .line 14
    invoke-interface {v15, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 15
    :cond_4e
    check-cast v0, Landroidx/compose/foundation/interaction/j;

    invoke-interface {v15}, Landroidx/compose/runtime/h0;->J()V

    :goto_3b
    const/4 v11, 0x0

    goto :goto_3c

    :cond_4f
    const v0, -0x1c0be19e

    invoke-interface {v15, v0}, Landroidx/compose/runtime/h0;->N(I)V

    invoke-interface {v15}, Landroidx/compose/runtime/h0;->J()V

    move-object/from16 v0, v23

    goto :goto_3b

    .line 16
    :goto_3c
    invoke-static {v0, v15, v11}, Landroidx/compose/foundation/interaction/d;->a(Landroidx/compose/foundation/interaction/h;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    move-result-object v14

    .line 17
    invoke-static {}, Landroidx/compose/ui/platform/o1;->n()Landroidx/compose/runtime/g6;

    move-result-object v11

    .line 18
    invoke-interface {v15, v11}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    move-result-object v11

    .line 19
    check-cast v11, Landroidx/compose/ui/focus/s;

    move-object/from16 v17, v0

    .line 20
    invoke-static {}, Landroidx/compose/ui/platform/o1;->t()Landroidx/compose/runtime/g6;

    move-result-object v0

    .line 21
    invoke-interface {v15, v0}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lr0/c;

    .line 22
    invoke-interface {v0}, Lr0/c;->b()I

    move-result v0

    sget-object v18, Lr0/a;->b:Lr0/a$a;

    invoke-virtual/range {v18 .. v18}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object/from16 p4, v9

    .line 23
    invoke-static {}, Lr0/a;->b()I

    move-result v9

    if-ne v0, v9, :cond_50

    const/4 v0, 0x1

    goto :goto_3d

    :cond_50
    const/4 v0, 0x0

    .line 24
    :goto_3d
    sget v9, Landroidx/compose/material3/qs$b;->Q:I

    move-object/from16 p5, v12

    const/4 v12, 0x0

    .line 25
    invoke-static {v9, v15, v12}, Landroidx/compose/material3/internal/m3;->b(ILandroidx/compose/runtime/h0;I)Ljava/lang/String;

    move-result-object v9

    move-object/from16 p6, v13

    .line 26
    sget v13, Landroidx/compose/material3/qs$b;->T:I

    .line 27
    invoke-static {v13, v15, v12}, Landroidx/compose/material3/internal/m3;->b(ILandroidx/compose/runtime/h0;I)Ljava/lang/String;

    move-result-object v13

    .line 28
    invoke-virtual {v3}, Landroidx/compose/ui/text/v4;->t()J

    move-result-wide v18

    const-wide/16 v20, 0x10

    cmp-long v16, v18, v20

    if-eqz v16, :cond_51

    move-wide/from16 v25, v18

    move/from16 v18, v10

    goto :goto_3e

    :cond_51
    move/from16 v18, v10

    .line 29
    invoke-static {v14}, Landroidx/compose/material3/ju;->E(Landroidx/compose/runtime/d9;)Z

    move-result v10

    invoke-virtual {v7, v2, v12, v10}, Landroidx/compose/material3/j40;->f0(ZZZ)J

    move-result-wide v19

    move-wide/from16 v25, v19

    .line 30
    :goto_3e
    new-instance v24, Landroidx/compose/ui/text/v4;

    const/16 v52, 0x0

    const/16 v53, 0x0

    const-wide/16 v27, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const-wide/16 v34, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const-wide/16 v39, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const-wide/16 v46, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const/16 v50, 0x0

    const/16 v51, 0x0

    const v54, 0xfffffe

    const/16 v55, 0x0

    invoke-direct/range {v24 .. v55}, Landroidx/compose/ui/text/v4;-><init>(JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/graphics/drawscope/i;IIJLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/b1;Landroidx/compose/ui/text/style/j;IILandroidx/compose/ui/text/style/y;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object/from16 v10, v24

    invoke-virtual {v3, v10}, Landroidx/compose/ui/text/v4;->e0(Landroidx/compose/ui/text/v4;)Landroidx/compose/ui/text/v4;

    move-result-object v24

    .line 31
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    move-result-object v10

    .line 32
    sget-object v25, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    invoke-virtual/range {v25 .. v25}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    move-result-object v12

    if-ne v10, v12, :cond_52

    .line 33
    sget-object v10, Lkotlin/coroutines/EmptyCoroutineContext;->a:Lkotlin/coroutines/EmptyCoroutineContext;

    .line 34
    invoke-static {v10, v15}, Landroidx/compose/runtime/y1;->o(Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/h0;)Lkotlinx/coroutines/r0;

    move-result-object v10

    .line 35
    invoke-interface {v15, v10}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 36
    :cond_52
    check-cast v10, Lkotlinx/coroutines/r0;

    .line 37
    invoke-interface {v15, v0}, Landroidx/compose/runtime/h0;->P(Z)Z

    move-result v12

    move-object/from16 p7, v3

    and-int/lit8 v3, v8, 0x70

    move/from16 p8, v12

    const/16 v12, 0x20

    if-ne v3, v12, :cond_53

    const/16 v19, 0x1

    goto :goto_3f

    :cond_53
    const/16 v19, 0x0

    :goto_3f
    or-int v19, p8, v19

    invoke-interface {v15, v10}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    move-result v20

    or-int v19, v19, v20

    invoke-interface {v15, v11}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    move-result v20

    or-int v19, v19, v20

    .line 38
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    move-result-object v12

    if-nez v19, :cond_55

    move/from16 v19, v2

    .line 39
    invoke-virtual/range {v25 .. v25}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    move-result-object v2

    if-ne v12, v2, :cond_54

    goto :goto_40

    :cond_54
    move-object/from16 v2, p2

    goto :goto_41

    :cond_55
    move/from16 v19, v2

    .line 40
    :goto_40
    new-instance v12, Landroidx/compose/material3/ju$a;

    move-object/from16 v2, p2

    invoke-direct {v12, v0, v2, v10, v11}, Landroidx/compose/material3/ju$a;-><init>(ZLandroidx/compose/material3/xv;Lkotlinx/coroutines/r0;Landroidx/compose/ui/focus/s;)V

    .line 41
    invoke-interface {v15, v12}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 42
    :goto_41
    check-cast v12, Lkotlin/jvm/functions/Function1;

    invoke-static {v1, v12}, Landroidx/compose/ui/input/key/g;->b(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    move-result-object v12

    .line 43
    invoke-static {}, Landroidx/compose/material3/nv;->U0()F

    move-result v20

    .line 44
    invoke-static {}, Landroidx/compose/material3/nv;->G0()F

    move-result v21

    .line 45
    sget v22, Landroidx/compose/material3/ju;->e:F

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x8

    move-object/from16 p8, v12

    move/from16 p9, v20

    move/from16 p11, v21

    move/from16 p10, v22

    move-object/from16 p14, v26

    move/from16 p12, v27

    move/from16 p13, v28

    .line 46
    invoke-static/range {p8 .. p14}, Landroidx/compose/foundation/layout/u9;->A(Landroidx/compose/ui/g0;FFFFILjava/lang/Object;)Landroidx/compose/ui/g0;

    move-result-object v12

    .line 47
    invoke-interface {v15, v0}, Landroidx/compose/runtime/h0;->P(Z)Z

    move-result v20

    invoke-interface {v15, v10}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    move-result v21

    or-int v20, v20, v21

    move-object/from16 v21, v1

    const/16 v1, 0x20

    if-ne v3, v1, :cond_56

    const/4 v1, 0x1

    goto :goto_42

    :cond_56
    const/4 v1, 0x0

    :goto_42
    or-int v1, v20, v1

    move/from16 p8, v1

    .line 48
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    move-result-object v1

    if-nez p8, :cond_57

    move-object/from16 p8, v11

    .line 49
    invoke-virtual/range {v25 .. v25}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    move-result-object v11

    if-ne v1, v11, :cond_58

    goto :goto_43

    :cond_57
    move-object/from16 p8, v11

    .line 50
    :goto_43
    new-instance v1, Landroidx/compose/material3/hu;

    invoke-direct {v1, v0, v10, v2}, Landroidx/compose/material3/hu;-><init>(ZLkotlinx/coroutines/r0;Landroidx/compose/material3/xv;)V

    .line 51
    invoke-interface {v15, v1}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 52
    :cond_58
    check-cast v1, Lkotlin/jvm/functions/Function1;

    invoke-static {v12, v1}, Landroidx/compose/ui/focus/f;->a(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    move-result-object v1

    .line 53
    invoke-interface {v15, v9}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v11

    const/16 v12, 0x20

    if-ne v3, v12, :cond_59

    const/16 v20, 0x1

    goto :goto_44

    :cond_59
    const/16 v20, 0x0

    :goto_44
    or-int v11, v11, v20

    invoke-interface {v15, v13}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v20

    or-int v11, v11, v20

    .line 54
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    move-result-object v12

    if-nez v11, :cond_5a

    .line 55
    invoke-virtual/range {v25 .. v25}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    move-result-object v11

    if-ne v12, v11, :cond_5b

    .line 56
    :cond_5a
    new-instance v12, Landroidx/compose/material3/iu;

    invoke-direct {v12, v9, v2, v13}, Landroidx/compose/material3/iu;-><init>(Ljava/lang/String;Landroidx/compose/material3/xv;Ljava/lang/String;)V

    .line 57
    invoke-interface {v15, v12}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 58
    :cond_5b
    check-cast v12, Lkotlin/jvm/functions/Function1;

    const/4 v9, 0x1

    const/4 v11, 0x0

    const/4 v13, 0x0

    invoke-static {v1, v11, v12, v9, v13}, Landroidx/compose/ui/semantics/y;->f(Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    move-result-object v26

    .line 59
    sget-object v1, Landroidx/compose/foundation/text/input/p$c;->b:Landroidx/compose/foundation/text/input/p$c;

    .line 60
    new-instance v9, Landroidx/compose/ui/graphics/l5;

    move/from16 v27, v0

    move-object/from16 p9, v1

    invoke-virtual {v7, v11}, Landroidx/compose/material3/j40;->f(Z)J

    move-result-wide v0

    invoke-direct {v9, v0, v1, v13}, Landroidx/compose/ui/graphics/l5;-><init>(JLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 61
    new-instance v0, Landroidx/compose/foundation/text/m5;

    sget-object v1, Landroidx/compose/ui/text/input/t;->b:Landroidx/compose/ui/text/input/t$a;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 62
    invoke-static {}, Landroidx/compose/ui/text/input/t;->g()I

    move-result v1

    const/4 v12, 0x0

    const/16 v16, 0x0

    const/16 v20, 0x0

    const/16 v22, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v31, 0x77

    const/16 v32, 0x0

    move-object/from16 p10, v0

    move/from16 p14, v1

    move-object/from16 p16, v12

    move-object/from16 p17, v16

    move/from16 p11, v20

    move-object/from16 p12, v22

    move/from16 p13, v28

    move-object/from16 p15, v29

    move/from16 p18, v31

    move-object/from16 p19, v32

    .line 63
    invoke-direct/range {p10 .. p19}, Landroidx/compose/foundation/text/m5;-><init>(ILjava/lang/Boolean;IILandroidx/compose/ui/text/input/p0;Ljava/lang/Boolean;La1/e;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    and-int/lit16 v1, v8, 0x380

    const/16 v12, 0x100

    if-ne v1, v12, :cond_5c

    const/4 v1, 0x1

    goto :goto_45

    :cond_5c
    move v1, v11

    :goto_45
    and-int/lit8 v12, v8, 0xe

    move/from16 v16, v8

    const/4 v8, 0x4

    if-ne v12, v8, :cond_5d

    const/16 v20, 0x1

    goto :goto_46

    :cond_5d
    move/from16 v20, v11

    :goto_46
    or-int v1, v1, v20

    .line 64
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    move-result-object v8

    if-nez v1, :cond_5f

    .line 65
    invoke-virtual/range {v25 .. v25}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    move-result-object v1

    if-ne v8, v1, :cond_5e

    goto :goto_47

    :cond_5e
    move-object/from16 v1, p1

    move-object/from16 p10, v0

    move-object/from16 v0, p3

    goto :goto_48

    .line 66
    :cond_5f
    :goto_47
    new-instance v8, Landroidx/compose/material3/vt;

    move-object/from16 v1, p1

    move-object/from16 p10, v0

    move-object/from16 v0, p3

    invoke-direct {v8, v0, v1}, Landroidx/compose/material3/vt;-><init>(Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/input/q;)V

    .line 67
    invoke-interface {v15, v8}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 68
    :goto_48
    move-object/from16 v28, v8

    check-cast v28, Landroidx/compose/foundation/text/input/f;

    .line 69
    sget-object v8, Landroidx/compose/material3/n40;->a:Landroidx/compose/material3/n40;

    const/16 v11, 0x36

    if-nez v4, :cond_60

    const v13, -0x65369d4c

    .line 70
    invoke-interface {v15, v13}, Landroidx/compose/runtime/h0;->N(I)V

    invoke-interface {v15}, Landroidx/compose/runtime/h0;->J()V

    const/4 v0, 0x0

    goto :goto_49

    :cond_60
    const v13, -0x65369d4b

    invoke-interface {v15, v13}, Landroidx/compose/runtime/h0;->N(I)V

    .line 71
    new-instance v13, Landroidx/compose/material3/ju$j;

    invoke-direct {v13, v4}, Landroidx/compose/material3/ju$j;-><init>(Lkotlin/jvm/functions/Function2;)V

    const v0, 0x2d3e01dc

    const/4 v1, 0x1

    invoke-static {v0, v1, v13, v15, v11}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    move-result-object v0

    .line 72
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->J()V

    :goto_49
    if-nez v5, :cond_61

    const v1, -0x65336f2f

    .line 73
    invoke-interface {v15, v1}, Landroidx/compose/runtime/h0;->N(I)V

    invoke-interface {v15}, Landroidx/compose/runtime/h0;->J()V

    move-object/from16 p18, v0

    const/4 v1, 0x0

    goto :goto_4a

    :cond_61
    const v1, -0x65336f2e

    invoke-interface {v15, v1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 74
    new-instance v1, Landroidx/compose/material3/ju$k;

    invoke-direct {v1, v5}, Landroidx/compose/material3/ju$k;-><init>(Lkotlin/jvm/functions/Function2;)V

    const v13, 0x351083b

    move-object/from16 p18, v0

    const/4 v0, 0x1

    invoke-static {v13, v0, v1, v15, v11}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    move-result-object v1

    .line 75
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->J()V

    :goto_4a
    const/4 v0, 0x0

    const/4 v13, 0x0

    const/16 v29, 0x0

    const/16 v31, 0x0

    const/16 v32, 0xf

    const/16 v34, 0x0

    move/from16 p14, v0

    move-object/from16 p11, v8

    move/from16 p15, v13

    move/from16 p12, v29

    move/from16 p13, v31

    move/from16 p16, v32

    move-object/from16 p17, v34

    .line 76
    invoke-static/range {p11 .. p17}, Landroidx/compose/material3/n40;->o(Landroidx/compose/material3/n40;FFFFILjava/lang/Object;)Landroidx/compose/foundation/layout/g8;

    move-result-object v0

    .line 77
    new-instance v13, Landroidx/compose/material3/ju$l;

    move/from16 v11, v19

    invoke-direct {v13, v7, v11, v6, v14}, Landroidx/compose/material3/ju$l;-><init>(Landroidx/compose/material3/j40;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/runtime/d9;)V

    move-object/from16 p12, v0

    const v0, 0x596eed32

    move-object/from16 p11, v1

    move-object/from16 v19, v7

    const/16 v1, 0x36

    const/4 v7, 0x1

    invoke-static {v0, v7, v13, v15, v1}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    move-result-object v0

    or-int/lit16 v1, v12, 0x180

    shr-int/lit8 v13, v16, 0x9

    and-int/lit8 v13, v13, 0x70

    or-int/2addr v1, v13

    move/from16 v13, v18

    and-int/lit16 v7, v13, 0x1c00

    or-int/2addr v1, v7

    const/high16 v7, 0x1c00000

    and-int v7, v16, v7

    or-int/2addr v1, v7

    and-int/lit8 v7, v13, 0xe

    const/high16 v18, 0xd80000

    or-int v7, v7, v18

    and-int/lit8 v18, v13, 0x70

    or-int v7, v7, v18

    shr-int/lit8 v18, v13, 0x6

    const v29, 0xe000

    and-int v18, v18, v29

    or-int v7, v7, v18

    move-object/from16 v18, v14

    const/4 v14, 0x0

    move-object/from16 v47, v15

    const/4 v15, 0x0

    move-object/from16 v54, v21

    move/from16 v21, v7

    const/4 v7, 0x0

    move/from16 v20, v1

    move-object v1, v8

    const/16 v42, 0x0

    const/4 v8, 0x0

    const/16 v75, 0x0

    const/16 v22, 0x3060

    move-object/from16 v2, p1

    move-object/from16 v57, p7

    move-object/from16 v77, p8

    move/from16 v79, v3

    move-object/from16 v60, v4

    move-object/from16 v61, v5

    move-object/from16 v67, v6

    move-object/from16 v31, v9

    move-object/from16 v78, v10

    move v3, v11

    move/from16 v58, v16

    move-object/from16 v6, v17

    move-object/from16 v76, v18

    move-object/from16 v16, v19

    move-object/from16 v19, v47

    move-object/from16 v5, v65

    const/16 v30, 0x20

    const/16 v33, 0x4

    const/16 v73, 0x1

    move-object/from16 v9, p4

    move-object/from16 v4, p9

    move-object/from16 v11, p11

    move-object/from16 v17, p12

    move-object/from16 v10, p18

    move-object/from16 v18, v0

    move v0, v12

    move/from16 p4, v13

    move-object/from16 v12, p5

    move-object/from16 v13, p6

    .line 78
    invoke-virtual/range {v1 .. v22}, Landroidx/compose/material3/n40;->p(Landroidx/compose/foundation/text/input/q;ZLandroidx/compose/foundation/text/input/p;Landroidx/compose/foundation/text/input/h;Landroidx/compose/foundation/interaction/h;Landroidx/compose/material3/v40;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/j40;Landroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)Landroidx/compose/foundation/text/input/o;

    move-result-object v1

    move v11, v3

    move-object v10, v6

    move-object/from16 v59, v9

    move-object/from16 v62, v12

    move-object/from16 v63, v13

    move-object v12, v5

    move-object/from16 v19, v16

    const/high16 v2, 0x6180000

    or-int/2addr v2, v0

    shr-int/lit8 v3, v58, 0x6

    and-int/lit16 v5, v3, 0x380

    or-int/2addr v2, v5

    and-int/lit16 v3, v3, 0x1c00

    or-int/2addr v2, v3

    shl-int/lit8 v3, p4, 0x6

    and-int v3, v3, v29

    or-int v16, v2, v3

    shr-int/lit8 v2, p4, 0x3

    and-int/lit16 v2, v2, 0x380

    and-int v3, p4, v29

    or-int v17, v2, v3

    const/16 v18, 0x200

    const/4 v9, 0x0

    move-object/from16 v6, p10

    move/from16 v80, v0

    move-object v13, v1

    move-object v8, v4

    move v2, v11

    move-object/from16 v5, v24

    move-object/from16 v1, v26

    move-object/from16 v7, v28

    move-object/from16 v11, v31

    move-object/from16 v15, v47

    move/from16 v3, v56

    move-object/from16 v4, v64

    move-object/from16 v14, v66

    move-object/from16 v0, p1

    .line 79
    invoke-static/range {v0 .. v18}, Landroidx/compose/foundation/text/b1;->C(Landroidx/compose/foundation/text/input/q;Landroidx/compose/ui/g0;ZZLandroidx/compose/foundation/text/input/c;Landroidx/compose/ui/text/v4;Landroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/input/f;Landroidx/compose/foundation/text/input/p;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/x1;Landroidx/compose/foundation/text/input/h;Landroidx/compose/foundation/text/input/o;Landroidx/compose/foundation/m6;Landroidx/compose/runtime/h0;III)V

    move v11, v2

    move-object v5, v12

    move/from16 v0, v79

    const/16 v12, 0x20

    if-ne v0, v12, :cond_62

    move/from16 v1, v73

    :goto_4b
    move-object/from16 v2, v78

    goto :goto_4c

    :cond_62
    const/4 v1, 0x0

    goto :goto_4b

    .line 80
    :goto_4c
    invoke-interface {v15, v2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v1, v6

    .line 81
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    move-result-object v6

    if-nez v1, :cond_64

    .line 82
    invoke-virtual/range {v25 .. v25}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    move-result-object v1

    if-ne v6, v1, :cond_63

    goto :goto_4d

    :cond_63
    move-object/from16 v1, p2

    goto :goto_4e

    .line 83
    :cond_64
    :goto_4d
    new-instance v6, Landroidx/compose/material3/wt;

    move-object/from16 v1, p2

    invoke-direct {v6, v1, v2}, Landroidx/compose/material3/wt;-><init>(Landroidx/compose/material3/xv;Lkotlinx/coroutines/r0;)V

    .line 84
    invoke-interface {v15, v6}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 85
    :goto_4e
    check-cast v6, Lkotlin/jvm/functions/Function0;

    const/4 v9, 0x0

    invoke-static {v10, v6, v15, v9}, Landroidx/compose/material3/nv;->t0(Landroidx/compose/foundation/interaction/h;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)V

    if-ne v0, v12, :cond_65

    move/from16 v0, v73

    :goto_4f
    move/from16 v6, v80

    const/4 v8, 0x4

    goto :goto_50

    :cond_65
    move v0, v9

    goto :goto_4f

    :goto_50
    if-ne v6, v8, :cond_66

    move/from16 v6, v73

    goto :goto_51

    :cond_66
    move v6, v9

    :goto_51
    or-int/2addr v0, v6

    move-object/from16 v6, v76

    .line 86
    invoke-interface {v15, v6}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v7

    or-int/2addr v0, v7

    invoke-interface {v15, v2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    move-result v7

    or-int/2addr v0, v7

    .line 87
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    move-result-object v7

    if-nez v0, :cond_68

    .line 88
    invoke-virtual/range {v25 .. v25}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    move-result-object v0

    if-ne v7, v0, :cond_67

    goto :goto_52

    :cond_67
    move-object/from16 v0, p1

    move-object v2, v1

    move-object/from16 v76, v6

    goto :goto_53

    .line 89
    :cond_68
    :goto_52
    new-instance v0, Landroidx/compose/material3/ju$n;

    const/4 v7, 0x0

    move-object/from16 p6, p1

    move-object/from16 p4, v0

    move-object/from16 p5, v1

    move-object/from16 p7, v2

    move-object/from16 p8, v6

    move-object/from16 p9, v7

    invoke-direct/range {p4 .. p9}, Landroidx/compose/material3/ju$n;-><init>(Landroidx/compose/material3/xv;Landroidx/compose/foundation/text/input/q;Lkotlinx/coroutines/r0;Landroidx/compose/runtime/d9;Lkotlin/coroutines/Continuation;)V

    move-object/from16 v7, p4

    move-object/from16 v2, p5

    move-object/from16 v0, p6

    move-object/from16 v76, p8

    .line 90
    invoke-interface {v15, v7}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 91
    :goto_53
    check-cast v7, Lkotlin/jvm/functions/Function2;

    shr-int/lit8 v1, v58, 0x3

    and-int/lit8 v1, v1, 0xe

    shl-int/lit8 v6, v58, 0x3

    and-int/lit8 v6, v6, 0x70

    or-int/2addr v1, v6

    invoke-static {v2, v0, v7, v15, v1}, Landroidx/compose/runtime/y1;->h(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 92
    invoke-static {v2}, Landroidx/compose/material3/nv;->K0(Landroidx/compose/material3/xv;)Z

    move-result v1

    if-nez v1, :cond_69

    invoke-static/range {v76 .. v76}, Landroidx/compose/material3/ju;->E(Landroidx/compose/runtime/d9;)Z

    move-result v1

    if-eqz v1, :cond_69

    if-eqz v27, :cond_69

    move/from16 v1, v73

    goto :goto_54

    :cond_69
    move v1, v9

    .line 93
    :goto_54
    invoke-static {v2}, Landroidx/compose/material3/nv;->K0(Landroidx/compose/material3/xv;)Z

    move-result v6

    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v6

    invoke-interface {v15, v1}, Landroidx/compose/runtime/h0;->P(Z)Z

    move-result v7

    move-object/from16 v8, v77

    invoke-interface {v15, v8}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    move-result v10

    or-int/2addr v7, v10

    .line 94
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    move-result-object v10

    if-nez v7, :cond_6a

    .line 95
    invoke-virtual/range {v25 .. v25}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    move-result-object v7

    if-ne v10, v7, :cond_6b

    .line 96
    :cond_6a
    new-instance v10, Landroidx/compose/material3/ju$b;

    const/4 v13, 0x0

    invoke-direct {v10, v1, v8, v13}, Landroidx/compose/material3/ju$b;-><init>(ZLandroidx/compose/ui/focus/s;Lkotlin/coroutines/Continuation;)V

    .line 97
    invoke-interface {v15, v10}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 98
    :cond_6b
    check-cast v10, Lkotlin/jvm/functions/Function2;

    invoke-static {v6, v10, v15, v9}, Landroidx/compose/runtime/y1;->i(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    move-result v1

    if-eqz v1, :cond_6c

    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    :cond_6c
    move v7, v3

    move v6, v11

    move-object/from16 v16, v14

    move-object/from16 v47, v15

    move-object/from16 v18, v19

    move-object/from16 v19, v23

    move-object/from16 v8, v57

    move-object/from16 v9, v59

    move-object/from16 v10, v60

    move-object/from16 v11, v61

    move-object/from16 v12, v62

    move-object/from16 v13, v63

    move-object/from16 v17, v67

    move-object v14, v4

    move-object v15, v5

    move-object/from16 v5, v54

    goto :goto_55

    :cond_6d
    move-object/from16 v2, p2

    .line 99
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->E()V

    move-object/from16 v5, p4

    move-object/from16 v11, p10

    move-object/from16 v12, p11

    move-object/from16 v14, p13

    move-object/from16 v16, p15

    move-object/from16 v17, p16

    move-object/from16 v18, p17

    move-object/from16 v19, p18

    move v6, v7

    move v7, v9

    move-object v8, v10

    move-object v9, v13

    move-object/from16 v47, v15

    move-object/from16 v10, p9

    move-object/from16 v13, p12

    move-object/from16 v15, p14

    .line 100
    :goto_55
    invoke-interface/range {v47 .. v47}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    move-result-object v23

    if-eqz v23, :cond_6e

    new-instance v0, Landroidx/compose/material3/xt;

    move-object/from16 v1, p0

    move-object/from16 v4, p3

    move/from16 v20, p20

    move/from16 v21, p21

    move/from16 v22, p22

    move-object v3, v2

    move-object/from16 v2, p1

    invoke-direct/range {v0 .. v22}, Landroidx/compose/material3/xt;-><init>(Landroidx/compose/material3/ju;Landroidx/compose/foundation/text/input/q;Landroidx/compose/material3/xv;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZZLandroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/text/input/c;Landroidx/compose/foundation/text/input/h;Landroidx/compose/foundation/m6;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/j40;Landroidx/compose/foundation/interaction/j;III)V

    move-object/from16 v1, v23

    check-cast v1, Landroidx/compose/runtime/m6;

    invoke-virtual {v1, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    :cond_6e
    return-void
.end method

.method public final q(Landroidx/compose/foundation/text/input/q;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZZLandroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/text/input/c;Landroidx/compose/foundation/text/input/h;Landroidx/compose/foundation/m6;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/j40;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;III)V
    .locals 109
    .param p1    # Landroidx/compose/foundation/text/input/q;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/ui/text/v4;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p9    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p10    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p11    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p12    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p13    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p14    # Landroidx/compose/foundation/text/input/c;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p15    # Landroidx/compose/foundation/text/input/h;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p16    # Landroidx/compose/foundation/m6;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p17    # Landroidx/compose/ui/graphics/j5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p18    # Landroidx/compose/material3/j40;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p19    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p20    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/material3/af;
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/text/input/q;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/String;",
            "Lkotlin/Unit;",
            ">;Z",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/g0;",
            "ZZ",
            "Landroidx/compose/ui/text/v4;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/foundation/text/input/c;",
            "Landroidx/compose/foundation/text/input/h;",
            "Landroidx/compose/foundation/m6;",
            "Landroidx/compose/ui/graphics/j5;",
            "Landroidx/compose/material3/j40;",
            "Landroidx/compose/foundation/interaction/j;",
            "Landroidx/compose/runtime/h0;",
            "III)V"
        }
    .end annotation

    .prologue
    move-object/from16 v1, p0

    move-object/from16 v0, p1

    move-object/from16 v2, p2

    move/from16 v3, p3

    move-object/from16 v4, p4

    move/from16 v5, p21

    move/from16 v6, p22

    move/from16 v7, p23

    const v8, 0x76e29bb3

    move-object/from16 v9, p20

    .line 1
    invoke-interface {v9, v8}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    move-result-object v15

    and-int/lit8 v9, v7, 0x1

    if-eqz v9, :cond_0

    or-int/lit8 v9, v5, 0x6

    goto :goto_1

    :cond_0
    and-int/lit8 v9, v5, 0x6

    if-nez v9, :cond_2

    invoke-interface {v15, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_1

    const/4 v9, 0x4

    goto :goto_0

    :cond_1
    const/4 v9, 0x2

    :goto_0
    or-int/2addr v9, v5

    goto :goto_1

    :cond_2
    move v9, v5

    :goto_1
    and-int/lit8 v12, v7, 0x2

    if-eqz v12, :cond_3

    or-int/lit8 v9, v9, 0x30

    goto :goto_3

    :cond_3
    and-int/lit8 v12, v5, 0x30

    if-nez v12, :cond_5

    invoke-interface {v15, v2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_4

    const/16 v12, 0x20

    goto :goto_2

    :cond_4
    const/16 v12, 0x10

    :goto_2
    or-int/2addr v9, v12

    :cond_5
    :goto_3
    and-int/lit8 v12, v7, 0x4

    const/16 v16, 0x80

    if-eqz v12, :cond_6

    or-int/lit16 v9, v9, 0x180

    goto :goto_5

    :cond_6
    and-int/lit16 v12, v5, 0x180

    if-nez v12, :cond_8

    invoke-interface {v15, v3}, Landroidx/compose/runtime/h0;->P(Z)Z

    move-result v12

    if-eqz v12, :cond_7

    const/16 v12, 0x100

    goto :goto_4

    :cond_7
    move/from16 v12, v16

    :goto_4
    or-int/2addr v9, v12

    :cond_8
    :goto_5
    and-int/lit8 v12, v7, 0x8

    const/16 v17, 0x400

    if-eqz v12, :cond_9

    or-int/lit16 v9, v9, 0xc00

    goto :goto_7

    :cond_9
    and-int/lit16 v12, v5, 0xc00

    if-nez v12, :cond_b

    invoke-interface {v15, v4}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_a

    const/16 v12, 0x800

    goto :goto_6

    :cond_a
    move/from16 v12, v17

    :goto_6
    or-int/2addr v9, v12

    :cond_b
    :goto_7
    and-int/lit8 v12, v7, 0x10

    const/16 v18, 0x2000

    const/16 v19, 0x4000

    if-eqz v12, :cond_d

    or-int/lit16 v9, v9, 0x6000

    :cond_c
    move-object/from16 v2, p5

    goto :goto_9

    :cond_d
    and-int/lit16 v2, v5, 0x6000

    if-nez v2, :cond_c

    move-object/from16 v2, p5

    invoke-interface {v15, v2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v21

    if-eqz v21, :cond_e

    move/from16 v21, v19

    goto :goto_8

    :cond_e
    move/from16 v21, v18

    :goto_8
    or-int v9, v9, v21

    :goto_9
    and-int/lit8 v21, v7, 0x20

    const/high16 v22, 0x30000

    const/high16 v23, 0x10000

    const/high16 v24, 0x20000

    if-eqz v21, :cond_f

    or-int v9, v9, v22

    move/from16 v8, p6

    goto :goto_b

    :cond_f
    and-int v25, v5, v22

    move/from16 v8, p6

    if-nez v25, :cond_11

    invoke-interface {v15, v8}, Landroidx/compose/runtime/h0;->P(Z)Z

    move-result v26

    if-eqz v26, :cond_10

    move/from16 v26, v24

    goto :goto_a

    :cond_10
    move/from16 v26, v23

    :goto_a
    or-int v9, v9, v26

    :cond_11
    :goto_b
    and-int/lit8 v26, v7, 0x40

    const/high16 v27, 0x80000

    const/high16 v28, 0x180000

    if-eqz v26, :cond_12

    or-int v9, v9, v28

    move/from16 v10, p7

    goto :goto_d

    :cond_12
    and-int v29, v5, v28

    move/from16 v10, p7

    if-nez v29, :cond_14

    invoke-interface {v15, v10}, Landroidx/compose/runtime/h0;->P(Z)Z

    move-result v30

    if-eqz v30, :cond_13

    const/high16 v30, 0x100000

    goto :goto_c

    :cond_13
    move/from16 v30, v27

    :goto_c
    or-int v9, v9, v30

    :cond_14
    :goto_d
    const/high16 v30, 0xc00000

    and-int v30, v5, v30

    if-nez v30, :cond_17

    and-int/lit16 v11, v7, 0x80

    if-nez v11, :cond_15

    move-object/from16 v11, p8

    invoke-interface {v15, v11}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v31

    if-eqz v31, :cond_16

    const/high16 v31, 0x800000

    goto :goto_e

    :cond_15
    move-object/from16 v11, p8

    :cond_16
    const/high16 v31, 0x400000

    :goto_e
    or-int v9, v9, v31

    goto :goto_f

    :cond_17
    move-object/from16 v11, p8

    :goto_f
    and-int/lit16 v13, v7, 0x100

    const/high16 v32, 0x6000000

    if-eqz v13, :cond_18

    or-int v9, v9, v32

    move-object/from16 v14, p9

    goto :goto_11

    :cond_18
    and-int v33, v5, v32

    move-object/from16 v14, p9

    if-nez v33, :cond_1a

    invoke-interface {v15, v14}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    move-result v34

    if-eqz v34, :cond_19

    const/high16 v34, 0x4000000

    goto :goto_10

    :cond_19
    const/high16 v34, 0x2000000

    :goto_10
    or-int v9, v9, v34

    :cond_1a
    :goto_11
    and-int/lit16 v2, v7, 0x200

    const/high16 v34, 0x30000000

    if-eqz v2, :cond_1c

    or-int v9, v9, v34

    :cond_1b
    move/from16 v35, v2

    move-object/from16 v2, p10

    goto :goto_13

    :cond_1c
    and-int v35, v5, v34

    if-nez v35, :cond_1b

    move/from16 v35, v2

    move-object/from16 v2, p10

    invoke-interface {v15, v2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    move-result v36

    if-eqz v36, :cond_1d

    const/high16 v36, 0x20000000

    goto :goto_12

    :cond_1d
    const/high16 v36, 0x10000000

    :goto_12
    or-int v9, v9, v36

    :goto_13
    and-int/lit16 v2, v7, 0x400

    if-eqz v2, :cond_1e

    or-int/lit8 v29, v6, 0x6

    move/from16 v36, v2

    move-object/from16 v2, p11

    goto :goto_15

    :cond_1e
    and-int/lit8 v36, v6, 0x6

    if-nez v36, :cond_20

    move/from16 v36, v2

    move-object/from16 v2, p11

    invoke-interface {v15, v2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    move-result v37

    if-eqz v37, :cond_1f

    const/16 v29, 0x4

    goto :goto_14

    :cond_1f
    const/16 v29, 0x2

    :goto_14
    or-int v29, v6, v29

    goto :goto_15

    :cond_20
    move/from16 v36, v2

    move-object/from16 v2, p11

    move/from16 v29, v6

    :goto_15
    and-int/lit16 v2, v7, 0x800

    if-eqz v2, :cond_21

    or-int/lit8 v29, v29, 0x30

    move/from16 v37, v2

    :goto_16
    move/from16 v2, v29

    goto :goto_18

    :cond_21
    and-int/lit8 v37, v6, 0x30

    if-nez v37, :cond_23

    move/from16 v37, v2

    move-object/from16 v2, p12

    invoke-interface {v15, v2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    move-result v38

    if-eqz v38, :cond_22

    const/16 v31, 0x20

    goto :goto_17

    :cond_22
    const/16 v31, 0x10

    :goto_17
    or-int v29, v29, v31

    goto :goto_16

    :cond_23
    move/from16 v37, v2

    move-object/from16 v2, p12

    goto :goto_16

    :goto_18
    and-int/lit16 v3, v7, 0x1000

    if-eqz v3, :cond_24

    or-int/lit16 v2, v2, 0x180

    goto :goto_19

    :cond_24
    move/from16 v29, v2

    and-int/lit16 v2, v6, 0x180

    if-nez v2, :cond_26

    move-object/from16 v2, p13

    invoke-interface {v15, v2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    move-result v31

    if-eqz v31, :cond_25

    const/16 v16, 0x100

    :cond_25
    or-int v16, v29, v16

    move/from16 v2, v16

    goto :goto_19

    :cond_26
    move-object/from16 v2, p13

    move/from16 v2, v29

    :goto_19
    move/from16 v16, v3

    and-int/lit16 v3, v7, 0x2000

    if-eqz v3, :cond_27

    or-int/lit16 v2, v2, 0xc00

    goto :goto_1a

    :cond_27
    move/from16 v29, v2

    and-int/lit16 v2, v6, 0xc00

    if-nez v2, :cond_29

    move-object/from16 v2, p14

    invoke-interface {v15, v2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v31

    if-eqz v31, :cond_28

    const/16 v17, 0x800

    :cond_28
    or-int v17, v29, v17

    move/from16 v2, v17

    goto :goto_1a

    :cond_29
    move-object/from16 v2, p14

    move/from16 v2, v29

    :goto_1a
    move/from16 v17, v3

    and-int/lit16 v3, v7, 0x4000

    if-eqz v3, :cond_2b

    or-int/lit16 v2, v2, 0x6000

    move/from16 v29, v2

    :cond_2a
    move-object/from16 v2, p15

    goto :goto_1b

    :cond_2b
    move/from16 v29, v2

    and-int/lit16 v2, v6, 0x6000

    if-nez v2, :cond_2a

    move-object/from16 v2, p15

    invoke-interface {v15, v2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v31

    if-eqz v31, :cond_2c

    move/from16 v18, v19

    :cond_2c
    or-int v18, v29, v18

    move/from16 v29, v18

    :goto_1b
    and-int v18, v6, v22

    const v19, 0x8000

    if-nez v18, :cond_2e

    and-int v18, v7, v19

    move-object/from16 v2, p16

    if-nez v18, :cond_2d

    invoke-interface {v15, v2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v18

    if-eqz v18, :cond_2d

    move/from16 v18, v24

    goto :goto_1c

    :cond_2d
    move/from16 v18, v23

    :goto_1c
    or-int v29, v29, v18

    goto :goto_1d

    :cond_2e
    move-object/from16 v2, p16

    :goto_1d
    and-int v18, v6, v28

    if-nez v18, :cond_30

    and-int v18, v7, v23

    move-object/from16 v2, p17

    if-nez v18, :cond_2f

    invoke-interface {v15, v2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v18

    if-eqz v18, :cond_2f

    const/high16 v18, 0x100000

    goto :goto_1e

    :cond_2f
    move/from16 v18, v27

    :goto_1e
    or-int v29, v29, v18

    goto :goto_1f

    :cond_30
    move-object/from16 v2, p17

    :goto_1f
    const/high16 v18, 0xc00000

    and-int v18, v6, v18

    if-nez v18, :cond_32

    and-int v18, v7, v24

    move-object/from16 v2, p18

    if-nez v18, :cond_31

    invoke-interface {v15, v2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v18

    if-eqz v18, :cond_31

    const/high16 v18, 0x800000

    goto :goto_20

    :cond_31
    const/high16 v18, 0x400000

    :goto_20
    or-int v29, v29, v18

    goto :goto_21

    :cond_32
    move-object/from16 v2, p18

    :goto_21
    const/high16 v18, 0x40000

    and-int v52, v7, v18

    if-eqz v52, :cond_33

    or-int v29, v29, v32

    move-object/from16 v2, p19

    goto :goto_23

    :cond_33
    and-int v18, v6, v32

    move-object/from16 v2, p19

    if-nez v18, :cond_35

    invoke-interface {v15, v2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v18

    if-eqz v18, :cond_34

    const/high16 v18, 0x4000000

    goto :goto_22

    :cond_34
    const/high16 v18, 0x2000000

    :goto_22
    or-int v29, v29, v18

    :cond_35
    :goto_23
    and-int v18, v7, v27

    if-eqz v18, :cond_36

    or-int v29, v29, v34

    goto :goto_25

    :cond_36
    and-int v18, v6, v34

    if-nez v18, :cond_38

    invoke-interface {v15, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v18

    if-eqz v18, :cond_37

    const/high16 v18, 0x20000000

    goto :goto_24

    :cond_37
    const/high16 v18, 0x10000000

    :goto_24
    or-int v29, v29, v18

    :cond_38
    :goto_25
    const v18, 0x12492493

    and-int v2, v9, v18

    move/from16 v18, v3

    const v3, 0x12492492

    const/4 v4, 0x0

    if-ne v2, v3, :cond_3a

    const v2, 0x12492493

    and-int v2, v29, v2

    const v3, 0x12492492

    if-eq v2, v3, :cond_39

    goto :goto_26

    :cond_39
    move v2, v4

    goto :goto_27

    :cond_3a
    :goto_26
    const/4 v2, 0x1

    :goto_27
    and-int/lit8 v3, v9, 0x1

    invoke-interface {v15, v2, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    move-result v2

    if-eqz v2, :cond_65

    invoke-interface {v15}, Landroidx/compose/runtime/h0;->u0()V

    and-int/lit8 v2, v5, 0x1

    const v53, -0x1c00001

    const/4 v3, 0x0

    if-eqz v2, :cond_40

    invoke-interface {v15}, Landroidx/compose/runtime/h0;->H()Z

    move-result v2

    if-eqz v2, :cond_3b

    goto :goto_28

    .line 2
    :cond_3b
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->E()V

    and-int/lit16 v2, v7, 0x80

    if-eqz v2, :cond_3c

    and-int v9, v9, v53

    :cond_3c
    and-int v2, v7, v19

    if-eqz v2, :cond_3d

    const v2, -0x70001

    and-int v29, v29, v2

    :cond_3d
    and-int v2, v7, v23

    if-eqz v2, :cond_3e

    const v2, -0x380001

    and-int v29, v29, v2

    :cond_3e
    and-int v2, v7, v24

    if-eqz v2, :cond_3f

    and-int v29, v29, v53

    :cond_3f
    move-object/from16 v54, p5

    move-object/from16 v3, p10

    move-object/from16 v4, p11

    move-object/from16 v12, p12

    move-object/from16 v13, p13

    move-object/from16 v64, p14

    move-object/from16 v5, p15

    move-object/from16 v66, p16

    move-object/from16 v6, p17

    move-object/from16 v7, p18

    move-object/from16 v23, p19

    move v2, v8

    move v8, v9

    move/from16 v56, v10

    move-object v1, v11

    move-object v9, v14

    move/from16 v10, v29

    const v0, 0x76e29bb3

    goto/16 :goto_39

    :cond_40
    :goto_28
    if-eqz v12, :cond_41

    .line 3
    sget-object v2, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    move-object/from16 v54, v2

    goto :goto_29

    :cond_41
    move-object/from16 v54, p5

    :goto_29
    if-eqz v21, :cond_42

    const/16 v55, 0x1

    goto :goto_2a

    :cond_42
    move/from16 v55, v8

    :goto_2a
    if-eqz v26, :cond_43

    move/from16 v56, v4

    goto :goto_2b

    :cond_43
    move/from16 v56, v10

    :goto_2b
    and-int/lit16 v2, v7, 0x80

    if-eqz v2, :cond_44

    .line 4
    invoke-static {}, Landroidx/compose/material3/q50;->I()Landroidx/compose/runtime/g6;

    move-result-object v2

    .line 5
    invoke-interface {v15, v2}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/compose/ui/text/v4;

    and-int v9, v9, v53

    move-object/from16 v57, v2

    :goto_2c
    move/from16 v58, v9

    goto :goto_2d

    :cond_44
    move-object/from16 v57, v11

    goto :goto_2c

    :goto_2d
    if-eqz v13, :cond_45

    move-object/from16 v59, v3

    goto :goto_2e

    :cond_45
    move-object/from16 v59, v14

    :goto_2e
    if-eqz v35, :cond_46

    move-object/from16 v60, v3

    goto :goto_2f

    :cond_46
    move-object/from16 v60, p10

    :goto_2f
    if-eqz v36, :cond_47

    move-object/from16 v61, v3

    goto :goto_30

    :cond_47
    move-object/from16 v61, p11

    :goto_30
    if-eqz v37, :cond_48

    move-object/from16 v62, v3

    goto :goto_31

    :cond_48
    move-object/from16 v62, p12

    :goto_31
    if-eqz v16, :cond_49

    move-object/from16 v63, v3

    goto :goto_32

    :cond_49
    move-object/from16 v63, p13

    :goto_32
    if-eqz v17, :cond_4a

    move-object/from16 v64, v3

    goto :goto_33

    :cond_4a
    move-object/from16 v64, p14

    :goto_33
    if-eqz v18, :cond_4b

    move-object/from16 v65, v3

    goto :goto_34

    :cond_4b
    move-object/from16 v65, p15

    :goto_34
    and-int v2, v7, v19

    if-eqz v2, :cond_4c

    const/4 v2, 0x1

    .line 6
    invoke-static {v4, v15, v4, v2}, Landroidx/compose/foundation/b6;->f(ILandroidx/compose/runtime/h0;II)Landroidx/compose/foundation/m6;

    move-result-object v8

    const v9, -0x70001

    and-int v29, v29, v9

    move-object/from16 v66, v8

    goto :goto_35

    :cond_4c
    const/4 v2, 0x1

    move-object/from16 v66, p16

    :goto_35
    and-int v8, v7, v23

    if-eqz v8, :cond_4d

    shr-int/lit8 v8, v29, 0x1b

    and-int/lit8 v8, v8, 0xe

    .line 7
    invoke-virtual {v1, v15, v8}, Landroidx/compose/material3/ju;->S(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;

    move-result-object v8

    const v9, -0x380001

    and-int v29, v29, v9

    move-object/from16 v67, v8

    :goto_36
    move/from16 v68, v29

    goto :goto_37

    :cond_4d
    move-object/from16 v67, p17

    goto :goto_36

    :goto_37
    and-int v8, v7, v24

    if-eqz v8, :cond_4e

    shr-int/lit8 v8, v68, 0x12

    and-int/lit16 v8, v8, 0x1c00

    const/16 v48, 0x0

    const/16 v49, 0x0

    move/from16 v22, v2

    move-object v9, v3

    const-wide/16 v2, 0x0

    move v10, v4

    const-wide/16 v4, 0x0

    const-wide/16 v6, 0x0

    move/from16 v50, v8

    move-object v11, v9

    const-wide/16 v8, 0x0

    move v12, v10

    const/4 v10, 0x0

    move-object v14, v11

    move v13, v12

    const-wide/16 v11, 0x0

    move/from16 v16, v13

    move-object/from16 v17, v14

    const-wide/16 v13, 0x0

    move-object/from16 v47, v15

    move/from16 v18, v16

    const-wide/16 v15, 0x0

    move-object/from16 v21, v17

    move/from16 v19, v18

    const-wide/16 v17, 0x0

    move/from16 v24, v19

    const/16 v23, 0x800

    const-wide/16 v19, 0x0

    move-object/from16 v27, v21

    move/from16 v26, v22

    const-wide/16 v21, 0x0

    move/from16 v28, v23

    move/from16 v29, v24

    const-wide/16 v23, 0x0

    move/from16 v32, v26

    const v31, 0x76e29bb3

    const-wide/16 v25, 0x0

    move-object/from16 v35, v27

    move/from16 v34, v28

    const-wide/16 v27, 0x0

    move/from16 v37, v29

    const/16 v36, 0x4

    const-wide/16 v29, 0x0

    move/from16 v38, v31

    move/from16 v39, v32

    const-wide/16 v31, 0x0

    move/from16 v41, v34

    const/16 v40, 0x20

    const-wide/16 v33, 0x0

    move-object/from16 v43, v35

    move/from16 v42, v36

    const-wide/16 v35, 0x0

    move/from16 v45, v37

    move/from16 v44, v38

    const-wide/16 v37, 0x0

    move/from16 v51, v39

    move/from16 v46, v40

    const-wide/16 v39, 0x0

    move/from16 v70, v41

    move/from16 v69, v42

    const-wide/16 v41, 0x0

    move-object/from16 v72, v43

    move/from16 v71, v44

    const-wide/16 v43, 0x0

    move/from16 v74, v45

    move/from16 v73, v46

    const-wide/16 v45, 0x0

    move/from16 v75, v51

    const v51, 0x7fffff

    move/from16 v0, v71

    .line 8
    invoke-virtual/range {v1 .. v51}, Landroidx/compose/material3/ju;->Y(JJJJLandroidx/compose/foundation/text/selection/v5;JJJJJJJJJJJJJJJJJJLandroidx/compose/runtime/h0;IIII)Landroidx/compose/material3/j40;

    move-result-object v2

    move-object/from16 v15, v47

    and-int v1, v68, v53

    move/from16 v29, v1

    goto :goto_38

    :cond_4e
    const v0, 0x76e29bb3

    move-object/from16 v2, p18

    move/from16 v29, v68

    :goto_38
    if-eqz v52, :cond_4f

    move-object v7, v2

    move/from16 v10, v29

    move/from16 v2, v55

    move-object/from16 v1, v57

    move/from16 v8, v58

    move-object/from16 v9, v59

    move-object/from16 v3, v60

    move-object/from16 v4, v61

    move-object/from16 v12, v62

    move-object/from16 v13, v63

    move-object/from16 v5, v65

    move-object/from16 v6, v67

    const/16 v23, 0x0

    goto :goto_39

    :cond_4f
    move-object/from16 v23, p19

    move-object v7, v2

    move/from16 v10, v29

    move/from16 v2, v55

    move-object/from16 v1, v57

    move/from16 v8, v58

    move-object/from16 v9, v59

    move-object/from16 v3, v60

    move-object/from16 v4, v61

    move-object/from16 v12, v62

    move-object/from16 v13, v63

    move-object/from16 v5, v65

    move-object/from16 v6, v67

    .line 9
    :goto_39
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->i0()V

    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    move-result v11

    if-eqz v11, :cond_50

    const-string v11, "androidx.compose.material3.SearchBarDefaults.InputField (SearchBar.kt:1520)"

    invoke-static {v0, v8, v10, v11}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    :cond_50
    if-nez v23, :cond_52

    const v0, -0x334b17f8    # -9.484704E7f

    .line 10
    invoke-interface {v15, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 11
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    move-result-object v0

    .line 12
    sget-object v11, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    invoke-virtual {v11}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    move-result-object v11

    if-ne v0, v11, :cond_51

    .line 13
    invoke-static {}, Landroidx/compose/foundation/interaction/i;->a()Landroidx/compose/foundation/interaction/j;

    move-result-object v0

    .line 14
    invoke-interface {v15, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 15
    :cond_51
    check-cast v0, Landroidx/compose/foundation/interaction/j;

    invoke-interface {v15}, Landroidx/compose/runtime/h0;->J()V

    :goto_3a
    const/4 v11, 0x0

    goto :goto_3b

    :cond_52
    const v0, 0x48aafcaf

    invoke-interface {v15, v0}, Landroidx/compose/runtime/h0;->N(I)V

    invoke-interface {v15}, Landroidx/compose/runtime/h0;->J()V

    move-object/from16 v0, v23

    goto :goto_3a

    .line 16
    :goto_3b
    invoke-static {v0, v15, v11}, Landroidx/compose/foundation/interaction/d;->a(Landroidx/compose/foundation/interaction/h;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    move-result-object v14

    invoke-interface {v14}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Ljava/lang/Boolean;

    invoke-virtual {v14}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v14

    .line 17
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    move-result-object v11

    .line 18
    sget-object v24, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    move-object/from16 v17, v0

    invoke-virtual/range {v24 .. v24}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    move-result-object v0

    if-ne v11, v0, :cond_53

    .line 19
    new-instance v11, Landroidx/compose/ui/focus/k0;

    invoke-direct {v11}, Landroidx/compose/ui/focus/k0;-><init>()V

    .line 20
    invoke-interface {v15, v11}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 21
    :cond_53
    check-cast v11, Landroidx/compose/ui/focus/k0;

    .line 22
    invoke-static {}, Landroidx/compose/ui/platform/o1;->n()Landroidx/compose/runtime/g6;

    move-result-object v0

    .line 23
    invoke-interface {v15, v0}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    move-result-object v0

    .line 24
    check-cast v0, Landroidx/compose/ui/focus/s;

    move-object/from16 p12, v0

    .line 25
    sget v0, Landroidx/compose/material3/qs$b;->Q:I

    move-object/from16 p13, v5

    const/4 v5, 0x0

    .line 26
    invoke-static {v0, v15, v5}, Landroidx/compose/material3/internal/m3;->b(ILandroidx/compose/runtime/h0;I)Ljava/lang/String;

    move-result-object v0

    move-object/from16 p14, v9

    .line 27
    sget v9, Landroidx/compose/material3/qs$b;->T:I

    .line 28
    invoke-static {v9, v15, v5}, Landroidx/compose/material3/internal/m3;->b(ILandroidx/compose/runtime/h0;I)Ljava/lang/String;

    move-result-object v9

    .line 29
    invoke-virtual {v1}, Landroidx/compose/ui/text/v4;->t()J

    move-result-wide v18

    const-wide/16 v20, 0x10

    cmp-long v16, v18, v20

    if-eqz v16, :cond_54

    :goto_3c
    move-wide/from16 v77, v18

    goto :goto_3d

    .line 30
    :cond_54
    invoke-virtual {v7, v2, v5, v14}, Landroidx/compose/material3/j40;->f0(ZZZ)J

    move-result-wide v18

    goto :goto_3c

    .line 31
    :goto_3d
    new-instance v76, Landroidx/compose/ui/text/v4;

    const/16 v104, 0x0

    const/16 v105, 0x0

    const-wide/16 v79, 0x0

    const/16 v81, 0x0

    const/16 v82, 0x0

    const/16 v83, 0x0

    const/16 v84, 0x0

    const/16 v85, 0x0

    const-wide/16 v86, 0x0

    const/16 v88, 0x0

    const/16 v89, 0x0

    const/16 v90, 0x0

    const-wide/16 v91, 0x0

    const/16 v93, 0x0

    const/16 v94, 0x0

    const/16 v95, 0x0

    const/16 v96, 0x0

    const/16 v97, 0x0

    const-wide/16 v98, 0x0

    const/16 v100, 0x0

    const/16 v101, 0x0

    const/16 v102, 0x0

    const/16 v103, 0x0

    const v106, 0xfffffe

    const/16 v107, 0x0

    invoke-direct/range {v76 .. v107}, Landroidx/compose/ui/text/v4;-><init>(JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/graphics/drawscope/i;IIJLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/b1;Landroidx/compose/ui/text/style/j;IILandroidx/compose/ui/text/style/y;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object/from16 v5, v76

    invoke-virtual {v1, v5}, Landroidx/compose/ui/text/v4;->e0(Landroidx/compose/ui/text/v4;)Landroidx/compose/ui/text/v4;

    move-result-object v25

    .line 32
    invoke-static {}, Landroidx/compose/material3/nv;->U0()F

    move-result v5

    .line 33
    invoke-static {}, Landroidx/compose/material3/nv;->G0()F

    move-result v18

    .line 34
    sget v19, Landroidx/compose/material3/ju;->e:F

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x8

    move/from16 p6, v5

    move/from16 p8, v18

    move/from16 p7, v19

    move-object/from16 p11, v20

    move/from16 p9, v21

    move/from16 p10, v22

    move-object/from16 p5, v54

    .line 35
    invoke-static/range {p5 .. p11}, Landroidx/compose/foundation/layout/u9;->A(Landroidx/compose/ui/g0;FFFFILjava/lang/Object;)Landroidx/compose/ui/g0;

    move-result-object v5

    .line 36
    invoke-static {v5, v11}, Landroidx/compose/ui/focus/o0;->a(Landroidx/compose/ui/g0;Landroidx/compose/ui/focus/k0;)Landroidx/compose/ui/g0;

    move-result-object v5

    and-int/lit16 v11, v8, 0x1c00

    move-object/from16 p5, v1

    const/16 v1, 0x800

    if-ne v11, v1, :cond_55

    const/4 v1, 0x1

    goto :goto_3e

    :cond_55
    const/4 v1, 0x0

    .line 37
    :goto_3e
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    move-result-object v11

    if-nez v1, :cond_57

    .line 38
    invoke-virtual/range {v24 .. v24}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    move-result-object v1

    if-ne v11, v1, :cond_56

    goto :goto_3f

    :cond_56
    move-object/from16 v1, p4

    goto :goto_40

    .line 39
    :cond_57
    :goto_3f
    new-instance v11, Landroidx/compose/material3/du;

    move-object/from16 v1, p4

    invoke-direct {v11, v1}, Landroidx/compose/material3/du;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 40
    invoke-interface {v15, v11}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 41
    :goto_40
    check-cast v11, Lkotlin/jvm/functions/Function1;

    invoke-static {v5, v11}, Landroidx/compose/ui/focus/f;->a(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    move-result-object v5

    .line 42
    invoke-interface {v15, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v11

    and-int/lit16 v1, v8, 0x380

    move/from16 v18, v8

    const/16 v8, 0x100

    if-ne v1, v8, :cond_58

    const/4 v1, 0x1

    goto :goto_41

    :cond_58
    const/4 v1, 0x0

    :goto_41
    or-int/2addr v1, v11

    invoke-interface {v15, v9}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v8

    or-int/2addr v1, v8

    .line 43
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    move-result-object v8

    if-nez v1, :cond_5a

    .line 44
    invoke-virtual/range {v24 .. v24}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    move-result-object v1

    if-ne v8, v1, :cond_59

    goto :goto_42

    :cond_59
    move/from16 v1, p3

    goto :goto_43

    .line 45
    :cond_5a
    :goto_42
    new-instance v8, Landroidx/compose/material3/eu;

    move/from16 v1, p3

    invoke-direct {v8, v0, v1, v9}, Landroidx/compose/material3/eu;-><init>(Ljava/lang/String;ZLjava/lang/String;)V

    .line 46
    invoke-interface {v15, v8}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 47
    :goto_43
    check-cast v8, Lkotlin/jvm/functions/Function1;

    const/4 v0, 0x1

    const/4 v9, 0x0

    const/4 v11, 0x0

    invoke-static {v5, v11, v8, v0, v9}, Landroidx/compose/ui/semantics/y;->f(Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    move-result-object v26

    .line 48
    sget-object v8, Landroidx/compose/foundation/text/input/p$c;->b:Landroidx/compose/foundation/text/input/p$c;

    .line 49
    new-instance v0, Landroidx/compose/ui/graphics/l5;

    move-object/from16 p6, v12

    move-object/from16 p7, v13

    invoke-virtual {v7, v11}, Landroidx/compose/material3/j40;->f(Z)J

    move-result-wide v12

    invoke-direct {v0, v12, v13, v9}, Landroidx/compose/ui/graphics/l5;-><init>(JLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 50
    new-instance v27, Landroidx/compose/foundation/text/m5;

    sget-object v5, Landroidx/compose/ui/text/input/t;->b:Landroidx/compose/ui/text/input/t$a;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 51
    invoke-static {}, Landroidx/compose/ui/text/input/t;->g()I

    move-result v31

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v32, 0x0

    const/16 v35, 0x77

    const/16 v36, 0x0

    .line 52
    invoke-direct/range {v27 .. v36}, Landroidx/compose/foundation/text/m5;-><init>(ILjava/lang/Boolean;IILandroidx/compose/ui/text/input/p0;Ljava/lang/Boolean;La1/e;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    and-int/lit8 v5, v18, 0x70

    const/16 v12, 0x20

    if-ne v5, v12, :cond_5b

    const/4 v5, 0x1

    goto :goto_44

    :cond_5b
    move v5, v11

    :goto_44
    and-int/lit8 v12, v18, 0xe

    const/4 v13, 0x4

    if-ne v12, v13, :cond_5c

    const/4 v13, 0x1

    goto :goto_45

    :cond_5c
    move v13, v11

    :goto_45
    or-int/2addr v5, v13

    .line 53
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    move-result-object v13

    if-nez v5, :cond_5e

    .line 54
    invoke-virtual/range {v24 .. v24}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    move-result-object v5

    if-ne v13, v5, :cond_5d

    goto :goto_46

    :cond_5d
    move-object/from16 v5, p1

    move-object/from16 p8, v8

    move-object/from16 v8, p2

    goto :goto_47

    .line 55
    :cond_5e
    :goto_46
    new-instance v13, Landroidx/compose/material3/fu;

    move-object/from16 v5, p1

    move-object/from16 p8, v8

    move-object/from16 v8, p2

    invoke-direct {v13, v8, v5}, Landroidx/compose/material3/fu;-><init>(Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/input/q;)V

    .line 56
    invoke-interface {v15, v13}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 57
    :goto_47
    move-object/from16 v28, v13

    check-cast v28, Landroidx/compose/foundation/text/input/f;

    .line 58
    sget-object v29, Landroidx/compose/material3/n40;->a:Landroidx/compose/material3/n40;

    const/16 v13, 0x36

    if-nez v3, :cond_5f

    const v9, -0x33277df9

    .line 59
    invoke-interface {v15, v9}, Landroidx/compose/runtime/h0;->N(I)V

    invoke-interface {v15}, Landroidx/compose/runtime/h0;->J()V

    move-object/from16 p9, v0

    const/4 v9, 0x0

    goto :goto_48

    :cond_5f
    const v9, -0x33277df8

    invoke-interface {v15, v9}, Landroidx/compose/runtime/h0;->N(I)V

    .line 60
    new-instance v9, Landroidx/compose/material3/ju$c;

    invoke-direct {v9, v3}, Landroidx/compose/material3/ju$c;-><init>(Lkotlin/jvm/functions/Function2;)V

    const v11, 0x12bc937e

    move-object/from16 p9, v0

    const/4 v0, 0x1

    invoke-static {v11, v0, v9, v15, v13}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    move-result-object v9

    .line 61
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->J()V

    :goto_48
    if-nez v4, :cond_60

    const v0, -0x33244fdc

    .line 62
    invoke-interface {v15, v0}, Landroidx/compose/runtime/h0;->N(I)V

    invoke-interface {v15}, Landroidx/compose/runtime/h0;->J()V

    const/4 v11, 0x0

    goto :goto_49

    :cond_60
    const v0, -0x33244fdb

    invoke-interface {v15, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 63
    new-instance v0, Landroidx/compose/material3/ju$d;

    invoke-direct {v0, v4}, Landroidx/compose/material3/ju$d;-><init>(Lkotlin/jvm/functions/Function2;)V

    const v11, 0x22aefcbf

    const/4 v1, 0x1

    invoke-static {v11, v1, v0, v15, v13}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    move-result-object v0

    .line 64
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->J()V

    move-object v11, v0

    :goto_49
    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v34, 0xf

    const/16 v35, 0x0

    .line 65
    invoke-static/range {v29 .. v35}, Landroidx/compose/material3/n40;->o(Landroidx/compose/material3/n40;FFFFILjava/lang/Object;)Landroidx/compose/foundation/layout/g8;

    move-result-object v0

    .line 66
    new-instance v1, Landroidx/compose/material3/ju$e;

    invoke-direct {v1, v7, v2, v14, v6}, Landroidx/compose/material3/ju$e;-><init>(Landroidx/compose/material3/j40;ZZLandroidx/compose/ui/graphics/j5;)V

    move-object/from16 p10, v0

    const v0, -0x5c791f98

    move-object/from16 v19, v7

    const/4 v7, 0x1

    invoke-static {v0, v7, v1, v15, v13}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    move-result-object v0

    or-int/lit16 v1, v12, 0x180

    shr-int/lit8 v13, v18, 0xc

    and-int/lit8 v13, v13, 0x70

    or-int/2addr v1, v13

    shr-int/lit8 v13, v10, 0x3

    and-int/lit16 v7, v13, 0x1c00

    or-int/2addr v1, v7

    shr-int/lit8 v7, v18, 0x3

    const/high16 v20, 0x1c00000

    and-int v7, v7, v20

    or-int v20, v1, v7

    and-int/lit8 v1, v13, 0xe

    const/high16 v7, 0xd80000

    or-int/2addr v1, v7

    and-int/lit8 v7, v13, 0x70

    or-int/2addr v1, v7

    shr-int/lit8 v7, v10, 0x9

    const v30, 0xe000

    and-int v7, v7, v30

    or-int/2addr v1, v7

    move v7, v14

    const/4 v14, 0x0

    move-object/from16 v47, v15

    const/4 v15, 0x0

    move/from16 v31, v7

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/16 v75, 0x1

    const/16 v22, 0x3060

    move-object/from16 v57, p5

    move/from16 v21, v1

    move-object/from16 v60, v3

    move-object/from16 v61, v4

    move-object/from16 v67, v6

    move/from16 v32, v13

    move-object/from16 v6, v17

    move/from16 v58, v18

    move-object/from16 v16, v19

    move-object/from16 v1, v29

    move-object/from16 v19, v47

    const/16 v72, 0x0

    const/16 v74, 0x0

    move-object/from16 v13, p7

    move-object/from16 v4, p8

    move-object/from16 v17, p10

    move-object/from16 v18, v0

    move v3, v2

    move-object v2, v5

    move/from16 v29, v10

    move v0, v12

    move-object/from16 v12, p6

    move-object/from16 v5, p13

    move-object v10, v9

    move-object/from16 v9, p14

    .line 67
    invoke-virtual/range {v1 .. v22}, Landroidx/compose/material3/n40;->p(Landroidx/compose/foundation/text/input/q;ZLandroidx/compose/foundation/text/input/p;Landroidx/compose/foundation/text/input/h;Landroidx/compose/foundation/interaction/h;Landroidx/compose/material3/v40;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/j40;Landroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)Landroidx/compose/foundation/text/input/o;

    move-result-object v1

    move v2, v3

    move-object v8, v4

    move-object v10, v6

    move-object/from16 v59, v9

    move-object/from16 v62, v12

    move-object/from16 v63, v13

    move-object v12, v5

    move-object/from16 v19, v16

    const/high16 v3, 0x6180000

    or-int/2addr v0, v3

    shr-int/lit8 v3, v58, 0x9

    and-int/lit16 v4, v3, 0x380

    or-int/2addr v0, v4

    and-int/lit16 v3, v3, 0x1c00

    or-int/2addr v0, v3

    shl-int/lit8 v3, v29, 0x3

    and-int v3, v3, v30

    or-int v16, v0, v3

    shr-int/lit8 v0, v29, 0x6

    and-int/lit16 v0, v0, 0x380

    and-int v3, v32, v30

    or-int v17, v0, v3

    const/16 v18, 0x200

    const/4 v9, 0x0

    move-object/from16 v0, p1

    move-object/from16 v11, p9

    move-object/from16 v108, p12

    move-object v13, v1

    move-object/from16 v5, v25

    move-object/from16 v1, v26

    move-object/from16 v6, v27

    move-object/from16 v7, v28

    move-object/from16 v15, v47

    move/from16 v3, v56

    move-object/from16 v4, v64

    move-object/from16 v14, v66

    .line 68
    invoke-static/range {v0 .. v18}, Landroidx/compose/foundation/text/b1;->C(Landroidx/compose/foundation/text/input/q;Landroidx/compose/ui/g0;ZZLandroidx/compose/foundation/text/input/c;Landroidx/compose/ui/text/v4;Landroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/input/f;Landroidx/compose/foundation/text/input/p;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/x1;Landroidx/compose/foundation/text/input/h;Landroidx/compose/foundation/text/input/o;Landroidx/compose/foundation/m6;Landroidx/compose/runtime/h0;III)V

    if-nez p3, :cond_61

    if-eqz v31, :cond_61

    move/from16 v0, v75

    goto :goto_4a

    :cond_61
    move/from16 v0, v74

    .line 69
    :goto_4a
    invoke-static/range {p3 .. p3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-interface {v15, v0}, Landroidx/compose/runtime/h0;->P(Z)Z

    move-result v5

    move-object/from16 v6, v108

    invoke-interface {v15, v6}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    move-result v7

    or-int/2addr v5, v7

    .line 70
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    move-result-object v7

    if-nez v5, :cond_62

    .line 71
    invoke-virtual/range {v24 .. v24}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    move-result-object v5

    if-ne v7, v5, :cond_63

    .line 72
    :cond_62
    new-instance v7, Landroidx/compose/material3/ju$f;

    const/4 v9, 0x0

    invoke-direct {v7, v0, v6, v9}, Landroidx/compose/material3/ju$f;-><init>(ZLandroidx/compose/ui/focus/s;Lkotlin/coroutines/Continuation;)V

    .line 73
    invoke-interface {v15, v7}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 74
    :cond_63
    check-cast v7, Lkotlin/jvm/functions/Function2;

    shr-int/lit8 v0, v58, 0x6

    and-int/lit8 v0, v0, 0xe

    invoke-static {v1, v7, v15, v0}, Landroidx/compose/runtime/y1;->i(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    move-result v0

    if-eqz v0, :cond_64

    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    :cond_64
    move v7, v2

    move v8, v3

    move-object/from16 v16, v12

    move-object/from16 v17, v14

    move-object/from16 v47, v15

    move-object/from16 v20, v23

    move-object/from16 v6, v54

    move-object/from16 v9, v57

    move-object/from16 v10, v59

    move-object/from16 v11, v60

    move-object/from16 v12, v61

    move-object/from16 v13, v62

    move-object/from16 v14, v63

    move-object/from16 v18, v67

    move-object v15, v4

    goto :goto_4b

    .line 75
    :cond_65
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->E()V

    move-object/from16 v6, p5

    move-object/from16 v12, p11

    move-object/from16 v13, p12

    move-object/from16 v16, p15

    move-object/from16 v17, p16

    move-object/from16 v18, p17

    move-object/from16 v19, p18

    move-object/from16 v20, p19

    move v7, v8

    move v8, v10

    move-object v9, v11

    move-object v10, v14

    move-object/from16 v47, v15

    move-object/from16 v11, p10

    move-object/from16 v14, p13

    move-object/from16 v15, p14

    .line 76
    :goto_4b
    invoke-interface/range {v47 .. v47}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    move-result-object v24

    if-eqz v24, :cond_66

    new-instance v0, Landroidx/compose/material3/gu;

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move/from16 v4, p3

    move-object/from16 v5, p4

    move/from16 v21, p21

    move/from16 v22, p22

    move/from16 v23, p23

    invoke-direct/range {v0 .. v23}, Landroidx/compose/material3/gu;-><init>(Landroidx/compose/material3/ju;Landroidx/compose/foundation/text/input/q;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZZLandroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/text/input/c;Landroidx/compose/foundation/text/input/h;Landroidx/compose/foundation/m6;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/j40;Landroidx/compose/foundation/interaction/j;III)V

    move-object/from16 v1, v24

    check-cast v1, Landroidx/compose/runtime/m6;

    invoke-virtual {v1, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    :cond_66
    return-void
.end method

.method public final r(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/j40;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;III)V
    .locals 69
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p8    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p9    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p10    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p11    # Landroidx/compose/material3/j40;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p12    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p13    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/material3/af;
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/String;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/String;",
            "Lkotlin/Unit;",
            ">;Z",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/g0;",
            "Z",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/material3/j40;",
            "Landroidx/compose/foundation/interaction/j;",
            "Landroidx/compose/runtime/h0;",
            "III)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p1

    .line 3
    move-object/from16 v9, p3

    .line 5
    move/from16 v10, p4

    .line 7
    move-object/from16 v11, p5

    .line 9
    move/from16 v12, p14

    .line 11
    move/from16 v13, p15

    .line 13
    move/from16 v14, p16

    .line 15
    const v1, 0x2c95da87

    .line 18
    move-object/from16 v2, p13

    .line 20
    invoke-interface {v2, v1}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 23
    move-result-object v2

    .line 24
    and-int/lit8 v3, v14, 0x1

    .line 26
    if-eqz v3, :cond_0

    .line 28
    or-int/lit8 v3, v12, 0x6

    .line 30
    goto :goto_1

    .line 31
    :cond_0
    and-int/lit8 v3, v12, 0x6

    .line 33
    if-nez v3, :cond_2

    .line 35
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 38
    move-result v3

    .line 39
    if-eqz v3, :cond_1

    .line 41
    const/4 v3, 0x4

    .line 42
    goto :goto_0

    .line 43
    :cond_1
    const/4 v3, 0x2

    .line 44
    :goto_0
    or-int/2addr v3, v12

    .line 45
    goto :goto_1

    .line 46
    :cond_2
    move v3, v12

    .line 47
    :goto_1
    and-int/lit8 v6, v14, 0x2

    .line 49
    if-eqz v6, :cond_4

    .line 51
    or-int/lit8 v3, v3, 0x30

    .line 53
    :cond_3
    move-object/from16 v6, p2

    .line 55
    goto :goto_3

    .line 56
    :cond_4
    and-int/lit8 v6, v12, 0x30

    .line 58
    if-nez v6, :cond_3

    .line 60
    move-object/from16 v6, p2

    .line 62
    invoke-interface {v2, v6}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 65
    move-result v15

    .line 66
    if-eqz v15, :cond_5

    .line 68
    const/16 v15, 0x20

    .line 70
    goto :goto_2

    .line 71
    :cond_5
    const/16 v15, 0x10

    .line 73
    :goto_2
    or-int/2addr v3, v15

    .line 74
    :goto_3
    and-int/lit8 v15, v14, 0x4

    .line 76
    const/16 v16, 0x80

    .line 78
    if-eqz v15, :cond_6

    .line 80
    or-int/lit16 v3, v3, 0x180

    .line 82
    goto :goto_5

    .line 83
    :cond_6
    and-int/lit16 v15, v12, 0x180

    .line 85
    if-nez v15, :cond_8

    .line 87
    invoke-interface {v2, v9}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 90
    move-result v15

    .line 91
    if-eqz v15, :cond_7

    .line 93
    const/16 v15, 0x100

    .line 95
    goto :goto_4

    .line 96
    :cond_7
    move/from16 v15, v16

    .line 98
    :goto_4
    or-int/2addr v3, v15

    .line 99
    :cond_8
    :goto_5
    and-int/lit8 v15, v14, 0x8

    .line 101
    if-eqz v15, :cond_9

    .line 103
    or-int/lit16 v3, v3, 0xc00

    .line 105
    goto :goto_7

    .line 106
    :cond_9
    and-int/lit16 v15, v12, 0xc00

    .line 108
    if-nez v15, :cond_b

    .line 110
    invoke-interface {v2, v10}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 113
    move-result v15

    .line 114
    if-eqz v15, :cond_a

    .line 116
    const/16 v15, 0x800

    .line 118
    goto :goto_6

    .line 119
    :cond_a
    const/16 v15, 0x400

    .line 121
    :goto_6
    or-int/2addr v3, v15

    .line 122
    :cond_b
    :goto_7
    and-int/lit8 v15, v14, 0x10

    .line 124
    if-eqz v15, :cond_c

    .line 126
    or-int/lit16 v3, v3, 0x6000

    .line 128
    goto :goto_9

    .line 129
    :cond_c
    and-int/lit16 v15, v12, 0x6000

    .line 131
    if-nez v15, :cond_e

    .line 133
    invoke-interface {v2, v11}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 136
    move-result v15

    .line 137
    if-eqz v15, :cond_d

    .line 139
    const/16 v15, 0x4000

    .line 141
    goto :goto_8

    .line 142
    :cond_d
    const/16 v15, 0x2000

    .line 144
    :goto_8
    or-int/2addr v3, v15

    .line 145
    :cond_e
    :goto_9
    and-int/lit8 v15, v14, 0x20

    .line 147
    const/high16 v19, 0x30000

    .line 149
    if-eqz v15, :cond_f

    .line 151
    or-int v3, v3, v19

    .line 153
    move-object/from16 v5, p6

    .line 155
    goto :goto_b

    .line 156
    :cond_f
    and-int v19, v12, v19

    .line 158
    move-object/from16 v5, p6

    .line 160
    if-nez v19, :cond_11

    .line 162
    invoke-interface {v2, v5}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 165
    move-result v19

    .line 166
    if-eqz v19, :cond_10

    .line 168
    const/high16 v19, 0x20000

    .line 170
    goto :goto_a

    .line 171
    :cond_10
    const/high16 v19, 0x10000

    .line 173
    :goto_a
    or-int v3, v3, v19

    .line 175
    :cond_11
    :goto_b
    and-int/lit8 v19, v14, 0x40

    .line 177
    const/high16 v20, 0x180000

    .line 179
    if-eqz v19, :cond_12

    .line 181
    or-int v3, v3, v20

    .line 183
    move/from16 v4, p7

    .line 185
    goto :goto_d

    .line 186
    :cond_12
    and-int v20, v12, v20

    .line 188
    move/from16 v4, p7

    .line 190
    if-nez v20, :cond_14

    .line 192
    invoke-interface {v2, v4}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 195
    move-result v20

    .line 196
    if-eqz v20, :cond_13

    .line 198
    const/high16 v20, 0x100000

    .line 200
    goto :goto_c

    .line 201
    :cond_13
    const/high16 v20, 0x80000

    .line 203
    :goto_c
    or-int v3, v3, v20

    .line 205
    :cond_14
    :goto_d
    and-int/lit16 v7, v14, 0x80

    .line 207
    const/high16 v20, 0xc00000

    .line 209
    if-eqz v7, :cond_15

    .line 211
    or-int v3, v3, v20

    .line 213
    move-object/from16 v8, p8

    .line 215
    goto :goto_f

    .line 216
    :cond_15
    and-int v20, v12, v20

    .line 218
    move-object/from16 v8, p8

    .line 220
    if-nez v20, :cond_17

    .line 222
    invoke-interface {v2, v8}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 225
    move-result v20

    .line 226
    if-eqz v20, :cond_16

    .line 228
    const/high16 v20, 0x800000

    .line 230
    goto :goto_e

    .line 231
    :cond_16
    const/high16 v20, 0x400000

    .line 233
    :goto_e
    or-int v3, v3, v20

    .line 235
    :cond_17
    :goto_f
    and-int/lit16 v1, v14, 0x100

    .line 237
    const/high16 v20, 0x6000000

    .line 239
    if-eqz v1, :cond_19

    .line 241
    or-int v3, v3, v20

    .line 243
    :cond_18
    move/from16 v20, v1

    .line 245
    move-object/from16 v1, p9

    .line 247
    goto :goto_11

    .line 248
    :cond_19
    and-int v20, v12, v20

    .line 250
    if-nez v20, :cond_18

    .line 252
    move/from16 v20, v1

    .line 254
    move-object/from16 v1, p9

    .line 256
    invoke-interface {v2, v1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 259
    move-result v21

    .line 260
    if-eqz v21, :cond_1a

    .line 262
    const/high16 v21, 0x4000000

    .line 264
    goto :goto_10

    .line 265
    :cond_1a
    const/high16 v21, 0x2000000

    .line 267
    :goto_10
    or-int v3, v3, v21

    .line 269
    :goto_11
    and-int/lit16 v1, v14, 0x200

    .line 271
    const/high16 v21, 0x30000000

    .line 273
    if-eqz v1, :cond_1c

    .line 275
    or-int v3, v3, v21

    .line 277
    :cond_1b
    move/from16 v21, v1

    .line 279
    move-object/from16 v1, p10

    .line 281
    goto :goto_13

    .line 282
    :cond_1c
    and-int v21, v12, v21

    .line 284
    if-nez v21, :cond_1b

    .line 286
    move/from16 v21, v1

    .line 288
    move-object/from16 v1, p10

    .line 290
    invoke-interface {v2, v1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 293
    move-result v22

    .line 294
    if-eqz v22, :cond_1d

    .line 296
    const/high16 v22, 0x20000000

    .line 298
    goto :goto_12

    .line 299
    :cond_1d
    const/high16 v22, 0x10000000

    .line 301
    :goto_12
    or-int v3, v3, v22

    .line 303
    :goto_13
    and-int/lit8 v22, v13, 0x6

    .line 305
    if-nez v22, :cond_20

    .line 307
    and-int/lit16 v1, v14, 0x400

    .line 309
    if-nez v1, :cond_1e

    .line 311
    move-object/from16 v1, p11

    .line 313
    invoke-interface {v2, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 316
    move-result v22

    .line 317
    if-eqz v22, :cond_1f

    .line 319
    const/16 v22, 0x4

    .line 321
    goto :goto_14

    .line 322
    :cond_1e
    move-object/from16 v1, p11

    .line 324
    :cond_1f
    const/16 v22, 0x2

    .line 326
    :goto_14
    or-int v22, v13, v22

    .line 328
    goto :goto_15

    .line 329
    :cond_20
    move-object/from16 v1, p11

    .line 331
    move/from16 v22, v13

    .line 333
    :goto_15
    and-int/lit16 v1, v14, 0x800

    .line 335
    if-eqz v1, :cond_22

    .line 337
    or-int/lit8 v22, v22, 0x30

    .line 339
    move/from16 p13, v1

    .line 341
    :cond_21
    :goto_16
    move/from16 v1, v22

    .line 343
    goto :goto_18

    .line 344
    :cond_22
    and-int/lit8 v23, v13, 0x30

    .line 346
    move/from16 p13, v1

    .line 348
    move-object/from16 v1, p12

    .line 350
    if-nez v23, :cond_21

    .line 352
    invoke-interface {v2, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 355
    move-result v23

    .line 356
    if-eqz v23, :cond_23

    .line 358
    const/16 v17, 0x20

    .line 360
    goto :goto_17

    .line 361
    :cond_23
    const/16 v17, 0x10

    .line 363
    :goto_17
    or-int v22, v22, v17

    .line 365
    goto :goto_16

    .line 366
    :goto_18
    and-int/lit16 v4, v14, 0x1000

    .line 368
    if-eqz v4, :cond_25

    .line 370
    or-int/lit16 v1, v1, 0x180

    .line 372
    :cond_24
    move-object/from16 v4, p0

    .line 374
    goto :goto_19

    .line 375
    :cond_25
    and-int/lit16 v4, v13, 0x180

    .line 377
    if-nez v4, :cond_24

    .line 379
    move-object/from16 v4, p0

    .line 381
    invoke-interface {v2, v4}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 384
    move-result v17

    .line 385
    if-eqz v17, :cond_26

    .line 387
    const/16 v16, 0x100

    .line 389
    :cond_26
    or-int v1, v1, v16

    .line 391
    :goto_19
    const v16, 0x12492493

    .line 394
    and-int v4, v3, v16

    .line 396
    const v12, 0x12492492

    .line 399
    if-ne v4, v12, :cond_28

    .line 401
    and-int/lit16 v4, v1, 0x93

    .line 403
    const/16 v12, 0x92

    .line 405
    if-eq v4, v12, :cond_27

    .line 407
    goto :goto_1a

    .line 408
    :cond_27
    const/4 v4, 0x0

    .line 409
    goto :goto_1b

    .line 410
    :cond_28
    :goto_1a
    const/4 v4, 0x1

    .line 411
    :goto_1b
    and-int/lit8 v12, v3, 0x1

    .line 413
    invoke-interface {v2, v4, v12}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 416
    move-result v4

    .line 417
    if-eqz v4, :cond_46

    .line 419
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->u0()V

    .line 422
    and-int/lit8 v4, p14, 0x1

    .line 424
    if-eqz v4, :cond_2b

    .line 426
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->H()Z

    .line 429
    move-result v4

    .line 430
    if-eqz v4, :cond_29

    .line 432
    goto :goto_1c

    .line 433
    :cond_29
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->E()V

    .line 436
    and-int/lit16 v4, v14, 0x400

    .line 438
    if-eqz v4, :cond_2a

    .line 440
    and-int/lit8 v1, v1, -0xf

    .line 442
    :cond_2a
    move-object/from16 v6, p10

    .line 444
    move-object/from16 v7, p11

    .line 446
    move-object/from16 v20, p12

    .line 448
    move-object v15, v2

    .line 449
    move-object v4, v5

    .line 450
    move/from16 v2, p7

    .line 452
    move-object/from16 v5, p9

    .line 454
    goto/16 :goto_22

    .line 456
    :cond_2b
    :goto_1c
    if-eqz v15, :cond_2c

    .line 458
    sget-object v4, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 460
    goto :goto_1d

    .line 461
    :cond_2c
    move-object v4, v5

    .line 462
    :goto_1d
    if-eqz v19, :cond_2d

    .line 464
    const/4 v5, 0x1

    .line 465
    goto :goto_1e

    .line 466
    :cond_2d
    move/from16 v5, p7

    .line 468
    :goto_1e
    if-eqz v7, :cond_2e

    .line 470
    const/4 v8, 0x0

    .line 471
    :cond_2e
    if-eqz v20, :cond_2f

    .line 473
    const/4 v7, 0x0

    .line 474
    goto :goto_1f

    .line 475
    :cond_2f
    move-object/from16 v7, p9

    .line 477
    :goto_1f
    if-eqz v21, :cond_30

    .line 479
    const/16 v67, 0x0

    .line 481
    goto :goto_20

    .line 482
    :cond_30
    move-object/from16 v67, p10

    .line 484
    :goto_20
    and-int/lit16 v15, v14, 0x400

    .line 486
    if-eqz v15, :cond_31

    .line 488
    shl-int/lit8 v15, v1, 0x3

    .line 490
    and-int/lit16 v15, v15, 0x1c00

    .line 492
    const/16 v62, 0x0

    .line 494
    const/16 v63, 0x0

    .line 496
    const-wide/16 v16, 0x0

    .line 498
    const-wide/16 v18, 0x0

    .line 500
    const-wide/16 v20, 0x0

    .line 502
    const-wide/16 v22, 0x0

    .line 504
    const/16 v24, 0x0

    .line 506
    const-wide/16 v25, 0x0

    .line 508
    const-wide/16 v27, 0x0

    .line 510
    const-wide/16 v29, 0x0

    .line 512
    const-wide/16 v31, 0x0

    .line 514
    const-wide/16 v33, 0x0

    .line 516
    const-wide/16 v35, 0x0

    .line 518
    const-wide/16 v37, 0x0

    .line 520
    const-wide/16 v39, 0x0

    .line 522
    const-wide/16 v41, 0x0

    .line 524
    const-wide/16 v43, 0x0

    .line 526
    const-wide/16 v45, 0x0

    .line 528
    const-wide/16 v47, 0x0

    .line 530
    const-wide/16 v49, 0x0

    .line 532
    const-wide/16 v51, 0x0

    .line 534
    const-wide/16 v53, 0x0

    .line 536
    const-wide/16 v55, 0x0

    .line 538
    const-wide/16 v57, 0x0

    .line 540
    const-wide/16 v59, 0x0

    .line 542
    const v65, 0x7fffff

    .line 545
    move-object/from16 v61, v2

    .line 547
    move/from16 v64, v15

    .line 549
    move-object/from16 v15, p0

    .line 551
    invoke-virtual/range {v15 .. v65}, Landroidx/compose/material3/ju;->Y(JJJJLandroidx/compose/foundation/text/selection/v5;JJJJJJJJJJJJJJJJJJLandroidx/compose/runtime/h0;IIII)Landroidx/compose/material3/j40;

    .line 554
    move-result-object v2

    .line 555
    move-object/from16 v15, v61

    .line 557
    and-int/lit8 v1, v1, -0xf

    .line 559
    goto :goto_21

    .line 560
    :cond_31
    move-object v15, v2

    .line 561
    move-object/from16 v2, p11

    .line 563
    :goto_21
    move-object v6, v7

    .line 564
    move-object v7, v2

    .line 565
    move v2, v5

    .line 566
    move-object v5, v6

    .line 567
    if-eqz p13, :cond_32

    .line 569
    move-object/from16 v6, v67

    .line 571
    const/16 v20, 0x0

    .line 573
    goto :goto_22

    .line 574
    :cond_32
    move-object/from16 v20, p12

    .line 576
    move-object/from16 v6, v67

    .line 578
    :goto_22
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->i0()V

    .line 581
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 584
    move-result v16

    .line 585
    if-eqz v16, :cond_33

    .line 587
    const-string v12, "androidx.compose.material3.SearchBarDefaults.InputField (SearchBar.kt:1655)"

    .line 589
    const v13, 0x2c95da87

    .line 592
    invoke-static {v13, v3, v1, v12}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 595
    :cond_33
    if-nez v20, :cond_35

    .line 597
    const v1, 0x72aba354

    .line 600
    invoke-interface {v15, v1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 603
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 606
    move-result-object v1

    .line 607
    sget-object v12, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 609
    invoke-virtual {v12}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 612
    move-result-object v12

    .line 613
    if-ne v1, v12, :cond_34

    .line 615
    invoke-static {}, Landroidx/compose/foundation/interaction/i;->a()Landroidx/compose/foundation/interaction/j;

    .line 618
    move-result-object v1

    .line 619
    invoke-interface {v15, v1}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 622
    :cond_34
    check-cast v1, Landroidx/compose/foundation/interaction/j;

    .line 624
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->J()V

    .line 627
    move-object v13, v1

    .line 628
    :goto_23
    const/4 v1, 0x0

    .line 629
    goto :goto_24

    .line 630
    :cond_35
    const v1, 0x5e89a7e3

    .line 633
    invoke-interface {v15, v1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 636
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->J()V

    .line 639
    move-object/from16 v13, v20

    .line 641
    goto :goto_23

    .line 642
    :goto_24
    invoke-static {v13, v15, v1}, Landroidx/compose/foundation/interaction/d;->a(Landroidx/compose/foundation/interaction/h;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 645
    move-result-object v12

    .line 646
    invoke-interface {v12}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 649
    move-result-object v1

    .line 650
    check-cast v1, Ljava/lang/Boolean;

    .line 652
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 655
    move-result v1

    .line 656
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 659
    move-result-object v12

    .line 660
    sget-object v21, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 662
    move-object/from16 p6, v4

    .line 664
    invoke-virtual/range {v21 .. v21}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 667
    move-result-object v4

    .line 668
    if-ne v12, v4, :cond_36

    .line 670
    new-instance v12, Landroidx/compose/ui/focus/k0;

    .line 672
    invoke-direct {v12}, Landroidx/compose/ui/focus/k0;-><init>()V

    .line 675
    invoke-interface {v15, v12}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 678
    :cond_36
    check-cast v12, Landroidx/compose/ui/focus/k0;

    .line 680
    invoke-static {}, Landroidx/compose/ui/platform/o1;->n()Landroidx/compose/runtime/g6;

    .line 683
    move-result-object v4

    .line 684
    invoke-interface {v15, v4}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 687
    move-result-object v4

    .line 688
    check-cast v4, Landroidx/compose/ui/focus/s;

    .line 690
    move-object/from16 v17, v4

    .line 692
    sget v4, Landroidx/compose/material3/qs$b;->Q:I

    .line 694
    move-object/from16 v18, v5

    .line 696
    const/4 v5, 0x0

    .line 697
    invoke-static {v4, v15, v5}, Landroidx/compose/material3/internal/m3;->b(ILandroidx/compose/runtime/h0;I)Ljava/lang/String;

    .line 700
    move-result-object v4

    .line 701
    move-object/from16 v19, v6

    .line 703
    sget v6, Landroidx/compose/material3/qs$b;->T:I

    .line 705
    invoke-static {v6, v15, v5}, Landroidx/compose/material3/internal/m3;->b(ILandroidx/compose/runtime/h0;I)Ljava/lang/String;

    .line 708
    move-result-object v6

    .line 709
    invoke-static {}, Landroidx/compose/material3/q50;->I()Landroidx/compose/runtime/g6;

    .line 712
    move-result-object v5

    .line 713
    invoke-interface {v15, v5}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 716
    move-result-object v5

    .line 717
    check-cast v5, Landroidx/compose/ui/text/v4;

    .line 719
    invoke-virtual {v5}, Landroidx/compose/ui/text/v4;->t()J

    .line 722
    move-result-wide v22

    .line 723
    const-wide/16 v24, 0x10

    .line 725
    cmp-long v5, v22, v24

    .line 727
    if-eqz v5, :cond_37

    .line 729
    :goto_25
    move-wide/from16 v25, v22

    .line 731
    goto :goto_26

    .line 732
    :cond_37
    const/4 v5, 0x0

    .line 733
    invoke-virtual {v7, v2, v5, v1}, Landroidx/compose/material3/j40;->f0(ZZZ)J

    .line 736
    move-result-wide v22

    .line 737
    goto :goto_25

    .line 738
    :goto_26
    invoke-static {}, Landroidx/compose/material3/nv;->U0()F

    .line 741
    move-result v5

    .line 742
    invoke-static {}, Landroidx/compose/material3/nv;->G0()F

    .line 745
    move-result v22

    .line 746
    sget v23, Landroidx/compose/material3/ju;->e:F

    .line 748
    const/16 v24, 0x0

    .line 750
    const/16 v27, 0x0

    .line 752
    const/16 v28, 0x8

    .line 754
    move/from16 p7, v5

    .line 756
    move/from16 p9, v22

    .line 758
    move/from16 p8, v23

    .line 760
    move-object/from16 p12, v24

    .line 762
    move/from16 p10, v27

    .line 764
    move/from16 p11, v28

    .line 766
    invoke-static/range {p6 .. p12}, Landroidx/compose/foundation/layout/u9;->A(Landroidx/compose/ui/g0;FFFFILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 769
    move-result-object v5

    .line 770
    move-object/from16 v22, p6

    .line 772
    invoke-static {v5, v12}, Landroidx/compose/ui/focus/o0;->a(Landroidx/compose/ui/g0;Landroidx/compose/ui/focus/k0;)Landroidx/compose/ui/g0;

    .line 775
    move-result-object v5

    .line 776
    const v12, 0xe000

    .line 779
    and-int/2addr v12, v3

    .line 780
    move/from16 p6, v1

    .line 782
    const/16 v1, 0x4000

    .line 784
    if-ne v12, v1, :cond_38

    .line 786
    const/4 v1, 0x1

    .line 787
    goto :goto_27

    .line 788
    :cond_38
    const/4 v1, 0x0

    .line 789
    :goto_27
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 792
    move-result-object v12

    .line 793
    if-nez v1, :cond_39

    .line 795
    invoke-virtual/range {v21 .. v21}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 798
    move-result-object v1

    .line 799
    if-ne v12, v1, :cond_3a

    .line 801
    :cond_39
    new-instance v12, Landroidx/compose/material3/ut;

    .line 803
    invoke-direct {v12, v11}, Landroidx/compose/material3/ut;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 806
    invoke-interface {v15, v12}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 809
    :cond_3a
    check-cast v12, Lkotlin/jvm/functions/Function1;

    .line 811
    invoke-static {v5, v12}, Landroidx/compose/ui/focus/f;->a(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    .line 814
    move-result-object v1

    .line 815
    invoke-interface {v15, v4}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 818
    move-result v5

    .line 819
    and-int/lit16 v12, v3, 0x1c00

    .line 821
    move/from16 v23, v2

    .line 823
    const/16 v2, 0x800

    .line 825
    if-ne v12, v2, :cond_3b

    .line 827
    const/4 v2, 0x1

    .line 828
    goto :goto_28

    .line 829
    :cond_3b
    const/4 v2, 0x0

    .line 830
    :goto_28
    or-int/2addr v2, v5

    .line 831
    invoke-interface {v15, v6}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 834
    move-result v5

    .line 835
    or-int/2addr v2, v5

    .line 836
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 839
    move-result-object v5

    .line 840
    if-nez v2, :cond_3c

    .line 842
    invoke-virtual/range {v21 .. v21}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 845
    move-result-object v2

    .line 846
    if-ne v5, v2, :cond_3d

    .line 848
    :cond_3c
    new-instance v5, Landroidx/compose/material3/au;

    .line 850
    invoke-direct {v5, v4, v10, v6}, Landroidx/compose/material3/au;-><init>(Ljava/lang/String;ZLjava/lang/String;)V

    .line 853
    invoke-interface {v15, v5}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 856
    :cond_3d
    check-cast v5, Lkotlin/jvm/functions/Function1;

    .line 858
    const/4 v2, 0x1

    .line 859
    const/4 v4, 0x0

    .line 860
    const/4 v6, 0x0

    .line 861
    invoke-static {v1, v4, v5, v2, v6}, Landroidx/compose/ui/semantics/y;->f(Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 864
    move-result-object v12

    .line 865
    invoke-static {}, Landroidx/compose/material3/q50;->I()Landroidx/compose/runtime/g6;

    .line 868
    move-result-object v1

    .line 869
    invoke-interface {v15, v1}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 872
    move-result-object v1

    .line 873
    check-cast v1, Landroidx/compose/ui/text/v4;

    .line 875
    new-instance v24, Landroidx/compose/ui/text/v4;

    .line 877
    const/16 v52, 0x0

    .line 879
    const/16 v53, 0x0

    .line 881
    const-wide/16 v27, 0x0

    .line 883
    const/16 v29, 0x0

    .line 885
    const/16 v30, 0x0

    .line 887
    const/16 v31, 0x0

    .line 889
    const/16 v32, 0x0

    .line 891
    const/16 v33, 0x0

    .line 893
    const-wide/16 v34, 0x0

    .line 895
    const/16 v36, 0x0

    .line 897
    const/16 v37, 0x0

    .line 899
    const/16 v38, 0x0

    .line 901
    const-wide/16 v39, 0x0

    .line 903
    const/16 v41, 0x0

    .line 905
    const/16 v42, 0x0

    .line 907
    const/16 v43, 0x0

    .line 909
    const/16 v44, 0x0

    .line 911
    const/16 v45, 0x0

    .line 913
    const-wide/16 v46, 0x0

    .line 915
    const/16 v48, 0x0

    .line 917
    const/16 v49, 0x0

    .line 919
    const/16 v50, 0x0

    .line 921
    const/16 v51, 0x0

    .line 923
    const v54, 0xfffffe

    .line 926
    const/16 v55, 0x0

    .line 928
    invoke-direct/range {v24 .. v55}, Landroidx/compose/ui/text/v4;-><init>(JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/graphics/drawscope/i;IIJLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/b1;Landroidx/compose/ui/text/style/j;IILandroidx/compose/ui/text/style/y;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 931
    move-object/from16 v2, v24

    .line 933
    invoke-virtual {v1, v2}, Landroidx/compose/ui/text/v4;->e0(Landroidx/compose/ui/text/v4;)Landroidx/compose/ui/text/v4;

    .line 936
    move-result-object v24

    .line 937
    new-instance v14, Landroidx/compose/ui/graphics/l5;

    .line 939
    const/4 v1, 0x0

    .line 940
    invoke-virtual {v7, v1}, Landroidx/compose/material3/j40;->f(Z)J

    .line 943
    move-result-wide v4

    .line 944
    const/4 v2, 0x0

    .line 945
    invoke-direct {v14, v4, v5, v2}, Landroidx/compose/ui/graphics/l5;-><init>(JLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 948
    new-instance v6, Landroidx/compose/foundation/text/m5;

    .line 950
    sget-object v4, Landroidx/compose/ui/text/input/t;->b:Landroidx/compose/ui/text/input/t$a;

    .line 952
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 955
    invoke-static {}, Landroidx/compose/ui/text/input/t;->g()I

    .line 958
    move-result v29

    .line 959
    const/16 v31, 0x0

    .line 961
    const/16 v32, 0x0

    .line 963
    const/16 v26, 0x0

    .line 965
    const/16 v27, 0x0

    .line 967
    const/16 v28, 0x0

    .line 969
    const/16 v30, 0x0

    .line 971
    const/16 v33, 0x77

    .line 973
    const/16 v34, 0x0

    .line 975
    move-object/from16 v25, v6

    .line 977
    invoke-direct/range {v25 .. v34}, Landroidx/compose/foundation/text/m5;-><init>(ILjava/lang/Boolean;IILandroidx/compose/ui/text/input/p0;Ljava/lang/Boolean;La1/e;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 980
    and-int/lit16 v4, v3, 0x380

    .line 982
    const/16 v5, 0x100

    .line 984
    if-ne v4, v5, :cond_3e

    .line 986
    const/4 v4, 0x1

    .line 987
    goto :goto_29

    .line 988
    :cond_3e
    move v4, v1

    .line 989
    :goto_29
    and-int/lit8 v5, v3, 0xe

    .line 991
    const/4 v6, 0x4

    .line 992
    if-ne v5, v6, :cond_3f

    .line 994
    const/4 v6, 0x1

    .line 995
    goto :goto_2a

    .line 996
    :cond_3f
    move v6, v1

    .line 997
    :goto_2a
    or-int/2addr v4, v6

    .line 998
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 1001
    move-result-object v6

    .line 1002
    if-nez v4, :cond_40

    .line 1004
    invoke-virtual/range {v21 .. v21}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 1007
    move-result-object v4

    .line 1008
    if-ne v6, v4, :cond_41

    .line 1010
    :cond_40
    new-instance v6, Landroidx/compose/material3/bu;

    .line 1012
    invoke-direct {v6, v9, v0}, Landroidx/compose/material3/bu;-><init>(Lkotlin/jvm/functions/Function1;Ljava/lang/String;)V

    .line 1015
    invoke-interface {v15, v6}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 1018
    :cond_41
    move-object/from16 v31, v6

    .line 1020
    check-cast v31, Lkotlin/jvm/functions/Function1;

    .line 1022
    new-instance v26, Landroidx/compose/foundation/text/k5;

    .line 1024
    const/16 v33, 0x2f

    .line 1026
    const/16 v34, 0x0

    .line 1028
    const/16 v27, 0x0

    .line 1030
    const/16 v28, 0x0

    .line 1032
    const/16 v29, 0x0

    .line 1034
    const/16 v30, 0x0

    .line 1036
    const/16 v32, 0x0

    .line 1038
    invoke-direct/range {v26 .. v34}, Landroidx/compose/foundation/text/k5;-><init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 1041
    new-instance v0, Landroidx/compose/material3/ju$h;

    .line 1043
    move-object v4, v13

    .line 1044
    move v13, v3

    .line 1045
    move-object v3, v4

    .line 1046
    move-object/from16 v4, v18

    .line 1048
    move/from16 v18, v5

    .line 1050
    move-object v5, v4

    .line 1051
    move/from16 v16, v1

    .line 1053
    move-object v4, v8

    .line 1054
    move-object/from16 v68, v17

    .line 1056
    move-object/from16 v6, v19

    .line 1058
    move-object/from16 v1, p1

    .line 1060
    move/from16 v8, p6

    .line 1062
    move-object/from16 v17, v2

    .line 1064
    move/from16 v2, v23

    .line 1066
    invoke-direct/range {v0 .. v8}, Landroidx/compose/material3/ju$h;-><init>(Ljava/lang/String;ZLandroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/j40;Z)V

    .line 1069
    move-object/from16 v27, v4

    .line 1071
    move-object/from16 v28, v5

    .line 1073
    move-object/from16 v67, v6

    .line 1075
    move-object/from16 v23, v7

    .line 1077
    move/from16 v29, v8

    .line 1079
    const/16 v1, 0x36

    .line 1081
    const v4, -0x308389bc

    .line 1084
    const/4 v5, 0x1

    .line 1085
    invoke-static {v4, v5, v0, v15, v1}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 1088
    move-result-object v0

    .line 1089
    const/high16 v1, 0x6180000

    .line 1091
    or-int v1, v18, v1

    .line 1093
    and-int/lit8 v4, v13, 0x70

    .line 1095
    or-int/2addr v1, v4

    .line 1096
    shr-int/lit8 v4, v13, 0x9

    .line 1098
    and-int/lit16 v6, v4, 0x1c00

    .line 1100
    or-int/2addr v1, v6

    .line 1101
    const/4 v11, 0x0

    .line 1102
    move-object v13, v3

    .line 1103
    move v3, v2

    .line 1104
    move-object v2, v12

    .line 1105
    const/4 v12, 0x0

    .line 1106
    move v6, v4

    .line 1107
    const/4 v4, 0x0

    .line 1108
    const/4 v8, 0x1

    .line 1109
    const/4 v9, 0x0

    .line 1110
    const/4 v10, 0x0

    .line 1111
    const/high16 v18, 0x30000

    .line 1113
    const/16 v19, 0x1e10

    .line 1115
    move-object/from16 v7, v25

    .line 1117
    move/from16 v25, v6

    .line 1119
    move-object v6, v7

    .line 1120
    move/from16 v17, v1

    .line 1122
    move/from16 v66, v5

    .line 1124
    move-object/from16 v5, v24

    .line 1126
    move-object/from16 v7, v26

    .line 1128
    move-object/from16 v1, p2

    .line 1130
    move/from16 v24, v16

    .line 1132
    move-object/from16 v16, v15

    .line 1134
    move-object v15, v0

    .line 1135
    move-object/from16 v0, p1

    .line 1137
    invoke-static/range {v0 .. v19}, Landroidx/compose/foundation/text/b1;->G(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZZLandroidx/compose/ui/text/v4;Landroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/k5;ZIILandroidx/compose/ui/text/input/j1;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/x1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;III)V

    .line 1140
    move v2, v3

    .line 1141
    move-object/from16 v15, v16

    .line 1143
    if-nez p4, :cond_42

    .line 1145
    if-eqz v29, :cond_42

    .line 1147
    move/from16 v12, v66

    .line 1149
    goto :goto_2b

    .line 1150
    :cond_42
    move/from16 v12, v24

    .line 1152
    :goto_2b
    invoke-static/range {p4 .. p4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 1155
    move-result-object v0

    .line 1156
    invoke-interface {v15, v12}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 1159
    move-result v1

    .line 1160
    move-object/from16 v4, v68

    .line 1162
    invoke-interface {v15, v4}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 1165
    move-result v3

    .line 1166
    or-int/2addr v1, v3

    .line 1167
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 1170
    move-result-object v3

    .line 1171
    if-nez v1, :cond_43

    .line 1173
    invoke-virtual/range {v21 .. v21}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 1176
    move-result-object v1

    .line 1177
    if-ne v3, v1, :cond_44

    .line 1179
    :cond_43
    new-instance v3, Landroidx/compose/material3/ju$i;

    .line 1181
    const/4 v6, 0x0

    .line 1182
    invoke-direct {v3, v12, v4, v6}, Landroidx/compose/material3/ju$i;-><init>(ZLandroidx/compose/ui/focus/s;Lkotlin/coroutines/Continuation;)V

    .line 1185
    invoke-interface {v15, v3}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 1188
    :cond_44
    check-cast v3, Lkotlin/jvm/functions/Function2;

    .line 1190
    and-int/lit8 v1, v25, 0xe

    .line 1192
    invoke-static {v0, v3, v15, v1}, Landroidx/compose/runtime/y1;->i(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 1195
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 1198
    move-result v0

    .line 1199
    if-eqz v0, :cond_45

    .line 1201
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 1204
    :cond_45
    move v8, v2

    .line 1205
    move-object/from16 v13, v20

    .line 1207
    move-object/from16 v7, v22

    .line 1209
    move-object/from16 v12, v23

    .line 1211
    move-object/from16 v9, v27

    .line 1213
    move-object/from16 v10, v28

    .line 1215
    move-object/from16 v11, v67

    .line 1217
    goto :goto_2c

    .line 1218
    :cond_46
    move-object v15, v2

    .line 1219
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->E()V

    .line 1222
    move-object/from16 v10, p9

    .line 1224
    move-object/from16 v11, p10

    .line 1226
    move-object/from16 v12, p11

    .line 1228
    move-object/from16 v13, p12

    .line 1230
    move-object v7, v5

    .line 1231
    move-object v9, v8

    .line 1232
    move/from16 v8, p7

    .line 1234
    :goto_2c
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 1237
    move-result-object v17

    .line 1238
    if-eqz v17, :cond_47

    .line 1240
    new-instance v0, Landroidx/compose/material3/cu;

    .line 1242
    move-object/from16 v1, p0

    .line 1244
    move-object/from16 v2, p1

    .line 1246
    move-object/from16 v3, p2

    .line 1248
    move-object/from16 v4, p3

    .line 1250
    move/from16 v5, p4

    .line 1252
    move-object/from16 v6, p5

    .line 1254
    move/from16 v14, p14

    .line 1256
    move/from16 v15, p15

    .line 1258
    move/from16 v16, p16

    .line 1260
    invoke-direct/range {v0 .. v16}, Landroidx/compose/material3/cu;-><init>(Landroidx/compose/material3/ju;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/j40;Landroidx/compose/foundation/interaction/j;III)V

    .line 1263
    move-object/from16 v1, v17

    .line 1265
    check-cast v1, Landroidx/compose/runtime/m6;

    .line 1267
    invoke-virtual {v1, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 1270
    :cond_47
    return-void
.end method
