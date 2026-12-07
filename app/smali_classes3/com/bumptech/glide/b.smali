.class public Lcom/bumptech/glide/b;
.super Ljava/lang/Object;
.source "Glide.java"

# interfaces
.implements Landroid/content/ComponentCallbacks2;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/bumptech/glide/b$a;
    }
.end annotation


# static fields
.field private static final m:Ljava/lang/String;

.field private static final n:Ljava/lang/String;

.field private static volatile o:Lcom/bumptech/glide/b;

.field private static volatile p:Z


# instance fields
.field private final a:Lcom/bumptech/glide/load/engine/k;

.field private final b:Lcom/bumptech/glide/load/engine/bitmap_recycle/e;

.field private final c:Lcom/bumptech/glide/load/engine/cache/j;

.field private final d:Lcom/bumptech/glide/d;

.field private final e:Lcom/bumptech/glide/Registry;

.field private final f:Lcom/bumptech/glide/load/engine/bitmap_recycle/b;

.field private final g:Lcom/bumptech/glide/manager/l;

.field private final h:Lcom/bumptech/glide/manager/d;

.field private final i:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/bumptech/glide/k;",
            ">;"
        }
    .end annotation
.end field

.field private final j:Lcom/bumptech/glide/b$a;

.field private k:Lcom/bumptech/glide/f;

.field private l:Lcom/bumptech/glide/load/engine/prefill/b;
    .annotation build Landroidx/annotation/b0;
        value = "this"
    .end annotation

    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "image_manager_disk_cache"

    sput-object v0, Lcom/bumptech/glide/b;->m:Ljava/lang/String;

    const-string v0, "Glide"

    sput-object v0, Lcom/bumptech/glide/b;->n:Ljava/lang/String;

    return-void
.end method

.method constructor <init>(Landroid/content/Context;Lcom/bumptech/glide/load/engine/k;Lcom/bumptech/glide/load/engine/cache/j;Lcom/bumptech/glide/load/engine/bitmap_recycle/e;Lcom/bumptech/glide/load/engine/bitmap_recycle/b;Lcom/bumptech/glide/manager/l;Lcom/bumptech/glide/manager/d;ILcom/bumptech/glide/b$a;Ljava/util/Map;Ljava/util/List;ZZ)V
    .locals 22
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Lcom/bumptech/glide/load/engine/k;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Lcom/bumptech/glide/load/engine/cache/j;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p4    # Lcom/bumptech/glide/load/engine/bitmap_recycle/e;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p5    # Lcom/bumptech/glide/load/engine/bitmap_recycle/b;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p6    # Lcom/bumptech/glide/manager/l;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p7    # Lcom/bumptech/glide/manager/d;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p9    # Lcom/bumptech/glide/b$a;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p10    # Ljava/util/Map;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p11    # Ljava/util/List;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/bumptech/glide/load/engine/k;",
            "Lcom/bumptech/glide/load/engine/cache/j;",
            "Lcom/bumptech/glide/load/engine/bitmap_recycle/e;",
            "Lcom/bumptech/glide/load/engine/bitmap_recycle/b;",
            "Lcom/bumptech/glide/manager/l;",
            "Lcom/bumptech/glide/manager/d;",
            "I",
            "Lcom/bumptech/glide/b$a;",
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "*>;",
            "Lcom/bumptech/glide/l<",
            "**>;>;",
            "Ljava/util/List<",
            "Lcom/bumptech/glide/request/g<",
            "Ljava/lang/Object;",
            ">;>;ZZ)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v2, p1

    .line 5
    move-object/from16 v1, p4

    .line 7
    move-object/from16 v3, p5

    .line 9
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 12
    new-instance v4, Ljava/util/ArrayList;

    .line 14
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 17
    iput-object v4, v0, Lcom/bumptech/glide/b;->i:Ljava/util/List;

    .line 19
    sget-object v4, Lcom/bumptech/glide/f;->NORMAL:Lcom/bumptech/glide/f;

    .line 21
    iput-object v4, v0, Lcom/bumptech/glide/b;->k:Lcom/bumptech/glide/f;

    .line 23
    move-object/from16 v9, p2

    .line 25
    iput-object v9, v0, Lcom/bumptech/glide/b;->a:Lcom/bumptech/glide/load/engine/k;

    .line 27
    iput-object v1, v0, Lcom/bumptech/glide/b;->b:Lcom/bumptech/glide/load/engine/bitmap_recycle/e;

    .line 29
    iput-object v3, v0, Lcom/bumptech/glide/b;->f:Lcom/bumptech/glide/load/engine/bitmap_recycle/b;

    .line 31
    move-object/from16 v4, p3

    .line 33
    iput-object v4, v0, Lcom/bumptech/glide/b;->c:Lcom/bumptech/glide/load/engine/cache/j;

    .line 35
    move-object/from16 v4, p6

    .line 37
    iput-object v4, v0, Lcom/bumptech/glide/b;->g:Lcom/bumptech/glide/manager/l;

    .line 39
    move-object/from16 v4, p7

    .line 41
    iput-object v4, v0, Lcom/bumptech/glide/b;->h:Lcom/bumptech/glide/manager/d;

    .line 43
    move-object/from16 v6, p9

    .line 45
    iput-object v6, v0, Lcom/bumptech/glide/b;->j:Lcom/bumptech/glide/b$a;

    .line 47
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 50
    move-result-object v4

    .line 51
    new-instance v5, Lcom/bumptech/glide/Registry;

    .line 53
    invoke-direct {v5}, Lcom/bumptech/glide/Registry;-><init>()V

    .line 56
    iput-object v5, v0, Lcom/bumptech/glide/b;->e:Lcom/bumptech/glide/Registry;

    .line 58
    new-instance v7, Lcom/bumptech/glide/load/resource/bitmap/DefaultImageHeaderParser;

    .line 60
    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    .line 63
    invoke-virtual {v5, v7}, Lcom/bumptech/glide/Registry;->t(Lcom/bumptech/glide/load/ImageHeaderParser;)Lcom/bumptech/glide/Registry;

    .line 66
    sget v7, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 68
    const/16 v8, 0x1b

    .line 70
    if-lt v7, v8, :cond_0

    .line 72
    new-instance v8, Lcom/bumptech/glide/load/resource/bitmap/s;

    .line 74
    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    .line 77
    invoke-virtual {v5, v8}, Lcom/bumptech/glide/Registry;->t(Lcom/bumptech/glide/load/ImageHeaderParser;)Lcom/bumptech/glide/Registry;

    .line 80
    :cond_0
    invoke-virtual {v5}, Lcom/bumptech/glide/Registry;->g()Ljava/util/List;

    .line 83
    move-result-object v8

    .line 84
    new-instance v10, Lcom/bumptech/glide/load/resource/gif/a;

    .line 86
    invoke-direct {v10, v2, v8, v1, v3}, Lcom/bumptech/glide/load/resource/gif/a;-><init>(Landroid/content/Context;Ljava/util/List;Lcom/bumptech/glide/load/engine/bitmap_recycle/e;Lcom/bumptech/glide/load/engine/bitmap_recycle/b;)V

    .line 89
    invoke-static {v1}, Lcom/bumptech/glide/load/resource/bitmap/i0;->h(Lcom/bumptech/glide/load/engine/bitmap_recycle/e;)Lcom/bumptech/glide/load/k;

    .line 92
    move-result-object v11

    .line 93
    new-instance v12, Lcom/bumptech/glide/load/resource/bitmap/p;

    .line 95
    invoke-virtual {v5}, Lcom/bumptech/glide/Registry;->g()Ljava/util/List;

    .line 98
    move-result-object v13

    .line 99
    invoke-virtual {v4}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 102
    move-result-object v14

    .line 103
    invoke-direct {v12, v13, v14, v1, v3}, Lcom/bumptech/glide/load/resource/bitmap/p;-><init>(Ljava/util/List;Landroid/util/DisplayMetrics;Lcom/bumptech/glide/load/engine/bitmap_recycle/e;Lcom/bumptech/glide/load/engine/bitmap_recycle/b;)V

    .line 106
    if-eqz p13, :cond_1

    .line 108
    const/16 v13, 0x1c

    .line 110
    if-lt v7, v13, :cond_1

    .line 112
    new-instance v13, Lcom/bumptech/glide/load/resource/bitmap/x;

    .line 114
    invoke-direct {v13}, Lcom/bumptech/glide/load/resource/bitmap/x;-><init>()V

    .line 117
    new-instance v14, Lcom/bumptech/glide/load/resource/bitmap/k;

    .line 119
    invoke-direct {v14}, Lcom/bumptech/glide/load/resource/bitmap/k;-><init>()V

    .line 122
    goto :goto_0

    .line 123
    :cond_1
    new-instance v14, Lcom/bumptech/glide/load/resource/bitmap/j;

    .line 125
    invoke-direct {v14, v12}, Lcom/bumptech/glide/load/resource/bitmap/j;-><init>(Lcom/bumptech/glide/load/resource/bitmap/p;)V

    .line 128
    new-instance v13, Lcom/bumptech/glide/load/resource/bitmap/e0;

    .line 130
    invoke-direct {v13, v12, v3}, Lcom/bumptech/glide/load/resource/bitmap/e0;-><init>(Lcom/bumptech/glide/load/resource/bitmap/p;Lcom/bumptech/glide/load/engine/bitmap_recycle/b;)V

    .line 133
    :goto_0
    new-instance v15, Lcom/bumptech/glide/load/resource/drawable/e;

    .line 135
    invoke-direct {v15, v2}, Lcom/bumptech/glide/load/resource/drawable/e;-><init>(Landroid/content/Context;)V

    .line 138
    new-instance v6, Lcom/bumptech/glide/load/model/s$c;

    .line 140
    invoke-direct {v6, v4}, Lcom/bumptech/glide/load/model/s$c;-><init>(Landroid/content/res/Resources;)V

    .line 143
    new-instance v9, Lcom/bumptech/glide/load/model/s$d;

    .line 145
    invoke-direct {v9, v4}, Lcom/bumptech/glide/load/model/s$d;-><init>(Landroid/content/res/Resources;)V

    .line 148
    new-instance v0, Lcom/bumptech/glide/load/model/s$b;

    .line 150
    invoke-direct {v0, v4}, Lcom/bumptech/glide/load/model/s$b;-><init>(Landroid/content/res/Resources;)V

    .line 153
    move/from16 p3, v7

    .line 155
    new-instance v7, Lcom/bumptech/glide/load/model/s$a;

    .line 157
    invoke-direct {v7, v4}, Lcom/bumptech/glide/load/model/s$a;-><init>(Landroid/content/res/Resources;)V

    .line 160
    new-instance v2, Lcom/bumptech/glide/load/resource/bitmap/e;

    .line 162
    invoke-direct {v2, v3}, Lcom/bumptech/glide/load/resource/bitmap/e;-><init>(Lcom/bumptech/glide/load/engine/bitmap_recycle/b;)V

    .line 165
    move-object/from16 p6, v7

    .line 167
    new-instance v7, Lcom/bumptech/glide/load/resource/transcode/a;

    .line 169
    invoke-direct {v7}, Lcom/bumptech/glide/load/resource/transcode/a;-><init>()V

    .line 172
    move-object/from16 p7, v7

    .line 174
    new-instance v7, Lcom/bumptech/glide/load/resource/transcode/d;

    .line 176
    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    .line 179
    move-object/from16 p13, v7

    .line 181
    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 184
    move-result-object v7

    .line 185
    move-object/from16 v16, v7

    .line 187
    new-instance v7, Lcom/bumptech/glide/load/model/c;

    .line 189
    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    .line 192
    move-object/from16 v17, v9

    .line 194
    const-class v9, Ljava/nio/ByteBuffer;

    .line 196
    invoke-virtual {v5, v9, v7}, Lcom/bumptech/glide/Registry;->a(Ljava/lang/Class;Lcom/bumptech/glide/load/d;)Lcom/bumptech/glide/Registry;

    .line 199
    new-instance v7, Lcom/bumptech/glide/load/model/t;

    .line 201
    invoke-direct {v7, v3}, Lcom/bumptech/glide/load/model/t;-><init>(Lcom/bumptech/glide/load/engine/bitmap_recycle/b;)V

    .line 204
    move-object/from16 v18, v0

    .line 206
    const-class v0, Ljava/io/InputStream;

    .line 208
    invoke-virtual {v5, v0, v7}, Lcom/bumptech/glide/Registry;->a(Ljava/lang/Class;Lcom/bumptech/glide/load/d;)Lcom/bumptech/glide/Registry;

    .line 211
    const-string v7, "Bitmap"

    .line 213
    move-object/from16 v19, v6

    .line 215
    const-class v6, Landroid/graphics/Bitmap;

    .line 217
    invoke-virtual {v5, v7, v9, v6, v14}, Lcom/bumptech/glide/Registry;->e(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/k;)Lcom/bumptech/glide/Registry;

    .line 220
    invoke-virtual {v5, v7, v0, v6, v13}, Lcom/bumptech/glide/Registry;->e(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/k;)Lcom/bumptech/glide/Registry;

    .line 223
    move-object/from16 v20, v15

    .line 225
    new-instance v15, Lcom/bumptech/glide/load/resource/bitmap/z;

    .line 227
    invoke-direct {v15, v12}, Lcom/bumptech/glide/load/resource/bitmap/z;-><init>(Lcom/bumptech/glide/load/resource/bitmap/p;)V

    .line 230
    const-class v12, Landroid/os/ParcelFileDescriptor;

    .line 232
    invoke-virtual {v5, v7, v12, v6, v15}, Lcom/bumptech/glide/Registry;->e(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/k;)Lcom/bumptech/glide/Registry;

    .line 235
    invoke-virtual {v5, v7, v12, v6, v11}, Lcom/bumptech/glide/Registry;->e(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/k;)Lcom/bumptech/glide/Registry;

    .line 238
    invoke-static {v1}, Lcom/bumptech/glide/load/resource/bitmap/i0;->c(Lcom/bumptech/glide/load/engine/bitmap_recycle/e;)Lcom/bumptech/glide/load/k;

    .line 241
    move-result-object v15

    .line 242
    const-class v3, Landroid/content/res/AssetFileDescriptor;

    .line 244
    invoke-virtual {v5, v7, v3, v6, v15}, Lcom/bumptech/glide/Registry;->e(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/k;)Lcom/bumptech/glide/Registry;

    .line 247
    invoke-static {}, Lcom/bumptech/glide/load/model/v$a;->a()Lcom/bumptech/glide/load/model/v$a;

    .line 250
    move-result-object v15

    .line 251
    invoke-virtual {v5, v6, v6, v15}, Lcom/bumptech/glide/Registry;->d(Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/model/o;)Lcom/bumptech/glide/Registry;

    .line 254
    new-instance v15, Lcom/bumptech/glide/load/resource/bitmap/g0;

    .line 256
    invoke-direct {v15}, Ljava/lang/Object;-><init>()V

    .line 259
    invoke-virtual {v5, v7, v6, v6, v15}, Lcom/bumptech/glide/Registry;->e(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/k;)Lcom/bumptech/glide/Registry;

    .line 262
    invoke-virtual {v5, v6, v2}, Lcom/bumptech/glide/Registry;->b(Ljava/lang/Class;Lcom/bumptech/glide/load/l;)Lcom/bumptech/glide/Registry;

    .line 265
    new-instance v15, Lcom/bumptech/glide/load/resource/bitmap/a;

    .line 267
    invoke-direct {v15, v4, v14}, Lcom/bumptech/glide/load/resource/bitmap/a;-><init>(Landroid/content/res/Resources;Lcom/bumptech/glide/load/k;)V

    .line 270
    const-string v14, "BitmapDrawable"

    .line 272
    move-object/from16 v21, v3

    .line 274
    const-class v3, Landroid/graphics/drawable/BitmapDrawable;

    .line 276
    invoke-virtual {v5, v14, v9, v3, v15}, Lcom/bumptech/glide/Registry;->e(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/k;)Lcom/bumptech/glide/Registry;

    .line 279
    new-instance v15, Lcom/bumptech/glide/load/resource/bitmap/a;

    .line 281
    invoke-direct {v15, v4, v13}, Lcom/bumptech/glide/load/resource/bitmap/a;-><init>(Landroid/content/res/Resources;Lcom/bumptech/glide/load/k;)V

    .line 284
    invoke-virtual {v5, v14, v0, v3, v15}, Lcom/bumptech/glide/Registry;->e(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/k;)Lcom/bumptech/glide/Registry;

    .line 287
    new-instance v13, Lcom/bumptech/glide/load/resource/bitmap/a;

    .line 289
    invoke-direct {v13, v4, v11}, Lcom/bumptech/glide/load/resource/bitmap/a;-><init>(Landroid/content/res/Resources;Lcom/bumptech/glide/load/k;)V

    .line 292
    invoke-virtual {v5, v14, v12, v3, v13}, Lcom/bumptech/glide/Registry;->e(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/k;)Lcom/bumptech/glide/Registry;

    .line 295
    new-instance v11, Lcom/bumptech/glide/load/resource/bitmap/b;

    .line 297
    invoke-direct {v11, v1, v2}, Lcom/bumptech/glide/load/resource/bitmap/b;-><init>(Lcom/bumptech/glide/load/engine/bitmap_recycle/e;Lcom/bumptech/glide/load/l;)V

    .line 300
    invoke-virtual {v5, v3, v11}, Lcom/bumptech/glide/Registry;->b(Ljava/lang/Class;Lcom/bumptech/glide/load/l;)Lcom/bumptech/glide/Registry;

    .line 303
    new-instance v2, Lcom/bumptech/glide/load/resource/gif/j;

    .line 305
    move-object/from16 v11, p5

    .line 307
    invoke-direct {v2, v8, v10, v11}, Lcom/bumptech/glide/load/resource/gif/j;-><init>(Ljava/util/List;Lcom/bumptech/glide/load/k;Lcom/bumptech/glide/load/engine/bitmap_recycle/b;)V

    .line 310
    const-string v8, "Gif"

    .line 312
    const-class v13, Lcom/bumptech/glide/load/resource/gif/c;

    .line 314
    invoke-virtual {v5, v8, v0, v13, v2}, Lcom/bumptech/glide/Registry;->e(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/k;)Lcom/bumptech/glide/Registry;

    .line 317
    invoke-virtual {v5, v8, v9, v13, v10}, Lcom/bumptech/glide/Registry;->e(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/k;)Lcom/bumptech/glide/Registry;

    .line 320
    new-instance v2, Lcom/bumptech/glide/load/resource/gif/d;

    .line 322
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 325
    invoke-virtual {v5, v13, v2}, Lcom/bumptech/glide/Registry;->b(Ljava/lang/Class;Lcom/bumptech/glide/load/l;)Lcom/bumptech/glide/Registry;

    .line 328
    invoke-static {}, Lcom/bumptech/glide/load/model/v$a;->a()Lcom/bumptech/glide/load/model/v$a;

    .line 331
    move-result-object v2

    .line 332
    const-class v8, Lcom/bumptech/glide/gifdecoder/a;

    .line 334
    invoke-virtual {v5, v8, v8, v2}, Lcom/bumptech/glide/Registry;->d(Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/model/o;)Lcom/bumptech/glide/Registry;

    .line 337
    new-instance v2, Lcom/bumptech/glide/load/resource/gif/h;

    .line 339
    invoke-direct {v2, v1}, Lcom/bumptech/glide/load/resource/gif/h;-><init>(Lcom/bumptech/glide/load/engine/bitmap_recycle/e;)V

    .line 342
    invoke-virtual {v5, v7, v8, v6, v2}, Lcom/bumptech/glide/Registry;->e(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/k;)Lcom/bumptech/glide/Registry;

    .line 345
    const-class v2, Landroid/net/Uri;

    .line 347
    const-class v7, Landroid/graphics/drawable/Drawable;

    .line 349
    move-object/from16 v8, v20

    .line 351
    invoke-virtual {v5, v2, v7, v8}, Lcom/bumptech/glide/Registry;->c(Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/k;)Lcom/bumptech/glide/Registry;

    .line 354
    new-instance v10, Lcom/bumptech/glide/load/resource/bitmap/b0;

    .line 356
    invoke-direct {v10, v8, v1}, Lcom/bumptech/glide/load/resource/bitmap/b0;-><init>(Lcom/bumptech/glide/load/resource/drawable/e;Lcom/bumptech/glide/load/engine/bitmap_recycle/e;)V

    .line 359
    invoke-virtual {v5, v2, v6, v10}, Lcom/bumptech/glide/Registry;->c(Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/k;)Lcom/bumptech/glide/Registry;

    .line 362
    new-instance v8, Lb5/a$a;

    .line 364
    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    .line 367
    invoke-virtual {v5, v8}, Lcom/bumptech/glide/Registry;->u(Lcom/bumptech/glide/load/data/e$a;)Lcom/bumptech/glide/Registry;

    .line 370
    new-instance v8, Lcom/bumptech/glide/load/model/d$b;

    .line 372
    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    .line 375
    const-class v10, Ljava/io/File;

    .line 377
    invoke-virtual {v5, v10, v9, v8}, Lcom/bumptech/glide/Registry;->d(Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/model/o;)Lcom/bumptech/glide/Registry;

    .line 380
    new-instance v8, Lcom/bumptech/glide/load/model/f$e;

    .line 382
    invoke-direct {v8}, Lcom/bumptech/glide/load/model/f$e;-><init>()V

    .line 385
    invoke-virtual {v5, v10, v0, v8}, Lcom/bumptech/glide/Registry;->d(Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/model/o;)Lcom/bumptech/glide/Registry;

    .line 388
    new-instance v8, Lc5/a;

    .line 390
    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    .line 393
    invoke-virtual {v5, v10, v10, v8}, Lcom/bumptech/glide/Registry;->c(Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/k;)Lcom/bumptech/glide/Registry;

    .line 396
    new-instance v8, Lcom/bumptech/glide/load/model/f$b;

    .line 398
    invoke-direct {v8}, Lcom/bumptech/glide/load/model/f$b;-><init>()V

    .line 401
    invoke-virtual {v5, v10, v12, v8}, Lcom/bumptech/glide/Registry;->d(Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/model/o;)Lcom/bumptech/glide/Registry;

    .line 404
    invoke-static {}, Lcom/bumptech/glide/load/model/v$a;->a()Lcom/bumptech/glide/load/model/v$a;

    .line 407
    move-result-object v8

    .line 408
    invoke-virtual {v5, v10, v10, v8}, Lcom/bumptech/glide/Registry;->d(Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/model/o;)Lcom/bumptech/glide/Registry;

    .line 411
    new-instance v8, Lcom/bumptech/glide/load/data/k$a;

    .line 413
    invoke-direct {v8, v11}, Lcom/bumptech/glide/load/data/k$a;-><init>(Lcom/bumptech/glide/load/engine/bitmap_recycle/b;)V

    .line 416
    invoke-virtual {v5, v8}, Lcom/bumptech/glide/Registry;->u(Lcom/bumptech/glide/load/data/e$a;)Lcom/bumptech/glide/Registry;

    .line 419
    new-instance v8, Lcom/bumptech/glide/load/data/m$a;

    .line 421
    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    .line 424
    invoke-virtual {v5, v8}, Lcom/bumptech/glide/Registry;->u(Lcom/bumptech/glide/load/data/e$a;)Lcom/bumptech/glide/Registry;

    .line 427
    sget-object v8, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 429
    move-object/from16 v14, v19

    .line 431
    invoke-virtual {v5, v8, v0, v14}, Lcom/bumptech/glide/Registry;->d(Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/model/o;)Lcom/bumptech/glide/Registry;

    .line 434
    move-object/from16 v15, v18

    .line 436
    invoke-virtual {v5, v8, v12, v15}, Lcom/bumptech/glide/Registry;->d(Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/model/o;)Lcom/bumptech/glide/Registry;

    .line 439
    const-class v11, Ljava/lang/Integer;

    .line 441
    invoke-virtual {v5, v11, v0, v14}, Lcom/bumptech/glide/Registry;->d(Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/model/o;)Lcom/bumptech/glide/Registry;

    .line 444
    invoke-virtual {v5, v11, v12, v15}, Lcom/bumptech/glide/Registry;->d(Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/model/o;)Lcom/bumptech/glide/Registry;

    .line 447
    move-object/from16 v14, v17

    .line 449
    invoke-virtual {v5, v11, v2, v14}, Lcom/bumptech/glide/Registry;->d(Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/model/o;)Lcom/bumptech/glide/Registry;

    .line 452
    move-object/from16 v15, p6

    .line 454
    move-object/from16 p6, v13

    .line 456
    move-object/from16 v13, v21

    .line 458
    invoke-virtual {v5, v8, v13, v15}, Lcom/bumptech/glide/Registry;->d(Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/model/o;)Lcom/bumptech/glide/Registry;

    .line 461
    invoke-virtual {v5, v11, v13, v15}, Lcom/bumptech/glide/Registry;->d(Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/model/o;)Lcom/bumptech/glide/Registry;

    .line 464
    invoke-virtual {v5, v8, v2, v14}, Lcom/bumptech/glide/Registry;->d(Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/model/o;)Lcom/bumptech/glide/Registry;

    .line 467
    new-instance v8, Lcom/bumptech/glide/load/model/e$c;

    .line 469
    invoke-direct {v8}, Lcom/bumptech/glide/load/model/e$c;-><init>()V

    .line 472
    const-class v11, Ljava/lang/String;

    .line 474
    invoke-virtual {v5, v11, v0, v8}, Lcom/bumptech/glide/Registry;->d(Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/model/o;)Lcom/bumptech/glide/Registry;

    .line 477
    new-instance v8, Lcom/bumptech/glide/load/model/e$c;

    .line 479
    invoke-direct {v8}, Lcom/bumptech/glide/load/model/e$c;-><init>()V

    .line 482
    invoke-virtual {v5, v2, v0, v8}, Lcom/bumptech/glide/Registry;->d(Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/model/o;)Lcom/bumptech/glide/Registry;

    .line 485
    new-instance v8, Lcom/bumptech/glide/load/model/u$c;

    .line 487
    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    .line 490
    invoke-virtual {v5, v11, v0, v8}, Lcom/bumptech/glide/Registry;->d(Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/model/o;)Lcom/bumptech/glide/Registry;

    .line 493
    new-instance v8, Lcom/bumptech/glide/load/model/u$b;

    .line 495
    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    .line 498
    invoke-virtual {v5, v11, v12, v8}, Lcom/bumptech/glide/Registry;->d(Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/model/o;)Lcom/bumptech/glide/Registry;

    .line 501
    new-instance v8, Lcom/bumptech/glide/load/model/u$a;

    .line 503
    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    .line 506
    invoke-virtual {v5, v11, v13, v8}, Lcom/bumptech/glide/Registry;->d(Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/model/o;)Lcom/bumptech/glide/Registry;

    .line 509
    new-instance v8, Lcom/bumptech/glide/load/model/stream/c$a;

    .line 511
    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    .line 514
    invoke-virtual {v5, v2, v0, v8}, Lcom/bumptech/glide/Registry;->d(Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/model/o;)Lcom/bumptech/glide/Registry;

    .line 517
    new-instance v8, Lcom/bumptech/glide/load/model/a$c;

    .line 519
    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    .line 522
    move-result-object v11

    .line 523
    invoke-direct {v8, v11}, Lcom/bumptech/glide/load/model/a$c;-><init>(Landroid/content/res/AssetManager;)V

    .line 526
    invoke-virtual {v5, v2, v0, v8}, Lcom/bumptech/glide/Registry;->d(Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/model/o;)Lcom/bumptech/glide/Registry;

    .line 529
    new-instance v8, Lcom/bumptech/glide/load/model/a$b;

    .line 531
    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    .line 534
    move-result-object v11

    .line 535
    invoke-direct {v8, v11}, Lcom/bumptech/glide/load/model/a$b;-><init>(Landroid/content/res/AssetManager;)V

    .line 538
    invoke-virtual {v5, v2, v12, v8}, Lcom/bumptech/glide/Registry;->d(Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/model/o;)Lcom/bumptech/glide/Registry;

    .line 541
    new-instance v8, Lcom/bumptech/glide/load/model/stream/d$a;

    .line 543
    move-object/from16 v11, p1

    .line 545
    invoke-direct {v8, v11}, Lcom/bumptech/glide/load/model/stream/d$a;-><init>(Landroid/content/Context;)V

    .line 548
    invoke-virtual {v5, v2, v0, v8}, Lcom/bumptech/glide/Registry;->d(Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/model/o;)Lcom/bumptech/glide/Registry;

    .line 551
    new-instance v8, Lcom/bumptech/glide/load/model/stream/e$a;

    .line 553
    invoke-direct {v8, v11}, Lcom/bumptech/glide/load/model/stream/e$a;-><init>(Landroid/content/Context;)V

    .line 556
    invoke-virtual {v5, v2, v0, v8}, Lcom/bumptech/glide/Registry;->d(Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/model/o;)Lcom/bumptech/glide/Registry;

    .line 559
    const/16 v8, 0x1d

    .line 561
    move/from16 v14, p3

    .line 563
    if-lt v14, v8, :cond_2

    .line 565
    new-instance v8, Lcom/bumptech/glide/load/model/stream/f$c;

    .line 567
    invoke-direct {v8, v11}, Lcom/bumptech/glide/load/model/stream/f$c;-><init>(Landroid/content/Context;)V

    .line 570
    invoke-virtual {v5, v2, v0, v8}, Lcom/bumptech/glide/Registry;->d(Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/model/o;)Lcom/bumptech/glide/Registry;

    .line 573
    new-instance v8, Lcom/bumptech/glide/load/model/stream/f$b;

    .line 575
    invoke-direct {v8, v11}, Lcom/bumptech/glide/load/model/stream/f$b;-><init>(Landroid/content/Context;)V

    .line 578
    invoke-virtual {v5, v2, v12, v8}, Lcom/bumptech/glide/Registry;->d(Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/model/o;)Lcom/bumptech/glide/Registry;

    .line 581
    :cond_2
    new-instance v8, Lcom/bumptech/glide/load/model/w$d;

    .line 583
    move-object/from16 v14, v16

    .line 585
    invoke-direct {v8, v14}, Lcom/bumptech/glide/load/model/w$d;-><init>(Landroid/content/ContentResolver;)V

    .line 588
    invoke-virtual {v5, v2, v0, v8}, Lcom/bumptech/glide/Registry;->d(Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/model/o;)Lcom/bumptech/glide/Registry;

    .line 591
    new-instance v8, Lcom/bumptech/glide/load/model/w$b;

    .line 593
    invoke-direct {v8, v14}, Lcom/bumptech/glide/load/model/w$b;-><init>(Landroid/content/ContentResolver;)V

    .line 596
    invoke-virtual {v5, v2, v12, v8}, Lcom/bumptech/glide/Registry;->d(Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/model/o;)Lcom/bumptech/glide/Registry;

    .line 599
    new-instance v8, Lcom/bumptech/glide/load/model/w$a;

    .line 601
    invoke-direct {v8, v14}, Lcom/bumptech/glide/load/model/w$a;-><init>(Landroid/content/ContentResolver;)V

    .line 604
    invoke-virtual {v5, v2, v13, v8}, Lcom/bumptech/glide/Registry;->d(Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/model/o;)Lcom/bumptech/glide/Registry;

    .line 607
    new-instance v8, Lcom/bumptech/glide/load/model/x$a;

    .line 609
    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    .line 612
    invoke-virtual {v5, v2, v0, v8}, Lcom/bumptech/glide/Registry;->d(Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/model/o;)Lcom/bumptech/glide/Registry;

    .line 615
    new-instance v8, Lcom/bumptech/glide/load/model/stream/i$a;

    .line 617
    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    .line 620
    const-class v12, Ljava/net/URL;

    .line 622
    invoke-virtual {v5, v12, v0, v8}, Lcom/bumptech/glide/Registry;->d(Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/model/o;)Lcom/bumptech/glide/Registry;

    .line 625
    new-instance v8, Lcom/bumptech/glide/load/model/k$a;

    .line 627
    invoke-direct {v8, v11}, Lcom/bumptech/glide/load/model/k$a;-><init>(Landroid/content/Context;)V

    .line 630
    invoke-virtual {v5, v2, v10, v8}, Lcom/bumptech/glide/Registry;->d(Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/model/o;)Lcom/bumptech/glide/Registry;

    .line 633
    new-instance v8, Lcom/bumptech/glide/load/model/stream/b$a;

    .line 635
    invoke-direct {v8}, Lcom/bumptech/glide/load/model/stream/b$a;-><init>()V

    .line 638
    const-class v10, Lcom/bumptech/glide/load/model/g;

    .line 640
    invoke-virtual {v5, v10, v0, v8}, Lcom/bumptech/glide/Registry;->d(Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/model/o;)Lcom/bumptech/glide/Registry;

    .line 643
    new-instance v8, Lcom/bumptech/glide/load/model/b$a;

    .line 645
    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    .line 648
    const-class v10, [B

    .line 650
    invoke-virtual {v5, v10, v9, v8}, Lcom/bumptech/glide/Registry;->d(Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/model/o;)Lcom/bumptech/glide/Registry;

    .line 653
    new-instance v8, Lcom/bumptech/glide/load/model/b$d;

    .line 655
    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    .line 658
    invoke-virtual {v5, v10, v0, v8}, Lcom/bumptech/glide/Registry;->d(Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/model/o;)Lcom/bumptech/glide/Registry;

    .line 661
    invoke-static {}, Lcom/bumptech/glide/load/model/v$a;->a()Lcom/bumptech/glide/load/model/v$a;

    .line 664
    move-result-object v0

    .line 665
    invoke-virtual {v5, v2, v2, v0}, Lcom/bumptech/glide/Registry;->d(Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/model/o;)Lcom/bumptech/glide/Registry;

    .line 668
    invoke-static {}, Lcom/bumptech/glide/load/model/v$a;->a()Lcom/bumptech/glide/load/model/v$a;

    .line 671
    move-result-object v0

    .line 672
    invoke-virtual {v5, v7, v7, v0}, Lcom/bumptech/glide/Registry;->d(Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/model/o;)Lcom/bumptech/glide/Registry;

    .line 675
    new-instance v0, Lcom/bumptech/glide/load/resource/drawable/f;

    .line 677
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 680
    invoke-virtual {v5, v7, v7, v0}, Lcom/bumptech/glide/Registry;->c(Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/k;)Lcom/bumptech/glide/Registry;

    .line 683
    new-instance v0, Lcom/bumptech/glide/load/resource/transcode/b;

    .line 685
    invoke-direct {v0, v4}, Lcom/bumptech/glide/load/resource/transcode/b;-><init>(Landroid/content/res/Resources;)V

    .line 688
    invoke-virtual {v5, v6, v3, v0}, Lcom/bumptech/glide/Registry;->x(Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/resource/transcode/e;)Lcom/bumptech/glide/Registry;

    .line 691
    move-object/from16 v0, p7

    .line 693
    invoke-virtual {v5, v6, v10, v0}, Lcom/bumptech/glide/Registry;->x(Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/resource/transcode/e;)Lcom/bumptech/glide/Registry;

    .line 696
    new-instance v2, Lcom/bumptech/glide/load/resource/transcode/c;

    .line 698
    move-object/from16 v8, p13

    .line 700
    invoke-direct {v2, v1, v0, v8}, Lcom/bumptech/glide/load/resource/transcode/c;-><init>(Lcom/bumptech/glide/load/engine/bitmap_recycle/e;Lcom/bumptech/glide/load/resource/transcode/e;Lcom/bumptech/glide/load/resource/transcode/e;)V

    .line 703
    invoke-virtual {v5, v7, v10, v2}, Lcom/bumptech/glide/Registry;->x(Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/resource/transcode/e;)Lcom/bumptech/glide/Registry;

    .line 706
    move-object/from16 v0, p6

    .line 708
    invoke-virtual {v5, v0, v10, v8}, Lcom/bumptech/glide/Registry;->x(Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/resource/transcode/e;)Lcom/bumptech/glide/Registry;

    .line 711
    invoke-static {v1}, Lcom/bumptech/glide/load/resource/bitmap/i0;->d(Lcom/bumptech/glide/load/engine/bitmap_recycle/e;)Lcom/bumptech/glide/load/k;

    .line 714
    move-result-object v0

    .line 715
    invoke-virtual {v5, v9, v6, v0}, Lcom/bumptech/glide/Registry;->c(Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/k;)Lcom/bumptech/glide/Registry;

    .line 718
    new-instance v1, Lcom/bumptech/glide/load/resource/bitmap/a;

    .line 720
    invoke-direct {v1, v4, v0}, Lcom/bumptech/glide/load/resource/bitmap/a;-><init>(Landroid/content/res/Resources;Lcom/bumptech/glide/load/k;)V

    .line 723
    invoke-virtual {v5, v9, v3, v1}, Lcom/bumptech/glide/Registry;->c(Ljava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/load/k;)Lcom/bumptech/glide/Registry;

    .line 726
    move-object v4, v5

    .line 727
    new-instance v5, Lcom/bumptech/glide/request/target/k;

    .line 729
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 732
    new-instance v1, Lcom/bumptech/glide/d;

    .line 734
    move-object/from16 v9, p2

    .line 736
    move-object/from16 v3, p5

    .line 738
    move-object/from16 v6, p9

    .line 740
    move-object/from16 v7, p10

    .line 742
    move-object/from16 v8, p11

    .line 744
    move/from16 v10, p12

    .line 746
    move-object v2, v11

    .line 747
    move/from16 v11, p8

    .line 749
    invoke-direct/range {v1 .. v11}, Lcom/bumptech/glide/d;-><init>(Landroid/content/Context;Lcom/bumptech/glide/load/engine/bitmap_recycle/b;Lcom/bumptech/glide/Registry;Lcom/bumptech/glide/request/target/k;Lcom/bumptech/glide/b$a;Ljava/util/Map;Ljava/util/List;Lcom/bumptech/glide/load/engine/k;ZI)V

    .line 752
    move-object/from16 v0, p0

    .line 754
    iput-object v1, v0, Lcom/bumptech/glide/b;->d:Lcom/bumptech/glide/d;

    .line 756
    return-void
.end method

.method public static B(Landroid/app/Activity;)Lcom/bumptech/glide/k;
    .locals 1
    .param p0    # Landroid/app/Activity;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Lcom/bumptech/glide/b;->o(Landroid/content/Context;)Lcom/bumptech/glide/manager/l;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lcom/bumptech/glide/manager/l;->i(Landroid/app/Activity;)Lcom/bumptech/glide/k;

    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static C(Landroid/app/Fragment;)Lcom/bumptech/glide/k;
    .locals 1
    .param p0    # Landroid/app/Fragment;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/app/Fragment;->getActivity()Landroid/app/Activity;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/bumptech/glide/b;->o(Landroid/content/Context;)Lcom/bumptech/glide/manager/l;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p0}, Lcom/bumptech/glide/manager/l;->j(Landroid/app/Fragment;)Lcom/bumptech/glide/k;

    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static D(Landroid/content/Context;)Lcom/bumptech/glide/k;
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Lcom/bumptech/glide/b;->o(Landroid/content/Context;)Lcom/bumptech/glide/manager/l;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lcom/bumptech/glide/manager/l;->k(Landroid/content/Context;)Lcom/bumptech/glide/k;

    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static E(Landroid/view/View;)Lcom/bumptech/glide/k;
    .locals 1
    .param p0    # Landroid/view/View;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/bumptech/glide/b;->o(Landroid/content/Context;)Lcom/bumptech/glide/manager/l;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p0}, Lcom/bumptech/glide/manager/l;->l(Landroid/view/View;)Lcom/bumptech/glide/k;

    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static F(Landroidx/fragment/app/Fragment;)Lcom/bumptech/glide/k;
    .locals 1
    .param p0    # Landroidx/fragment/app/Fragment;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/bumptech/glide/b;->o(Landroid/content/Context;)Lcom/bumptech/glide/manager/l;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p0}, Lcom/bumptech/glide/manager/l;->m(Landroidx/fragment/app/Fragment;)Lcom/bumptech/glide/k;

    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static G(Landroidx/fragment/app/FragmentActivity;)Lcom/bumptech/glide/k;
    .locals 1
    .param p0    # Landroidx/fragment/app/FragmentActivity;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Lcom/bumptech/glide/b;->o(Landroid/content/Context;)Lcom/bumptech/glide/manager/l;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lcom/bumptech/glide/manager/l;->n(Landroidx/fragment/app/FragmentActivity;)Lcom/bumptech/glide/k;

    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method private static a(Landroid/content/Context;Lcom/bumptech/glide/GeneratedAppGlideModule;)V
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Lcom/bumptech/glide/GeneratedAppGlideModule;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/b0;
        value = "Glide.class"
    .end annotation

    .prologue
    .line 1
    sget-boolean v0, Lcom/bumptech/glide/b;->p:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    sput-boolean v0, Lcom/bumptech/glide/b;->p:Z

    .line 8
    invoke-static {p0, p1}, Lcom/bumptech/glide/b;->r(Landroid/content/Context;Lcom/bumptech/glide/GeneratedAppGlideModule;)V

    .line 11
    const/4 p0, 0x0

    .line 12
    sput-boolean p0, Lcom/bumptech/glide/b;->p:Z

    .line 14
    return-void

    .line 15
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 17
    const-string p1, "You cannot call Glide.get() in registerComponents(), use the provided Glide instance instead"

    .line 19
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 22
    throw p0
.end method

.method public static d(Landroid/content/Context;)Lcom/bumptech/glide/b;
    .locals 3
    .param p0    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/bumptech/glide/b;->o:Lcom/bumptech/glide/b;

    .line 3
    if-nez v0, :cond_1

    .line 5
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lcom/bumptech/glide/b;->e(Landroid/content/Context;)Lcom/bumptech/glide/GeneratedAppGlideModule;

    .line 12
    move-result-object v0

    .line 13
    const-class v1, Lcom/bumptech/glide/b;

    .line 15
    monitor-enter v1

    .line 16
    :try_start_0
    sget-object v2, Lcom/bumptech/glide/b;->o:Lcom/bumptech/glide/b;

    .line 18
    if-nez v2, :cond_0

    .line 20
    invoke-static {p0, v0}, Lcom/bumptech/glide/b;->a(Landroid/content/Context;Lcom/bumptech/glide/GeneratedAppGlideModule;)V

    .line 23
    goto :goto_0

    .line 24
    :catchall_0
    move-exception p0

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    :goto_0
    monitor-exit v1

    .line 27
    goto :goto_2

    .line 28
    :goto_1
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    throw p0

    .line 30
    :cond_1
    :goto_2
    sget-object p0, Lcom/bumptech/glide/b;->o:Lcom/bumptech/glide/b;

    .line 32
    return-object p0
.end method

.method private static e(Landroid/content/Context;)Lcom/bumptech/glide/GeneratedAppGlideModule;
    .locals 3
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    const-string v1, "com.bumptech.glide.GeneratedAppGlideModuleImpl"

    .line 4
    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 7
    move-result-object v1

    .line 8
    const-class v2, Landroid/content/Context;

    .line 10
    filled-new-array {v2}, [Ljava/lang/Class;

    .line 13
    move-result-object v2

    .line 14
    invoke-virtual {v1, v2}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 21
    move-result-object p0

    .line 22
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 25
    move-result-object p0

    .line 26
    invoke-virtual {v1, p0}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    move-result-object p0

    .line 30
    check-cast p0, Lcom/bumptech/glide/GeneratedAppGlideModule;
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_4
    .catch Ljava/lang/InstantiationException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_0

    .line 32
    return-object p0

    .line 33
    :catch_0
    move-exception p0

    .line 34
    goto :goto_0

    .line 35
    :catch_1
    move-exception p0

    .line 36
    goto :goto_1

    .line 37
    :catch_2
    move-exception p0

    .line 38
    goto :goto_2

    .line 39
    :catch_3
    move-exception p0

    .line 40
    goto :goto_3

    .line 41
    :goto_0
    invoke-static {p0}, Lcom/bumptech/glide/b;->y(Ljava/lang/Exception;)V

    .line 44
    throw v0

    .line 45
    :goto_1
    invoke-static {p0}, Lcom/bumptech/glide/b;->y(Ljava/lang/Exception;)V

    .line 48
    throw v0

    .line 49
    :goto_2
    invoke-static {p0}, Lcom/bumptech/glide/b;->y(Ljava/lang/Exception;)V

    .line 52
    throw v0

    .line 53
    :goto_3
    invoke-static {p0}, Lcom/bumptech/glide/b;->y(Ljava/lang/Exception;)V

    .line 56
    throw v0

    .line 57
    :catch_4
    const-string p0, "Glide"

    .line 59
    const/4 v1, 0x5

    .line 60
    invoke-static {p0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 63
    return-object v0
.end method

.method public static k(Landroid/content/Context;)Ljava/io/File;
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    const-string v0, "image_manager_disk_cache"

    .line 3
    invoke-static {p0, v0}, Lcom/bumptech/glide/b;->l(Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static l(Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;
    .locals 2
    .param p0    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p0, :cond_2

    .line 8
    new-instance v1, Ljava/io/File;

    .line 10
    invoke-direct {v1, p0, p1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 13
    invoke-virtual {v1}, Ljava/io/File;->mkdirs()Z

    .line 16
    move-result p0

    .line 17
    if-nez p0, :cond_1

    .line 19
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    .line 22
    move-result p0

    .line 23
    if-eqz p0, :cond_0

    .line 25
    invoke-virtual {v1}, Ljava/io/File;->isDirectory()Z

    .line 28
    move-result p0

    .line 29
    if-nez p0, :cond_1

    .line 31
    :cond_0
    return-object v0

    .line 32
    :cond_1
    return-object v1

    .line 33
    :cond_2
    const-string p0, "Glide"

    .line 35
    const/4 p1, 0x6

    .line 36
    invoke-static {p0, p1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 39
    return-object v0
.end method

.method private static o(Landroid/content/Context;)Lcom/bumptech/glide/manager/l;
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    const-string v0, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed)."

    .line 3
    invoke-static {p0, v0}, Lcom/bumptech/glide/util/k;->e(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    invoke-static {p0}, Lcom/bumptech/glide/b;->d(Landroid/content/Context;)Lcom/bumptech/glide/b;

    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0}, Lcom/bumptech/glide/b;->n()Lcom/bumptech/glide/manager/l;

    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public static p(Landroid/content/Context;Lcom/bumptech/glide/c;)V
    .locals 3
    .param p0    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Lcom/bumptech/glide/c;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Lcom/bumptech/glide/b;->e(Landroid/content/Context;)Lcom/bumptech/glide/GeneratedAppGlideModule;

    .line 4
    move-result-object v0

    .line 5
    const-class v1, Lcom/bumptech/glide/b;

    .line 7
    monitor-enter v1

    .line 8
    :try_start_0
    sget-object v2, Lcom/bumptech/glide/b;->o:Lcom/bumptech/glide/b;

    .line 10
    if-eqz v2, :cond_0

    .line 12
    invoke-static {}, Lcom/bumptech/glide/b;->x()V

    .line 15
    goto :goto_0

    .line 16
    :catchall_0
    move-exception p0

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    :goto_0
    invoke-static {p0, p1, v0}, Lcom/bumptech/glide/b;->s(Landroid/content/Context;Lcom/bumptech/glide/c;Lcom/bumptech/glide/GeneratedAppGlideModule;)V

    .line 21
    monitor-exit v1

    .line 22
    return-void

    .line 23
    :goto_1
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    throw p0
.end method

.method public static declared-synchronized q(Lcom/bumptech/glide/b;)V
    .locals 2
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    const-class v0, Lcom/bumptech/glide/b;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/bumptech/glide/b;->o:Lcom/bumptech/glide/b;

    .line 6
    if-eqz v1, :cond_0

    .line 8
    invoke-static {}, Lcom/bumptech/glide/b;->x()V

    .line 11
    goto :goto_0

    .line 12
    :catchall_0
    move-exception p0

    .line 13
    goto :goto_1

    .line 14
    :cond_0
    :goto_0
    sput-object p0, Lcom/bumptech/glide/b;->o:Lcom/bumptech/glide/b;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    monitor-exit v0

    .line 17
    return-void

    .line 18
    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 19
    throw p0
.end method

.method private static r(Landroid/content/Context;Lcom/bumptech/glide/GeneratedAppGlideModule;)V
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Lcom/bumptech/glide/GeneratedAppGlideModule;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/b0;
        value = "Glide.class"
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/bumptech/glide/c;

    .line 3
    invoke-direct {v0}, Lcom/bumptech/glide/c;-><init>()V

    .line 6
    invoke-static {p0, v0, p1}, Lcom/bumptech/glide/b;->s(Landroid/content/Context;Lcom/bumptech/glide/c;Lcom/bumptech/glide/GeneratedAppGlideModule;)V

    .line 9
    return-void
.end method

.method private static s(Landroid/content/Context;Lcom/bumptech/glide/c;Lcom/bumptech/glide/GeneratedAppGlideModule;)V
    .locals 6
    .param p0    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Lcom/bumptech/glide/c;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Lcom/bumptech/glide/GeneratedAppGlideModule;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/b0;
        value = "Glide.class"
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 7
    new-instance v0, Lcom/bumptech/glide/module/e;

    .line 9
    invoke-direct {v0, p0}, Lcom/bumptech/glide/module/e;-><init>(Landroid/content/Context;)V

    .line 12
    invoke-virtual {v0}, Lcom/bumptech/glide/module/e;->a()Ljava/util/List;

    .line 15
    move-result-object v0

    .line 16
    const/4 v1, 0x3

    .line 17
    const-string v2, "Glide"

    .line 19
    if-eqz p2, :cond_2

    .line 21
    invoke-virtual {p2}, Lcom/bumptech/glide/GeneratedAppGlideModule;->d()Ljava/util/Set;

    .line 24
    move-result-object v3

    .line 25
    invoke-interface {v3}, Ljava/util/Set;->isEmpty()Z

    .line 28
    move-result v3

    .line 29
    if-nez v3, :cond_2

    .line 31
    invoke-virtual {p2}, Lcom/bumptech/glide/GeneratedAppGlideModule;->d()Ljava/util/Set;

    .line 34
    move-result-object p2

    .line 35
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 38
    move-result-object v3

    .line 39
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 42
    move-result v4

    .line 43
    if-eqz v4, :cond_2

    .line 45
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 48
    move-result-object v4

    .line 49
    check-cast v4, Lcom/bumptech/glide/module/c;

    .line 51
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 54
    move-result-object v5

    .line 55
    invoke-interface {p2, v5}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 58
    move-result v5

    .line 59
    if-nez v5, :cond_0

    .line 61
    goto :goto_0

    .line 62
    :cond_0
    invoke-static {v2, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 65
    move-result v5

    .line 66
    if-eqz v5, :cond_1

    .line 68
    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 71
    :cond_1
    invoke-interface {v3}, Ljava/util/Iterator;->remove()V

    .line 74
    goto :goto_0

    .line 75
    :cond_2
    invoke-static {v2, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 78
    move-result p2

    .line 79
    if-eqz p2, :cond_3

    .line 81
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 84
    move-result-object p2

    .line 85
    :goto_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 88
    move-result v1

    .line 89
    if-eqz v1, :cond_3

    .line 91
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 94
    move-result-object v1

    .line 95
    check-cast v1, Lcom/bumptech/glide/module/c;

    .line 97
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 100
    move-result-object v1

    .line 101
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 104
    goto :goto_1

    .line 105
    :cond_3
    const/4 p2, 0x0

    .line 106
    invoke-virtual {p1, p2}, Lcom/bumptech/glide/c;->t(Lcom/bumptech/glide/manager/l$b;)V

    .line 109
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 112
    move-result-object p2

    .line 113
    :goto_2
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 116
    move-result v1

    .line 117
    if-eqz v1, :cond_4

    .line 119
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 122
    move-result-object v1

    .line 123
    check-cast v1, Lcom/bumptech/glide/module/c;

    .line 125
    invoke-interface {v1, p0, p1}, Lcom/bumptech/glide/module/c;->a(Landroid/content/Context;Lcom/bumptech/glide/c;)V

    .line 128
    goto :goto_2

    .line 129
    :cond_4
    invoke-virtual {p1, p0}, Lcom/bumptech/glide/c;->b(Landroid/content/Context;)Lcom/bumptech/glide/b;

    .line 132
    move-result-object p1

    .line 133
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 136
    move-result-object p2

    .line 137
    :goto_3
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 140
    move-result v0

    .line 141
    if-eqz v0, :cond_5

    .line 143
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 146
    move-result-object v0

    .line 147
    check-cast v0, Lcom/bumptech/glide/module/c;

    .line 149
    :try_start_0
    iget-object v1, p1, Lcom/bumptech/glide/b;->e:Lcom/bumptech/glide/Registry;

    .line 151
    invoke-interface {v0, p0, p1, v1}, Lcom/bumptech/glide/module/c;->b(Landroid/content/Context;Lcom/bumptech/glide/b;Lcom/bumptech/glide/Registry;)V
    :try_end_0
    .catch Ljava/lang/AbstractMethodError; {:try_start_0 .. :try_end_0} :catch_0

    .line 154
    goto :goto_3

    .line 155
    :catch_0
    move-exception p0

    .line 156
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 158
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 161
    move-result-object p2

    .line 162
    invoke-virtual {p2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 165
    move-result-object p2

    .line 166
    const-string v0, "Attempting to register a Glide v3 module. If you see this, you or one of your dependencies may be including Glide v3 even though you\'re using Glide v4. You\'ll need to find and remove (or update) the offending dependency. The v3 module name is: "

    .line 168
    invoke-virtual {v0, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 171
    move-result-object p2

    .line 172
    invoke-direct {p1, p2, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 175
    throw p1

    .line 176
    :cond_5
    invoke-virtual {p0, p1}, Landroid/content/Context;->registerComponentCallbacks(Landroid/content/ComponentCallbacks;)V

    .line 179
    sput-object p1, Lcom/bumptech/glide/b;->o:Lcom/bumptech/glide/b;

    .line 181
    return-void
.end method

.method public static declared-synchronized x()V
    .locals 3
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    const-class v0, Lcom/bumptech/glide/b;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/bumptech/glide/b;->o:Lcom/bumptech/glide/b;

    .line 6
    if-eqz v1, :cond_0

    .line 8
    sget-object v1, Lcom/bumptech/glide/b;->o:Lcom/bumptech/glide/b;

    .line 10
    invoke-virtual {v1}, Lcom/bumptech/glide/b;->i()Landroid/content/Context;

    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 17
    move-result-object v1

    .line 18
    sget-object v2, Lcom/bumptech/glide/b;->o:Lcom/bumptech/glide/b;

    .line 20
    invoke-virtual {v1, v2}, Landroid/content/Context;->unregisterComponentCallbacks(Landroid/content/ComponentCallbacks;)V

    .line 23
    sget-object v1, Lcom/bumptech/glide/b;->o:Lcom/bumptech/glide/b;

    .line 25
    iget-object v1, v1, Lcom/bumptech/glide/b;->a:Lcom/bumptech/glide/load/engine/k;

    .line 27
    invoke-virtual {v1}, Lcom/bumptech/glide/load/engine/k;->m()V

    .line 30
    goto :goto_0

    .line 31
    :catchall_0
    move-exception v1

    .line 32
    goto :goto_1

    .line 33
    :cond_0
    :goto_0
    const/4 v1, 0x0

    .line 34
    sput-object v1, Lcom/bumptech/glide/b;->o:Lcom/bumptech/glide/b;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    monitor-exit v0

    .line 37
    return-void

    .line 38
    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 39
    throw v1
.end method

.method private static y(Ljava/lang/Exception;)V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 3
    const-string v1, "GeneratedAppGlideModuleImpl is implemented incorrectly. If you\'ve manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation."

    .line 5
    invoke-direct {v0, v1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 8
    throw v0
.end method


# virtual methods
.method A(Lcom/bumptech/glide/k;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/b;->i:Ljava/util/List;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/bumptech/glide/b;->i:Ljava/util/List;

    .line 6
    invoke-interface {v1, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_0

    .line 12
    iget-object v1, p0, Lcom/bumptech/glide/b;->i:Ljava/util/List;

    .line 14
    invoke-interface {v1, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 17
    monitor-exit v0

    .line 18
    return-void

    .line 19
    :catchall_0
    move-exception p1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 23
    const-string v1, "Cannot unregister not yet registered manager"

    .line 25
    invoke-direct {p1, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 28
    throw p1

    .line 29
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    throw p1
.end method

.method public b()V
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Lcom/bumptech/glide/util/m;->a()V

    .line 4
    iget-object v0, p0, Lcom/bumptech/glide/b;->a:Lcom/bumptech/glide/load/engine/k;

    .line 6
    invoke-virtual {v0}, Lcom/bumptech/glide/load/engine/k;->e()V

    .line 9
    return-void
.end method

.method public c()V
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Lcom/bumptech/glide/util/m;->b()V

    .line 4
    iget-object v0, p0, Lcom/bumptech/glide/b;->c:Lcom/bumptech/glide/load/engine/cache/j;

    .line 6
    invoke-interface {v0}, Lcom/bumptech/glide/load/engine/cache/j;->c()V

    .line 9
    iget-object v0, p0, Lcom/bumptech/glide/b;->b:Lcom/bumptech/glide/load/engine/bitmap_recycle/e;

    .line 11
    invoke-interface {v0}, Lcom/bumptech/glide/load/engine/bitmap_recycle/e;->c()V

    .line 14
    iget-object v0, p0, Lcom/bumptech/glide/b;->f:Lcom/bumptech/glide/load/engine/bitmap_recycle/b;

    .line 16
    invoke-interface {v0}, Lcom/bumptech/glide/load/engine/bitmap_recycle/b;->c()V

    .line 19
    return-void
.end method

.method public f()Lcom/bumptech/glide/load/engine/bitmap_recycle/b;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/b;->f:Lcom/bumptech/glide/load/engine/bitmap_recycle/b;

    .line 3
    return-object v0
.end method

.method public g()Lcom/bumptech/glide/load/engine/bitmap_recycle/e;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/b;->b:Lcom/bumptech/glide/load/engine/bitmap_recycle/e;

    .line 3
    return-object v0
.end method

.method h()Lcom/bumptech/glide/manager/d;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/b;->h:Lcom/bumptech/glide/manager/d;

    .line 3
    return-object v0
.end method

.method public i()Landroid/content/Context;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/b;->d:Lcom/bumptech/glide/d;

    .line 3
    invoke-virtual {v0}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method j()Lcom/bumptech/glide/d;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/b;->d:Lcom/bumptech/glide/d;

    .line 3
    return-object v0
.end method

.method public m()Lcom/bumptech/glide/Registry;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/b;->e:Lcom/bumptech/glide/Registry;

    .line 3
    return-object v0
.end method

.method public n()Lcom/bumptech/glide/manager/l;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/b;->g:Lcom/bumptech/glide/manager/l;

    .line 3
    return-object v0
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public onLowMemory()V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/bumptech/glide/b;->c()V

    .line 4
    return-void
.end method

.method public onTrimMemory(I)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/bumptech/glide/b;->z(I)V

    .line 4
    return-void
.end method

.method public varargs declared-synchronized t([Lcom/bumptech/glide/load/engine/prefill/d$a;)V
    .locals 4
    .param p1    # [Lcom/bumptech/glide/load/engine/prefill/d$a;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/bumptech/glide/b;->l:Lcom/bumptech/glide/load/engine/prefill/b;

    .line 4
    if-nez v0, :cond_0

    .line 6
    iget-object v0, p0, Lcom/bumptech/glide/b;->j:Lcom/bumptech/glide/b$a;

    .line 8
    invoke-interface {v0}, Lcom/bumptech/glide/b$a;->build()Lcom/bumptech/glide/request/h;

    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lcom/bumptech/glide/request/a;->M()Lcom/bumptech/glide/load/i;

    .line 15
    move-result-object v0

    .line 16
    sget-object v1, Lcom/bumptech/glide/load/resource/bitmap/p;->g:Lcom/bumptech/glide/load/h;

    .line 18
    invoke-virtual {v0, v1}, Lcom/bumptech/glide/load/i;->a(Lcom/bumptech/glide/load/h;)Ljava/lang/Object;

    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Lcom/bumptech/glide/load/b;

    .line 24
    new-instance v1, Lcom/bumptech/glide/load/engine/prefill/b;

    .line 26
    iget-object v2, p0, Lcom/bumptech/glide/b;->c:Lcom/bumptech/glide/load/engine/cache/j;

    .line 28
    iget-object v3, p0, Lcom/bumptech/glide/b;->b:Lcom/bumptech/glide/load/engine/bitmap_recycle/e;

    .line 30
    invoke-direct {v1, v2, v3, v0}, Lcom/bumptech/glide/load/engine/prefill/b;-><init>(Lcom/bumptech/glide/load/engine/cache/j;Lcom/bumptech/glide/load/engine/bitmap_recycle/e;Lcom/bumptech/glide/load/b;)V

    .line 33
    iput-object v1, p0, Lcom/bumptech/glide/b;->l:Lcom/bumptech/glide/load/engine/prefill/b;

    .line 35
    goto :goto_0

    .line 36
    :catchall_0
    move-exception p1

    .line 37
    goto :goto_1

    .line 38
    :cond_0
    :goto_0
    iget-object v0, p0, Lcom/bumptech/glide/b;->l:Lcom/bumptech/glide/load/engine/prefill/b;

    .line 40
    invoke-virtual {v0, p1}, Lcom/bumptech/glide/load/engine/prefill/b;->c([Lcom/bumptech/glide/load/engine/prefill/d$a;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 43
    monitor-exit p0

    .line 44
    return-void

    .line 45
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 46
    throw p1
.end method

.method u(Lcom/bumptech/glide/k;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/b;->i:Ljava/util/List;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/bumptech/glide/b;->i:Ljava/util/List;

    .line 6
    invoke-interface {v1, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 9
    move-result v1

    .line 10
    if-nez v1, :cond_0

    .line 12
    iget-object v1, p0, Lcom/bumptech/glide/b;->i:Ljava/util/List;

    .line 14
    invoke-interface {v1, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 17
    monitor-exit v0

    .line 18
    return-void

    .line 19
    :catchall_0
    move-exception p1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 23
    const-string v1, "Cannot register already registered manager"

    .line 25
    invoke-direct {p1, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 28
    throw p1

    .line 29
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    throw p1
.end method

.method v(Lcom/bumptech/glide/request/target/p;)Z
    .locals 3
    .param p1    # Lcom/bumptech/glide/request/target/p;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/bumptech/glide/request/target/p<",
            "*>;)Z"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/b;->i:Ljava/util/List;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/bumptech/glide/b;->i:Ljava/util/List;

    .line 6
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    move-result-object v1

    .line 10
    :cond_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    move-result v2

    .line 14
    if-eqz v2, :cond_1

    .line 16
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    move-result-object v2

    .line 20
    check-cast v2, Lcom/bumptech/glide/k;

    .line 22
    invoke-virtual {v2, p1}, Lcom/bumptech/glide/k;->Q(Lcom/bumptech/glide/request/target/p;)Z

    .line 25
    move-result v2

    .line 26
    if-eqz v2, :cond_0

    .line 28
    const/4 p1, 0x1

    .line 29
    monitor-exit v0

    .line 30
    return p1

    .line 31
    :catchall_0
    move-exception p1

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    monitor-exit v0

    .line 34
    const/4 p1, 0x0

    .line 35
    return p1

    .line 36
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 37
    throw p1
.end method

.method public w(Lcom/bumptech/glide/f;)Lcom/bumptech/glide/f;
    .locals 2
    .param p1    # Lcom/bumptech/glide/f;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lcom/bumptech/glide/util/m;->b()V

    .line 4
    iget-object v0, p0, Lcom/bumptech/glide/b;->c:Lcom/bumptech/glide/load/engine/cache/j;

    .line 6
    invoke-virtual {p1}, Lcom/bumptech/glide/f;->a()F

    .line 9
    move-result v1

    .line 10
    invoke-interface {v0, v1}, Lcom/bumptech/glide/load/engine/cache/j;->d(F)V

    .line 13
    iget-object v0, p0, Lcom/bumptech/glide/b;->b:Lcom/bumptech/glide/load/engine/bitmap_recycle/e;

    .line 15
    invoke-virtual {p1}, Lcom/bumptech/glide/f;->a()F

    .line 18
    move-result v1

    .line 19
    invoke-interface {v0, v1}, Lcom/bumptech/glide/load/engine/bitmap_recycle/e;->d(F)V

    .line 22
    iget-object v0, p0, Lcom/bumptech/glide/b;->k:Lcom/bumptech/glide/f;

    .line 24
    iput-object p1, p0, Lcom/bumptech/glide/b;->k:Lcom/bumptech/glide/f;

    .line 26
    return-object v0
.end method

.method public z(I)V
    .locals 2

    .prologue
    .line 1
    invoke-static {}, Lcom/bumptech/glide/util/m;->b()V

    .line 4
    iget-object v0, p0, Lcom/bumptech/glide/b;->i:Ljava/util/List;

    .line 6
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    move-result-object v0

    .line 10
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 16
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Lcom/bumptech/glide/k;

    .line 22
    invoke-virtual {v1, p1}, Lcom/bumptech/glide/k;->onTrimMemory(I)V

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    iget-object v0, p0, Lcom/bumptech/glide/b;->c:Lcom/bumptech/glide/load/engine/cache/j;

    .line 28
    invoke-interface {v0, p1}, Lcom/bumptech/glide/load/engine/cache/j;->b(I)V

    .line 31
    iget-object v0, p0, Lcom/bumptech/glide/b;->b:Lcom/bumptech/glide/load/engine/bitmap_recycle/e;

    .line 33
    invoke-interface {v0, p1}, Lcom/bumptech/glide/load/engine/bitmap_recycle/e;->b(I)V

    .line 36
    iget-object v0, p0, Lcom/bumptech/glide/b;->f:Lcom/bumptech/glide/load/engine/bitmap_recycle/b;

    .line 38
    invoke-interface {v0, p1}, Lcom/bumptech/glide/load/engine/bitmap_recycle/b;->b(I)V

    .line 41
    return-void
.end method
