.class public final LE1/e;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final f:Ljava/lang/Object;


# instance fields
.field public final a:Lcom/jarvis/assistant/JarvisApp;

.field public final b:LD1/f;

.field public final c:Landroid/media/AudioManager;

.field public final d:Landroid/hardware/camera2/CameraManager;

.field public volatile e:Z


# direct methods
.method static constructor <clinit>()V
    .locals 122

    new-instance v0, LX1/d;

    const-string v1, "instagram"

    const-string v2, "com.instagram.android"

    invoke-direct {v0, v1, v2}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v1, LX1/d;

    const-string v3, "insta"

    invoke-direct {v1, v3, v2}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v2, LX1/d;

    const-string v3, "whatsapp"

    const-string v4, "com.whatsapp"

    invoke-direct {v2, v3, v4}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v3, LX1/d;

    const-string v5, "whats app"

    invoke-direct {v3, v5, v4}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v4, LX1/d;

    const-string v5, "facebook"

    const-string v6, "com.facebook.katana"

    invoke-direct {v4, v5, v6}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v5, LX1/d;

    const-string v7, "fb"

    invoke-direct {v5, v7, v6}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v6, LX1/d;

    const-string v7, "messenger"

    const-string v8, "com.facebook.orca"

    invoke-direct {v6, v7, v8}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v7, LX1/d;

    const-string v9, "fb messenger"

    invoke-direct {v7, v9, v8}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v8, LX1/d;

    const-string v9, "twitter"

    const-string v10, "com.twitter.android"

    invoke-direct {v8, v9, v10}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v9, LX1/d;

    const-string v11, "x"

    invoke-direct {v9, v11, v10}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v10, LX1/d;

    const-string v11, "snapchat"

    const-string v12, "com.snapchat.android"

    invoke-direct {v10, v11, v12}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v11, LX1/d;

    const-string v13, "snap"

    invoke-direct {v11, v13, v12}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v12, LX1/d;

    const-string v13, "telegram"

    const-string v14, "org.telegram.messenger"

    invoke-direct {v12, v13, v14}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v13, LX1/d;

    const-string v15, "tg"

    invoke-direct {v13, v15, v14}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v14, LX1/d;

    const-string v15, "linkedin"

    move-object/from16 v16, v13

    const-string v13, "com.linkedin.android"

    invoke-direct {v14, v15, v13}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v15, LX1/d;

    const-string v13, "pinterest"

    move-object/from16 v17, v14

    const-string v14, "com.pinterest"

    invoke-direct {v15, v13, v14}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v14, LX1/d;

    const-string v13, "reddit"

    move-object/from16 v18, v15

    const-string v15, "com.reddit.frontpage"

    invoke-direct {v14, v13, v15}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v15, LX1/d;

    const-string v13, "threads"

    move-object/from16 v19, v14

    const-string v14, "com.instagram.barcelona"

    invoke-direct {v15, v13, v14}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v14, LX1/d;

    const-string v13, "chatgpt"

    move-object/from16 v20, v15

    const-string v15, "com.openai.chatgpt"

    invoke-direct {v14, v13, v15}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v13, LX1/d;

    move-object/from16 v21, v14

    const-string v14, "chat gpt"

    invoke-direct {v13, v14, v15}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v14, LX1/d;

    move-object/from16 v22, v13

    const-string v13, "openai"

    invoke-direct {v14, v13, v15}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v15, LX1/d;

    const-string v13, "gemini"

    move-object/from16 v23, v14

    const-string v14, "com.google.android.apps.bard"

    invoke-direct {v15, v13, v14}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v13, LX1/d;

    move-object/from16 v24, v15

    const-string v15, "google gemini"

    invoke-direct {v13, v15, v14}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v15, LX1/d;

    move-object/from16 v25, v13

    const-string v13, "bard"

    invoke-direct {v15, v13, v14}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v14, LX1/d;

    const-string v13, "canva"

    move-object/from16 v26, v15

    const-string v15, "com.canva.editor"

    invoke-direct {v14, v13, v15}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v15, LX1/d;

    const-string v13, "copilot"

    move-object/from16 v27, v14

    const-string v14, "com.microsoft.copilot"

    invoke-direct {v15, v13, v14}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v14, LX1/d;

    const-string v13, "perplexity"

    move-object/from16 v28, v15

    const-string v15, "ai.perplexity.app.android"

    invoke-direct {v14, v13, v15}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v15, LX1/d;

    const-string v13, "chrome"

    move-object/from16 v29, v14

    const-string v14, "com.android.chrome"

    invoke-direct {v15, v13, v14}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v13, LX1/d;

    move-object/from16 v30, v15

    const-string v15, "google chrome"

    invoke-direct {v13, v15, v14}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v15, LX1/d;

    move-object/from16 v31, v13

    const-string v13, "browser"

    invoke-direct {v15, v13, v14}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v14, LX1/d;

    const-string v13, "gmail"

    move-object/from16 v32, v15

    const-string v15, "com.google.android.gm"

    invoke-direct {v14, v13, v15}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v13, LX1/d;

    move-object/from16 v33, v14

    const-string v14, "mail"

    invoke-direct {v13, v14, v15}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v14, LX1/d;

    move-object/from16 v34, v13

    const-string v13, "email"

    invoke-direct {v14, v13, v15}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v15, LX1/d;

    const-string v13, "google maps"

    move-object/from16 v35, v14

    const-string v14, "com.google.android.apps.maps"

    invoke-direct {v15, v13, v14}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v13, LX1/d;

    move-object/from16 v36, v15

    const-string v15, "maps"

    invoke-direct {v13, v15, v14}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v15, LX1/d;

    move-object/from16 v37, v13

    const-string v13, "map"

    invoke-direct {v15, v13, v14}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v14, LX1/d;

    const-string v13, "google pay"

    move-object/from16 v38, v15

    const-string v15, "com.google.android.apps.nbu.paisa.user"

    invoke-direct {v14, v13, v15}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v13, LX1/d;

    move-object/from16 v39, v14

    const-string v14, "google pe"

    invoke-direct {v13, v14, v15}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v14, LX1/d;

    move-object/from16 v40, v13

    const-string v13, "gpay"

    invoke-direct {v14, v13, v15}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v13, LX1/d;

    move-object/from16 v41, v14

    const-string v14, "g pay"

    invoke-direct {v13, v14, v15}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v14, LX1/d;

    move-object/from16 v42, v13

    const-string v13, "gpe"

    invoke-direct {v14, v13, v15}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v13, LX1/d;

    move-object/from16 v43, v14

    const-string v14, "gp"

    invoke-direct {v13, v14, v15}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v14, LX1/d;

    move-object/from16 v44, v13

    const-string v13, "google play"

    invoke-direct {v14, v13, v15}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v13, LX1/d;

    move-object/from16 v45, v14

    const-string v14, "pay"

    invoke-direct {v13, v14, v15}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v15, LX1/d;

    const-string v14, "youtube"

    move-object/from16 v46, v13

    const-string v13, "com.google.android.youtube"

    invoke-direct {v15, v14, v13}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v14, LX1/d;

    move-object/from16 v47, v15

    const-string v15, "yt"

    invoke-direct {v14, v15, v13}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v15, LX1/d;

    const-string v13, "youtube music"

    move-object/from16 v48, v14

    const-string v14, "com.google.android.apps.youtube.music"

    invoke-direct {v15, v13, v14}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v13, LX1/d;

    move-object/from16 v49, v15

    const-string v15, "yt music"

    invoke-direct {v13, v15, v14}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v15, LX1/d;

    const-string v14, "google photos"

    move-object/from16 v50, v13

    const-string v13, "com.google.android.apps.photos"

    invoke-direct {v15, v14, v13}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v14, LX1/d;

    move-object/from16 v51, v15

    const-string v15, "photos"

    invoke-direct {v14, v15, v13}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v15, LX1/d;

    const-string v13, "google drive"

    move-object/from16 v52, v14

    const-string v14, "com.google.android.apps.docs"

    invoke-direct {v15, v13, v14}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v13, LX1/d;

    move-object/from16 v53, v15

    const-string v15, "drive"

    invoke-direct {v13, v15, v14}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v15, LX1/d;

    const-string v14, "google docs"

    move-object/from16 v54, v13

    const-string v13, "com.google.android.apps.docs.editors.docs"

    invoke-direct {v15, v14, v13}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v14, LX1/d;

    move-object/from16 v55, v15

    const-string v15, "docs"

    invoke-direct {v14, v15, v13}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v15, LX1/d;

    const-string v13, "google sheets"

    move-object/from16 v56, v14

    const-string v14, "com.google.android.apps.docs.editors.sheets"

    invoke-direct {v15, v13, v14}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v13, LX1/d;

    move-object/from16 v57, v15

    const-string v15, "sheets"

    invoke-direct {v13, v15, v14}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v15, LX1/d;

    const-string v14, "google slides"

    move-object/from16 v58, v13

    const-string v13, "com.google.android.apps.docs.editors.slides"

    invoke-direct {v15, v14, v13}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v14, LX1/d;

    move-object/from16 v59, v15

    const-string v15, "slides"

    invoke-direct {v14, v15, v13}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v15, LX1/d;

    const-string v13, "google translate"

    move-object/from16 v60, v14

    const-string v14, "com.google.android.apps.translate"

    invoke-direct {v15, v13, v14}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v13, LX1/d;

    move-object/from16 v61, v15

    const-string v15, "translate"

    invoke-direct {v13, v15, v14}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v15, LX1/d;

    const-string v14, "google meet"

    move-object/from16 v62, v13

    const-string v13, "com.google.android.apps.tachyon"

    invoke-direct {v15, v14, v13}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v14, LX1/d;

    move-object/from16 v63, v15

    const-string v15, "meet"

    invoke-direct {v14, v15, v13}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v15, LX1/d;

    const-string v13, "google lens"

    move-object/from16 v64, v14

    const-string v14, "com.google.ar.lens"

    invoke-direct {v15, v13, v14}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v13, LX1/d;

    move-object/from16 v65, v15

    const-string v15, "lens"

    invoke-direct {v13, v15, v14}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v15, LX1/d;

    const-string v14, "google calendar"

    move-object/from16 v66, v13

    const-string v13, "com.google.android.calendar"

    invoke-direct {v15, v14, v13}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v14, LX1/d;

    move-object/from16 v67, v15

    const-string v15, "calendar"

    invoke-direct {v14, v15, v13}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v15, LX1/d;

    const-string v13, "google keep"

    move-object/from16 v68, v14

    const-string v14, "com.google.android.keep"

    invoke-direct {v15, v13, v14}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v13, LX1/d;

    move-object/from16 v69, v15

    const-string v15, "keep"

    invoke-direct {v13, v15, v14}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v15, LX1/d;

    move-object/from16 v70, v13

    const-string v13, "notes"

    invoke-direct {v15, v13, v14}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v14, LX1/d;

    const-string v13, "google assistant"

    move-object/from16 v71, v15

    const-string v15, "com.google.android.apps.googleassistant"

    invoke-direct {v14, v13, v15}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v13, LX1/d;

    move-object/from16 v72, v14

    const-string v14, "assistant"

    invoke-direct {v13, v14, v15}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v15, LX1/d;

    const-string v14, "playstore"

    move-object/from16 v73, v13

    const-string v13, "com.android.vending"

    invoke-direct {v15, v14, v13}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v14, LX1/d;

    move-object/from16 v74, v15

    const-string v15, "play store"

    invoke-direct {v14, v15, v13}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v15, LX1/d;

    move-object/from16 v75, v14

    const-string v14, "google play store"

    invoke-direct {v15, v14, v13}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v14, LX1/d;

    move-object/from16 v76, v15

    const-string v15, "app store"

    invoke-direct {v14, v15, v13}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v15, LX1/d;

    const-string v13, "spotify"

    move-object/from16 v77, v14

    const-string v14, "com.spotify.music"

    invoke-direct {v15, v13, v14}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v14, LX1/d;

    const-string v13, "netflix"

    move-object/from16 v78, v15

    const-string v15, "com.netflix.mediaclient"

    invoke-direct {v14, v13, v15}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v15, LX1/d;

    const-string v13, "amazon prime"

    move-object/from16 v79, v14

    const-string v14, "com.amazon.avod.thirdpartyclient"

    invoke-direct {v15, v13, v14}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v13, LX1/d;

    move-object/from16 v80, v15

    const-string v15, "prime video"

    invoke-direct {v13, v15, v14}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v15, LX1/d;

    move-object/from16 v81, v13

    const-string v13, "prime"

    invoke-direct {v15, v13, v14}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v14, LX1/d;

    const-string v13, "hotstar"

    move-object/from16 v82, v15

    const-string v15, "in.startv.hotstar"

    invoke-direct {v14, v13, v15}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v13, LX1/d;

    move-object/from16 v83, v14

    const-string v14, "disney hotstar"

    invoke-direct {v13, v14, v15}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v15, LX1/d;

    const-string v14, "jio cinema"

    move-object/from16 v84, v13

    const-string v13, "com.jio.media.ondemand"

    invoke-direct {v15, v14, v13}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v14, LX1/d;

    move-object/from16 v85, v15

    const-string v15, "jiocinema"

    invoke-direct {v14, v15, v13}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v15, LX1/d;

    const-string v13, "zee5"

    move-object/from16 v86, v14

    const-string v14, "com.graymatrix.did"

    invoke-direct {v15, v13, v14}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v14, LX1/d;

    const-string v13, "sony liv"

    move-object/from16 v87, v15

    const-string v15, "com.sonyliv"

    invoke-direct {v14, v13, v15}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v15, LX1/d;

    const-string v13, "phonepe"

    move-object/from16 v88, v14

    const-string v14, "com.phonepe.app"

    invoke-direct {v15, v13, v14}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v13, LX1/d;

    move-object/from16 v89, v15

    const-string v15, "phone pe"

    invoke-direct {v13, v15, v14}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v15, LX1/d;

    const-string v14, "paytm"

    move-object/from16 v90, v13

    const-string v13, "net.one97.paytm"

    invoke-direct {v15, v14, v13}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v14, LX1/d;

    const-string v13, "amazon"

    move-object/from16 v91, v15

    const-string v15, "in.amazon.mShop.android.shopping"

    invoke-direct {v14, v13, v15}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v13, LX1/d;

    move-object/from16 v92, v14

    const-string v14, "amazon shopping"

    invoke-direct {v13, v14, v15}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v15, LX1/d;

    const-string v14, "flipkart"

    move-object/from16 v93, v13

    const-string v13, "com.flipkart.android"

    invoke-direct {v15, v14, v13}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v14, LX1/d;

    const-string v13, "cred"

    move-object/from16 v94, v15

    const-string v15, "com.dreamplug.androidapp"

    invoke-direct {v14, v13, v15}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v15, LX1/d;

    const-string v13, "myntra"

    move-object/from16 v95, v14

    const-string v14, "com.myntra.android"

    invoke-direct {v15, v13, v14}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v14, LX1/d;

    const-string v13, "calculator"

    move-object/from16 v96, v15

    const-string v15, "com.google.android.calculator"

    invoke-direct {v14, v13, v15}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v13, LX1/d;

    move-object/from16 v97, v14

    const-string v14, "calc"

    invoke-direct {v13, v14, v15}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v15, LX1/d;

    const-string v14, "clock"

    move-object/from16 v98, v13

    const-string v13, "com.google.android.deskclock"

    invoke-direct {v15, v14, v13}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v14, LX1/d;

    move-object/from16 v99, v15

    const-string v15, "alarm"

    invoke-direct {v14, v15, v13}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v15, LX1/d;

    move-object/from16 v100, v14

    const-string v14, "timer"

    invoke-direct {v15, v14, v13}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v14, LX1/d;

    const-string v13, "files"

    move-object/from16 v101, v15

    const-string v15, "com.google.android.apps.nbu.files"

    invoke-direct {v14, v13, v15}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v13, LX1/d;

    move-object/from16 v102, v14

    const-string v14, "file manager"

    invoke-direct {v13, v14, v15}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v15, LX1/d;

    const-string v14, "contacts"

    move-object/from16 v103, v13

    const-string v13, "com.google.android.contacts"

    invoke-direct {v15, v14, v13}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v14, LX1/d;

    const-string v13, "dialer"

    move-object/from16 v104, v15

    const-string v15, "com.google.android.dialer"

    invoke-direct {v14, v13, v15}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v13, LX1/d;

    move-object/from16 v105, v14

    const-string v14, "phone"

    invoke-direct {v13, v14, v15}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v15, LX1/d;

    const-string v14, "zoom"

    move-object/from16 v106, v13

    const-string v13, "us.zoom.videomeetings"

    invoke-direct {v15, v14, v13}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v14, LX1/d;

    const-string v13, "teams"

    move-object/from16 v107, v15

    const-string v15, "com.microsoft.teams"

    invoke-direct {v14, v13, v15}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v13, LX1/d;

    move-object/from16 v108, v14

    const-string v14, "microsoft teams"

    invoke-direct {v13, v14, v15}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v15, LX1/d;

    const-string v14, "skype"

    move-object/from16 v109, v13

    const-string v13, "com.skype.raider"

    invoke-direct {v15, v14, v13}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v14, LX1/d;

    const-string v13, "signal"

    move-object/from16 v110, v15

    const-string v15, "org.thoughtcrime.securesms"

    invoke-direct {v14, v13, v15}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v15, LX1/d;

    const-string v13, "pubg"

    move-object/from16 v111, v14

    const-string v14, "com.pubg.imobile"

    invoke-direct {v15, v13, v14}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v13, LX1/d;

    move-object/from16 v112, v15

    const-string v15, "bgmi"

    invoke-direct {v13, v15, v14}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v15, LX1/d;

    const-string v14, "free fire"

    move-object/from16 v113, v13

    const-string v13, "com.dts.freefireth"

    invoke-direct {v15, v14, v13}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v14, LX1/d;

    const-string v13, "call of duty"

    move-object/from16 v114, v15

    const-string v15, "com.activision.callofduty.shooter"

    invoke-direct {v14, v13, v15}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v13, LX1/d;

    move-object/from16 v115, v14

    const-string v14, "cod"

    invoke-direct {v13, v14, v15}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v15, LX1/d;

    const-string v14, "uber"

    move-object/from16 v116, v13

    const-string v13, "com.ubercab"

    invoke-direct {v15, v14, v13}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v14, LX1/d;

    const-string v13, "ola"

    move-object/from16 v117, v15

    const-string v15, "com.olacabs.customer"

    invoke-direct {v14, v13, v15}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v15, LX1/d;

    const-string v13, "swiggy"

    move-object/from16 v118, v14

    const-string v14, "in.swiggy.android"

    invoke-direct {v15, v13, v14}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v14, LX1/d;

    const-string v13, "zomato"

    move-object/from16 v119, v15

    const-string v15, "com.application.zomato"

    invoke-direct {v14, v13, v15}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v15, LX1/d;

    const-string v13, "weather"

    move-object/from16 v120, v14

    const-string v14, "com.google.android.apps.weather"

    invoke-direct {v15, v13, v14}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    move-object/from16 v13, v16

    move-object/from16 v16, v19

    move-object/from16 v19, v21

    move-object/from16 v21, v23

    move-object/from16 v14, v17

    move-object/from16 v121, v15

    move-object/from16 v17, v20

    move-object/from16 v23, v24

    move-object/from16 v24, v26

    move-object/from16 v26, v28

    move-object/from16 v28, v30

    move-object/from16 v30, v32

    move-object/from16 v15, v18

    move-object/from16 v18, v19

    move-object/from16 v19, v22

    move-object/from16 v20, v21

    move-object/from16 v21, v23

    move-object/from16 v22, v25

    move-object/from16 v23, v24

    move-object/from16 v24, v27

    move-object/from16 v25, v26

    move-object/from16 v26, v29

    move-object/from16 v27, v28

    move-object/from16 v28, v31

    move-object/from16 v29, v30

    move-object/from16 v30, v33

    move-object/from16 v31, v34

    move-object/from16 v32, v35

    move-object/from16 v33, v36

    move-object/from16 v34, v37

    move-object/from16 v35, v38

    move-object/from16 v36, v39

    move-object/from16 v37, v40

    move-object/from16 v38, v41

    move-object/from16 v39, v42

    move-object/from16 v40, v43

    move-object/from16 v41, v44

    move-object/from16 v42, v45

    move-object/from16 v43, v46

    move-object/from16 v44, v47

    move-object/from16 v45, v48

    move-object/from16 v46, v49

    move-object/from16 v47, v50

    move-object/from16 v48, v51

    move-object/from16 v49, v52

    move-object/from16 v50, v53

    move-object/from16 v51, v54

    move-object/from16 v52, v55

    move-object/from16 v53, v56

    move-object/from16 v54, v57

    move-object/from16 v55, v58

    move-object/from16 v56, v59

    move-object/from16 v57, v60

    move-object/from16 v58, v61

    move-object/from16 v59, v62

    move-object/from16 v60, v63

    move-object/from16 v61, v64

    move-object/from16 v62, v65

    move-object/from16 v63, v66

    move-object/from16 v64, v67

    move-object/from16 v65, v68

    move-object/from16 v66, v69

    move-object/from16 v67, v70

    move-object/from16 v68, v71

    move-object/from16 v69, v72

    move-object/from16 v70, v73

    move-object/from16 v71, v74

    move-object/from16 v72, v75

    move-object/from16 v73, v76

    move-object/from16 v74, v77

    move-object/from16 v75, v78

    move-object/from16 v76, v79

    move-object/from16 v77, v80

    move-object/from16 v78, v81

    move-object/from16 v79, v82

    move-object/from16 v80, v83

    move-object/from16 v81, v84

    move-object/from16 v82, v85

    move-object/from16 v83, v86

    move-object/from16 v84, v87

    move-object/from16 v85, v88

    move-object/from16 v86, v89

    move-object/from16 v87, v90

    move-object/from16 v88, v91

    move-object/from16 v89, v92

    move-object/from16 v90, v93

    move-object/from16 v91, v94

    move-object/from16 v92, v95

    move-object/from16 v93, v96

    move-object/from16 v94, v97

    move-object/from16 v95, v98

    move-object/from16 v96, v99

    move-object/from16 v97, v100

    move-object/from16 v98, v101

    move-object/from16 v99, v102

    move-object/from16 v100, v103

    move-object/from16 v101, v104

    move-object/from16 v102, v105

    move-object/from16 v103, v106

    move-object/from16 v104, v107

    move-object/from16 v105, v108

    move-object/from16 v106, v109

    move-object/from16 v107, v110

    move-object/from16 v108, v111

    move-object/from16 v109, v112

    move-object/from16 v110, v113

    move-object/from16 v111, v114

    move-object/from16 v112, v115

    move-object/from16 v113, v116

    move-object/from16 v114, v117

    move-object/from16 v115, v118

    move-object/from16 v116, v119

    move-object/from16 v117, v120

    move-object/from16 v118, v121

    filled-new-array/range {v0 .. v118}, [LX1/d;

    move-result-object v0

    invoke-static {v0}, LY1/v;->v0([LX1/d;)Ljava/util/Map;

    move-result-object v0

    sput-object v0, LE1/e;->f:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lcom/jarvis/assistant/JarvisApp;LD1/f;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LE1/e;->a:Lcom/jarvis/assistant/JarvisApp;

    iput-object p2, p0, LE1/e;->b:LD1/f;

    const-string p2, "audio"

    invoke-virtual {p1, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p2

    const-string v0, "null cannot be cast to non-null type android.media.AudioManager"

    invoke-static {v0, p2}, Lkotlin/jvm/internal/i;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast p2, Landroid/media/AudioManager;

    iput-object p2, p0, LE1/e;->c:Landroid/media/AudioManager;

    const-string p2, "camera"

    invoke-virtual {p1, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    const-string p2, "null cannot be cast to non-null type android.hardware.camera2.CameraManager"

    invoke-static {p2, p1}, Lkotlin/jvm/internal/i;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast p1, Landroid/hardware/camera2/CameraManager;

    iput-object p1, p0, LE1/e;->d:Landroid/hardware/camera2/CameraManager;

    :try_start_0
    new-instance p2, LE1/b;

    invoke-direct {p2, p0}, LE1/b;-><init>(LE1/e;)V

    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    invoke-virtual {p1, p2, v0}, Landroid/hardware/camera2/CameraManager;->registerTorchCallback(Landroid/hardware/camera2/CameraManager$TorchCallback;Landroid/os/Handler;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    const-string p2, "Error registering torch callback: "

    const-string v0, "PhoneControlManager"

    invoke-static {p2, p1, v0}, Lt/a;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    :goto_0
    return-void
.end method

.method public static c(Ljava/lang/String;)Ljava/util/ArrayList;
    .locals 9

    const/4 v0, 0x6

    const-string v1, "input"

    invoke-static {v1, p0}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    new-instance v2, Ls2/h;

    sget-object v3, Ls2/i;->b:[Ls2/i;

    const-string v3, "https?://[^\\s,\"\'<>]+"

    const/4 v4, 0x0

    invoke-direct {v2, v3, v4}, Ls2/h;-><init>(Ljava/lang/String;I)V

    invoke-static {v2, p0}, Ls2/h;->a(Ls2/h;Ljava/lang/String;)Li2/g;

    move-result-object v2

    new-instance v3, Lr2/f;

    invoke-direct {v3, v2}, Lr2/f;-><init>(Li2/g;)V

    :cond_0
    :goto_0
    invoke-virtual {v3}, Lr2/f;->hasNext()Z

    move-result v2

    const-string v5, "group(...)"

    if-eqz v2, :cond_1

    invoke-virtual {v3}, Lr2/f;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ls2/e;

    iget-object v2, v2, Ls2/e;->a:Ljava/util/regex/Matcher;

    invoke-virtual {v2}, Ljava/util/regex/Matcher;->group()Ljava/lang/String;

    move-result-object v2

    invoke-static {v5, v2}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    new-array v5, v0, [C

    fill-array-data v5, :array_0

    invoke-static {v2, v5}, Ls2/j;->i1(Ljava/lang/String;[C)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v5

    if-lez v5, :cond_0

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_0

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    new-instance v2, Ls2/h;

    sget-object v3, Ls2/i;->b:[Ls2/i;

    const-string v3, "\\b(?:www\\.)?([a-zA-Z0-9-]+\\.)+(com|in|org|net|io|co|dev|app|ai|gov|edu|me|tech|info|online|xyz|site|store|cc|tv|uk|us|ca|de|fr|jp|cn|biz)(/[^\\s,\"\'<>]*)?\\b"

    invoke-direct {v2, v3, v4}, Ls2/h;-><init>(Ljava/lang/String;I)V

    invoke-static {v2, p0}, Ls2/h;->a(Ls2/h;Ljava/lang/String;)Li2/g;

    move-result-object p0

    new-instance v2, Lr2/f;

    invoke-direct {v2, p0}, Lr2/f;-><init>(Li2/g;)V

    :cond_2
    :goto_1
    invoke-virtual {v2}, Lr2/f;->hasNext()Z

    move-result p0

    if-eqz p0, :cond_8

    invoke-virtual {v2}, Lr2/f;->next()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ls2/e;

    iget-object p0, p0, Ls2/e;->a:Ljava/util/regex/Matcher;

    invoke-virtual {p0}, Ljava/util/regex/Matcher;->group()Ljava/lang/String;

    move-result-object p0

    invoke-static {v5, p0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    new-array v3, v0, [C

    fill-array-data v3, :array_1

    invoke-static {p0, v3}, Ls2/j;->i1(Ljava/lang/String;[C)Ljava/lang/String;

    move-result-object p0

    const-string v3, "http://"

    const/4 v4, 0x1

    invoke-static {p0, v3, v4}, Ls2/r;->D0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v3

    if-nez v3, :cond_4

    const-string v3, "https://"

    invoke-static {p0, v3, v4}, Ls2/r;->D0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v6

    if-eqz v6, :cond_3

    goto :goto_2

    :cond_3
    invoke-virtual {v3, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    goto :goto_3

    :cond_4
    :goto_2
    move-object v3, p0

    :goto_3
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v6

    if-eqz v6, :cond_5

    goto :goto_4

    :cond_5
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_6
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_7

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    invoke-static {v7, v3}, Ls2/r;->z0(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v8

    if-nez v8, :cond_2

    invoke-static {v7, p0, v4}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v7

    if-eqz v7, :cond_6

    goto :goto_1

    :cond_7
    :goto_4
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_8
    return-object v1

    nop

    :array_0
    .array-data 2
        0x2es
        0x2cs
        0x3bs
        0x21s
        0x3fs
        0x29s
    .end array-data

    :array_1
    .array-data 2
        0x2es
        0x2cs
        0x3bs
        0x21s
        0x3fs
        0x29s
    .end array-data
.end method

.method public static h(Ljava/lang/String;)Ljava/lang/String;
    .locals 11

    invoke-static {p0}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    const-string v1, "ROOT"

    const-string v2, "toLowerCase(...)"

    invoke-static {v0, v1, p0, v0, v2}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v7, "open url"

    const-string v8, "navigate to"

    const-string v3, "open website"

    const-string v4, "open site"

    const-string v5, "visit website"

    const-string v6, "visit site"

    const-string v9, "visit"

    const-string v10, "open"

    filled-new-array/range {v3 .. v10}, [Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    const/4 v5, 0x0

    if-eqz v4, :cond_1

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    invoke-static {v0, v4, v5}, Ls2/r;->D0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v6

    if-eqz v6, :cond_0

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v4

    invoke-virtual {p0, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v4

    const-string v6, "substring(...)"

    invoke-static {v6, v4}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v4}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v6

    if-lez v6, :cond_0

    move-object p0, v4

    :cond_1
    const-string v0, "http://"

    const/4 v3, 0x1

    invoke-static {p0, v0, v3}, Ls2/r;->D0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-nez v0, :cond_13

    const-string v0, "https://"

    invoke-static {p0, v0, v3}, Ls2/r;->D0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v3

    if-eqz v3, :cond_2

    goto/16 :goto_5

    :cond_2
    sget-object v3, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v3, v1, p0, v3, v2}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "google flow"

    invoke-static {v1, v2, v5}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-nez v2, :cond_12

    const-string v2, "flow website"

    invoke-static {v1, v2, v5}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-nez v2, :cond_12

    const-string v2, "flow"

    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_12

    const-string v2, "flow ai"

    invoke-static {v1, v2, v5}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-eqz v2, :cond_3

    goto/16 :goto_4

    :cond_3
    const-string v2, "chatgpt.com"

    invoke-static {v1, v2, v5}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-nez v2, :cond_11

    const-string v2, "chatgpt website"

    invoke-static {v1, v2, v5}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-nez v2, :cond_11

    const-string v2, "chatgpt site"

    invoke-static {v1, v2, v5}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-eqz v2, :cond_4

    goto/16 :goto_3

    :cond_4
    const-string v2, "canva.com"

    invoke-static {v1, v2, v5}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-nez v2, :cond_10

    const-string v2, "canva website"

    invoke-static {v1, v2, v5}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-nez v2, :cond_10

    const-string v2, "canva site"

    invoke-static {v1, v2, v5}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-eqz v2, :cond_5

    goto/16 :goto_2

    :cond_5
    const-string v2, "gemini.google"

    invoke-static {v1, v2, v5}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-nez v2, :cond_f

    const-string v2, "gemini website"

    invoke-static {v1, v2, v5}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-nez v2, :cond_f

    const-string v2, "gemini site"

    invoke-static {v1, v2, v5}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-eqz v2, :cond_6

    goto/16 :goto_1

    :cond_6
    const-string v2, "runway"

    invoke-static {v1, v2, v5}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-eqz v2, :cond_7

    const-string p0, "https://runwayml.com"

    return-object p0

    :cond_7
    const-string v2, "pika"

    invoke-static {v1, v2, v5}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-eqz v2, :cond_8

    const-string p0, "https://pika.art"

    return-object p0

    :cond_8
    const-string v2, "luma"

    invoke-static {v1, v2, v5}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-eqz v2, :cond_9

    const-string p0, "https://lumalabs.ai"

    return-object p0

    :cond_9
    const-string v2, "midjourney"

    invoke-static {v1, v2, v5}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-eqz v2, :cond_a

    const-string p0, "https://www.midjourney.com"

    return-object p0

    :cond_a
    const-string v2, "kling"

    invoke-static {v1, v2, v5}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-eqz v2, :cond_b

    const-string p0, "https://klingai.com"

    return-object p0

    :cond_b
    const-string v2, "^([a-zA-Z0-9-]+\\.)+(com|in|org|net|io|co|dev|app|ai|gov|edu|me|tech|info|online|xyz|site|store|cc|tv|uk|us|ca|de|fr|jp|cn|biz)(/.*)?$"

    const-string v3, "compile(...)"

    invoke-static {v2, v3, v1}, LC1/a;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_c

    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_c
    const-string v2, "www."

    invoke-static {v1, v2, v5}, Ls2/r;->D0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v2

    if-nez v2, :cond_e

    const-string v2, "."

    invoke-static {v1, v2, v5}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v3

    if-eqz v3, :cond_d

    const-string v3, " "

    invoke-static {v1, v3, v5}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v3

    if-nez v3, :cond_d

    const/4 v3, 0x6

    invoke-static {v1, v2, v5, v5, v3}, Ls2/j;->O0(Ljava/lang/CharSequence;Ljava/lang/String;IZI)I

    move-result v2

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    add-int/lit8 v1, v1, -0x2

    if-ge v2, v1, :cond_d

    goto :goto_0

    :cond_d
    const/4 p0, 0x0

    return-object p0

    :cond_e
    :goto_0
    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_f
    :goto_1
    const-string p0, "https://gemini.google.com"

    return-object p0

    :cond_10
    :goto_2
    const-string p0, "https://www.canva.com"

    return-object p0

    :cond_11
    :goto_3
    const-string p0, "https://chatgpt.com"

    return-object p0

    :cond_12
    :goto_4
    const-string p0, "https://flow.google.com"

    :cond_13
    :goto_5
    return-object p0
.end method


# virtual methods
.method public final a(Z)Ljava/lang/String;
    .locals 6

    iget-object v0, p0, LE1/e;->a:Lcom/jarvis/assistant/JarvisApp;

    invoke-static {v0}, Landroid/provider/Settings$System;->canWrite(Landroid/content/Context;)Z

    move-result v1

    if-nez v1, :cond_0

    const-string p1, "Please grant System Settings permission to allow brightness adjustment."

    return-object p1

    :cond_0
    :try_start_0
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v1

    const-string v2, "screen_brightness_mode"

    const/4 v3, 0x0

    invoke-static {v1, v2, v3}, Landroid/provider/Settings$System;->putInt(Landroid/content/ContentResolver;Ljava/lang/String;I)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    const/16 v1, 0x64

    :try_start_1
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v2

    const-string v3, "screen_brightness_float"

    invoke-static {v2, v3}, Landroid/provider/Settings$System;->getFloat(Landroid/content/ContentResolver;Ljava/lang/String;)F

    move-result v2

    int-to-float v3, v1

    mul-float/2addr v2, v3

    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    move-result v3

    if-nez v3, :cond_1

    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    move-result v0

    goto :goto_1

    :cond_1
    new-instance v2, Ljava/lang/IllegalArgumentException;

    const-string v3, "Cannot round NaN value."

    invoke-direct {v2, v3}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v2
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    :catch_1
    :try_start_2
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v0

    const-string v2, "screen_brightness"

    invoke-static {v0, v2}, Landroid/provider/Settings$System;->getInt(Landroid/content/ContentResolver;Ljava/lang/String;)I

    move-result v0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    goto :goto_0

    :catch_2
    const/16 v0, 0x80

    :goto_0
    int-to-double v2, v0

    const-wide v4, 0x406fe00000000000L    # 255.0

    div-double/2addr v2, v4

    int-to-double v0, v1

    mul-double/2addr v2, v0

    invoke-static {v2, v3}, La/a;->O(D)I

    move-result v0

    :goto_1
    if-eqz p1, :cond_2

    const/16 p1, 0x14

    goto :goto_2

    :cond_2
    const/16 p1, -0x14

    :goto_2
    add-int/2addr v0, p1

    invoke-virtual {p0, v0}, LE1/e;->j(I)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public final b(Z)Ljava/lang/String;
    .locals 10

    const-string v0, "Volume decreased to "

    const-string v1, "Volume increased to "

    iget-object v2, p0, LE1/e;->c:Landroid/media/AudioManager;

    const/4 v3, 0x3

    invoke-virtual {v2, v3}, Landroid/media/AudioManager;->getStreamMaxVolume(I)I

    move-result v4

    invoke-virtual {v2, v3}, Landroid/media/AudioManager;->getStreamVolume(I)I

    move-result v5

    int-to-double v6, v4

    const-wide v8, 0x3fc3333333333333L    # 0.15

    mul-double/2addr v6, v8

    invoke-static {v6, v7}, La/a;->O(D)I

    move-result v6

    const/4 v7, 0x1

    invoke-static {v7, v6}, Ljava/lang/Math;->max(II)I

    move-result v6

    if-eqz p1, :cond_0

    add-int/2addr v5, v6

    goto :goto_0

    :cond_0
    sub-int/2addr v5, v6

    :goto_0
    const/4 v6, 0x0

    invoke-static {v5, v6, v4}, La/a;->m(III)I

    move-result v5

    const/4 v6, 0x5

    :try_start_0
    invoke-virtual {v2, v3, v5, v6}, Landroid/media/AudioManager;->setStreamVolume(III)V

    int-to-float v2, v5

    int-to-float v3, v4

    div-float/2addr v2, v3

    const/16 v3, 0x64

    int-to-float v3, v3

    mul-float/2addr v2, v3

    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    move-result v3

    if-nez v3, :cond_2

    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    move-result v2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    const-string v3, " percent."

    if-eqz p1, :cond_1

    :try_start_1
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :goto_1
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    goto :goto_3

    :catch_0
    move-exception p1

    goto :goto_2

    :cond_1
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_1

    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Cannot round NaN value."

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    :goto_2
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Error adjusting volume: "

    const-string v2, "PhoneControlManager"

    invoke-static {v1, v0, v2, p1}, Lt/a;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    const-string p1, "Failed to adjust volume."

    :goto_3
    return-object p1
.end method

.method public final d()Ljava/lang/String;
    .locals 10

    const-string v0, "PhoneControlManager"

    iget-object v1, p0, LE1/e;->d:Landroid/hardware/camera2/CameraManager;

    :try_start_0
    invoke-virtual {v1}, Landroid/hardware/camera2/CameraManager;->getCameraIdList()[Ljava/lang/String;

    move-result-object v2

    const-string v3, "getCameraIdList(...)"

    invoke-static {v3, v2}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    array-length v3, v2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    const/4 v4, 0x0

    move v5, v4

    :goto_0
    const-string v6, "getCameraCharacteristics(...)"

    if-ge v5, v3, :cond_2

    :try_start_1
    aget-object v7, v2, v5

    invoke-virtual {v1, v7}, Landroid/hardware/camera2/CameraManager;->getCameraCharacteristics(Ljava/lang/String;)Landroid/hardware/camera2/CameraCharacteristics;

    move-result-object v8

    invoke-static {v6, v8}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    sget-object v6, Landroid/hardware/camera2/CameraCharacteristics;->FLASH_INFO_AVAILABLE:Landroid/hardware/camera2/CameraCharacteristics$Key;

    invoke-virtual {v8, v6}, Landroid/hardware/camera2/CameraCharacteristics;->get(Landroid/hardware/camera2/CameraCharacteristics$Key;)Ljava/lang/Object;

    move-result-object v6

    sget-object v9, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v6, v9}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    sget-object v9, Landroid/hardware/camera2/CameraCharacteristics;->LENS_FACING:Landroid/hardware/camera2/CameraCharacteristics$Key;

    invoke-virtual {v8, v9}, Landroid/hardware/camera2/CameraCharacteristics;->get(Landroid/hardware/camera2/CameraCharacteristics$Key;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Integer;

    if-eqz v6, :cond_1

    if-nez v8, :cond_0

    goto :goto_1

    :cond_0
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v6

    const/4 v8, 0x1

    if-ne v6, v8, :cond_1

    return-object v7

    :catch_0
    move-exception v1

    goto :goto_3

    :cond_1
    :goto_1
    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    :cond_2
    array-length v3, v2

    :goto_2
    if-ge v4, v3, :cond_4

    aget-object v5, v2, v4

    invoke-virtual {v1, v5}, Landroid/hardware/camera2/CameraManager;->getCameraCharacteristics(Ljava/lang/String;)Landroid/hardware/camera2/CameraCharacteristics;

    move-result-object v7

    invoke-static {v6, v7}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    sget-object v8, Landroid/hardware/camera2/CameraCharacteristics;->FLASH_INFO_AVAILABLE:Landroid/hardware/camera2/CameraCharacteristics$Key;

    invoke-virtual {v7, v8}, Landroid/hardware/camera2/CameraCharacteristics;->get(Landroid/hardware/camera2/CameraCharacteristics$Key;)Ljava/lang/Object;

    move-result-object v7

    sget-object v8, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v7, v8}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_3

    return-object v5

    :cond_3
    add-int/lit8 v4, v4, 0x1

    goto :goto_2

    :cond_4
    invoke-static {v2}, LY1/h;->c0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "No camera with FLASH_INFO_AVAILABLE == true found in: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_4

    :goto_3
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    const-string v3, "findTorchCameraId failed: "

    invoke-static {v3, v2, v0, v1}, Lt/a;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    :goto_4
    const/4 v0, 0x0

    return-object v0
.end method

.method public final e(Ljava/util/List;Ld2/c;)Ljava/lang/Object;
    .locals 4

    instance-of v0, p2, LE1/c;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, LE1/c;

    iget v1, v0, LE1/c;->e:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LE1/c;->e:I

    goto :goto_0

    :cond_0
    new-instance v0, LE1/c;

    invoke-direct {v0, p0, p2}, LE1/c;-><init>(LE1/e;Ld2/c;)V

    :goto_0
    iget-object p2, v0, LE1/c;->c:Ljava/lang/Object;

    sget-object v1, Lc2/a;->b:Lc2/a;

    iget v2, v0, LE1/c;->e:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, LE1/c;->b:Ljava/util/List;

    invoke-static {p2}, LS2/a;->P(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p2}, LS2/a;->P(Ljava/lang/Object;)V

    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result p2

    if-eqz p2, :cond_3

    const-string p1, "No websites specified to open."

    return-object p1

    :cond_3
    iput-object p1, v0, LE1/c;->b:Ljava/util/List;

    iput v3, v0, LE1/c;->e:I

    invoke-virtual {p0, p1, v0}, LE1/e;->g(Ljava/util/List;Ld2/c;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_4

    return-object v1

    :cond_4
    :goto_1
    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-eqz p2, :cond_6

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p2

    const-string v0, "Opening "

    if-ne p2, v3, :cond_5

    sget-object p2, LE1/a;->a:Ljava/lang/Object;

    invoke-static {p1}, LY1/i;->p0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    invoke-static {p1}, LE1/a;->d(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string p2, " in browser."

    invoke-static {v0, p1, p2}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_2

    :cond_5
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    const-string p2, " websites in separate tabs."

    invoke-static {p1, v0, p2}, LC1/a;->k(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_2

    :cond_6
    const-string p1, "Could not open specified websites."

    :goto_2
    return-object p1
.end method

.method public final f(Ljava/lang/String;)Ljava/lang/String;
    .locals 8

    const-string v0, "rawUrl"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {p1}, LE1/a;->d(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v1

    new-instance v2, Landroid/content/Intent;

    const-string v3, "android.intent.action.VIEW"

    invoke-direct {v2, v3, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    const-string v4, "com.android.chrome"

    invoke-virtual {v2, v4}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    const/high16 v4, 0x30000000

    invoke-virtual {v2, v4}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    iget-object v5, p0, LE1/e;->a:Lcom/jarvis/assistant/JarvisApp;

    invoke-virtual {v5}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v6

    const-string v7, "com.android.browser.application_id"

    invoke-virtual {v2, v7, v6}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {v5}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v2, v7, v6}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-static {v5, v2}, LK2/l;->G0(Landroid/content/Context;Landroid/content/Intent;)Z

    move-result v2

    const-string v6, "Opening "

    if-eqz v2, :cond_0

    const-string p1, " in Chrome."

    invoke-static {v6, v0, p1}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    :cond_0
    new-instance v2, Landroid/content/Intent;

    invoke-direct {v2, v3, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    invoke-virtual {v2, v4}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    invoke-virtual {v5}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v2, v7, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-static {v5, v2}, LK2/l;->G0(Landroid/content/Context;Landroid/content/Intent;)Z

    move-result v1

    const-string v2, "."

    if-eqz v1, :cond_1

    invoke-static {v6, v0, v2}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    :cond_1
    const-string v0, "Could not open "

    invoke-static {v0, p1, v2}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    :goto_0
    return-object p1
.end method

.method public final g(Ljava/util/List;Ld2/c;)Ljava/lang/Object;
    .locals 17

    move-object/from16 v0, p2

    instance-of v1, v0, LE1/d;

    if-eqz v1, :cond_0

    move-object v1, v0

    check-cast v1, LE1/d;

    iget v2, v1, LE1/d;->i:I

    const/high16 v3, -0x80000000

    and-int v4, v2, v3

    if-eqz v4, :cond_0

    sub-int/2addr v2, v3

    iput v2, v1, LE1/d;->i:I

    move-object/from16 v2, p0

    goto :goto_0

    :cond_0
    new-instance v1, LE1/d;

    move-object/from16 v2, p0

    invoke-direct {v1, v2, v0}, LE1/d;-><init>(LE1/e;Ld2/c;)V

    :goto_0
    iget-object v0, v1, LE1/d;->g:Ljava/lang/Object;

    sget-object v3, Lc2/a;->b:Lc2/a;

    iget v4, v1, LE1/d;->i:I

    const/4 v5, 0x1

    if-eqz v4, :cond_2

    if-ne v4, v5, :cond_1

    iget v4, v1, LE1/d;->f:I

    iget v7, v1, LE1/d;->e:I

    iget-object v8, v1, LE1/d;->d:Ljava/util/Iterator;

    iget-object v9, v1, LE1/d;->c:Ljava/util/List;

    iget-object v10, v1, LE1/d;->b:LE1/e;

    invoke-static {v0}, LS2/a;->P(Ljava/lang/Object;)V

    move v6, v5

    move-object v0, v9

    move/from16 v16, v7

    move v7, v4

    move/from16 v4, v16

    goto/16 :goto_5

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    invoke-static {v0}, LS2/a;->P(Ljava/lang/Object;)V

    invoke-interface/range {p1 .. p1}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_3

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object v0

    :cond_3
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    invoke-interface/range {p1 .. p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    move-object v8, v0

    move-object v10, v2

    const/4 v4, 0x0

    const/4 v7, 0x0

    move-object/from16 v0, p1

    :goto_1
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_a

    add-int/lit8 v9, v7, 0x1

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/String;

    const-string v12, "http://"

    invoke-static {v11, v12, v5}, Ls2/r;->D0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v12

    if-nez v12, :cond_5

    const-string v12, "https://"

    invoke-static {v11, v12, v5}, Ls2/r;->D0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v13

    if-eqz v13, :cond_4

    goto :goto_2

    :cond_4
    invoke-virtual {v12, v11}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    :cond_5
    :goto_2
    invoke-static {v11}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v11

    new-instance v12, Landroid/content/Intent;

    const-string v13, "android.intent.action.VIEW"

    invoke-direct {v12, v13, v11}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    const-string v14, "com.android.chrome"

    invoke-virtual {v12, v14}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    const/high16 v14, 0x30000000

    invoke-virtual {v12, v14}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    iget-object v15, v10, LE1/e;->a:Lcom/jarvis/assistant/JarvisApp;

    invoke-virtual {v15}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v15

    const-string v6, "com.android.browser.application_id"

    invoke-virtual {v12, v6, v15}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    iget-object v15, v10, LE1/e;->a:Lcom/jarvis/assistant/JarvisApp;

    invoke-virtual {v15}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v12, v6, v5}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-static {v15, v12}, LK2/l;->G0(Landroid/content/Context;Landroid/content/Intent;)Z

    move-result v5

    if-eqz v5, :cond_6

    :goto_3
    const/4 v4, 0x1

    goto :goto_4

    :cond_6
    new-instance v5, Landroid/content/Intent;

    invoke-direct {v5, v13, v11}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    invoke-virtual {v5, v14}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    invoke-virtual {v15}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v5, v6, v11}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-static {v15, v5}, LK2/l;->G0(Landroid/content/Context;Landroid/content/Intent;)Z

    move-result v5

    if-eqz v5, :cond_7

    goto :goto_3

    :cond_7
    :goto_4
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v5

    const/4 v6, 0x1

    if-le v5, v6, :cond_9

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v5

    sub-int/2addr v5, v6

    if-ge v7, v5, :cond_9

    iput-object v10, v1, LE1/d;->b:LE1/e;

    iput-object v0, v1, LE1/d;->c:Ljava/util/List;

    iput-object v8, v1, LE1/d;->d:Ljava/util/Iterator;

    iput v4, v1, LE1/d;->e:I

    iput v9, v1, LE1/d;->f:I

    iput v6, v1, LE1/d;->i:I

    const-wide/16 v11, 0x190

    invoke-static {v11, v12, v1}, Lt2/v;->g(JLb2/d;)Ljava/lang/Object;

    move-result-object v5

    if-ne v5, v3, :cond_8

    return-object v3

    :cond_8
    move v7, v9

    :goto_5
    move v5, v6

    goto/16 :goto_1

    :cond_9
    move v5, v6

    move v7, v9

    goto/16 :goto_1

    :cond_a
    move v6, v5

    if-eqz v4, :cond_b

    move v5, v6

    goto :goto_6

    :cond_b
    const/4 v5, 0x0

    :goto_6
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method

.method public final i(Ljava/lang/String;)Ljava/lang/String;
    .locals 22

    move-object/from16 v0, p0

    iget-object v1, v0, LE1/e;->a:Lcom/jarvis/assistant/JarvisApp;

    invoke-virtual {v1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v1

    sget-object v2, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    const-string v3, "ROOT"

    invoke-static {v3, v2}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    move-object/from16 v4, p1

    invoke-virtual {v4, v2}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v2

    const-string v4, "toLowerCase(...)"

    invoke-static {v4, v2}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v2}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    new-instance v5, Landroid/content/Intent;

    const-string v6, "android.intent.action.MAIN"

    const/4 v7, 0x0

    invoke-direct {v5, v6, v7}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    const-string v6, "android.intent.category.LAUNCHER"

    invoke-virtual {v5, v6}, Landroid/content/Intent;->addCategory(Ljava/lang/String;)Landroid/content/Intent;

    const/4 v6, 0x0

    :try_start_0
    invoke-virtual {v1, v5, v6}, Landroid/content/pm/PackageManager;->queryIntentActivities(Landroid/content/Intent;I)Ljava/util/List;

    move-result-object v5
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    sget-object v5, LY1/r;->b:LY1/r;

    :goto_0
    new-instance v8, Ljava/util/ArrayList;

    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_1
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_0

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Landroid/content/pm/ResolveInfo;

    invoke-virtual {v9, v1}, Landroid/content/pm/ResolveInfo;->loadLabel(Landroid/content/pm/PackageManager;)Ljava/lang/CharSequence;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v10

    sget-object v11, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v3, v11}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v10, v11}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v10

    invoke-static {v4, v10}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v10}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v10

    iget-object v9, v9, Landroid/content/pm/ResolveInfo;->activityInfo:Landroid/content/pm/ActivityInfo;

    iget-object v9, v9, Landroid/content/pm/ActivityInfo;->packageName:Ljava/lang/String;

    new-instance v11, LX1/d;

    invoke-direct {v11, v10, v9}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v8, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_0
    invoke-virtual {v8}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_1
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_2

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LX1/d;

    iget-object v10, v9, LX1/d;->b:Ljava/lang/Object;

    check-cast v10, Ljava/lang/String;

    iget-object v9, v9, LX1/d;->c:Ljava/lang/Object;

    check-cast v9, Ljava/lang/String;

    invoke-static {v10, v2}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_1

    return-object v9

    :cond_2
    const-string v5, "[\\s._-]+"

    invoke-static {v5}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v9

    const-string v10, "compile(...)"

    invoke-static {v10, v9}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v11, "input"

    invoke-static {v11, v2}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v9, v2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v9

    const-string v12, ""

    invoke-virtual {v9, v12}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    const-string v13, "replaceAll(...)"

    invoke-static {v13, v9}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v8}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v14

    :goto_2
    invoke-interface {v14}, Ljava/util/Iterator;->hasNext()Z

    move-result v15

    if-eqz v15, :cond_4

    invoke-interface {v14}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v15

    check-cast v15, LX1/d;

    iget-object v7, v15, LX1/d;->b:Ljava/lang/Object;

    check-cast v7, Ljava/lang/String;

    iget-object v15, v15, LX1/d;->c:Ljava/lang/Object;

    check-cast v15, Ljava/lang/String;

    invoke-static {v5}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v6

    invoke-static {v10, v6}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v11, v7}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v6, v7}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v6

    invoke-virtual {v6, v12}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-static {v13, v6}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v6, v9}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_3

    return-object v15

    :cond_3
    const/4 v6, 0x0

    const/4 v7, 0x0

    goto :goto_2

    :cond_4
    invoke-virtual {v8}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_5
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_7

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LX1/d;

    iget-object v7, v6, LX1/d;->b:Ljava/lang/Object;

    check-cast v7, Ljava/lang/String;

    iget-object v6, v6, LX1/d;->c:Ljava/lang/Object;

    check-cast v6, Ljava/lang/String;

    const/4 v9, 0x0

    invoke-static {v7, v2, v9}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v10

    if-nez v10, :cond_6

    invoke-static {v2, v7, v9}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v7

    if-eqz v7, :cond_5

    :cond_6
    return-object v6

    :cond_7
    invoke-virtual {v8}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_8
    :goto_3
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_c

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LX1/d;

    iget-object v7, v6, LX1/d;->b:Ljava/lang/Object;

    check-cast v7, Ljava/lang/String;

    iget-object v6, v6, LX1/d;->c:Ljava/lang/Object;

    check-cast v6, Ljava/lang/String;

    const-string v9, " "

    const-string v10, "."

    const-string v11, "_"

    const-string v12, "-"

    filled-new-array {v9, v10, v11, v12}, [Ljava/lang/String;

    move-result-object v9

    invoke-static {v7, v9}, Ls2/j;->b1(Ljava/lang/String;[Ljava/lang/String;)Ljava/util/List;

    move-result-object v7

    invoke-interface {v7}, Ljava/util/Collection;->isEmpty()Z

    move-result v9

    if-eqz v9, :cond_9

    goto :goto_3

    :cond_9
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :cond_a
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_8

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/String;

    const/4 v10, 0x0

    invoke-static {v9, v2, v10}, Ls2/r;->D0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v11

    if-nez v11, :cond_b

    invoke-static {v2, v9, v10}, Ls2/r;->D0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v9

    if-eqz v9, :cond_a

    :cond_b
    return-object v6

    :cond_c
    invoke-virtual {v8}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v5

    const v6, 0x3f266666    # 0.65f

    const/4 v7, 0x0

    :goto_4
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_18

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LX1/d;

    iget-object v9, v8, LX1/d;->b:Ljava/lang/Object;

    check-cast v9, Ljava/lang/String;

    iget-object v8, v8, LX1/d;->c:Ljava/lang/Object;

    check-cast v8, Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v10

    invoke-virtual {v9}, Ljava/lang/String;->length()I

    move-result v11

    if-le v10, v11, :cond_d

    move-object v10, v2

    goto :goto_5

    :cond_d
    move-object v10, v9

    :goto_5
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v11

    invoke-virtual {v9}, Ljava/lang/String;->length()I

    move-result v12

    if-le v11, v12, :cond_e

    goto :goto_6

    :cond_e
    move-object v9, v2

    :goto_6
    invoke-virtual {v10}, Ljava/lang/String;->length()I

    move-result v11

    if-nez v11, :cond_f

    const/high16 v9, 0x3f800000    # 1.0f

    move-object/from16 v20, v2

    move-object/from16 v18, v5

    move-object/from16 v19, v8

    move v0, v9

    goto/16 :goto_c

    :cond_f
    invoke-virtual {v10}, Ljava/lang/String;->length()I

    move-result v11

    const/4 v12, 0x1

    add-int/2addr v11, v12

    new-array v13, v11, [I

    const/4 v14, 0x0

    :goto_7
    if-ge v14, v11, :cond_10

    aput v14, v13, v14

    add-int/lit8 v14, v14, 0x1

    goto :goto_7

    :cond_10
    invoke-virtual {v10}, Ljava/lang/String;->length()I

    move-result v11

    add-int/2addr v11, v12

    new-array v14, v11, [I

    const/4 v15, 0x0

    :goto_8
    if-ge v15, v11, :cond_11

    const/16 v16, 0x0

    aput v16, v14, v15

    add-int/lit8 v15, v15, 0x1

    goto :goto_8

    :cond_11
    const/16 v16, 0x0

    invoke-virtual {v9}, Ljava/lang/String;->length()I

    move-result v11

    if-gt v12, v11, :cond_15

    move v15, v12

    :goto_9
    move-object/from16 v21, v14

    move-object v14, v13

    move-object/from16 v13, v21

    aput v15, v13, v16

    invoke-virtual {v10}, Ljava/lang/String;->length()I

    move-result v0

    if-gt v12, v0, :cond_13

    :goto_a
    move-object/from16 v18, v5

    add-int/lit8 v5, v12, -0x1

    move-object/from16 v19, v8

    invoke-virtual {v10, v5}, Ljava/lang/String;->charAt(I)C

    move-result v8

    move-object/from16 v20, v2

    add-int/lit8 v2, v15, -0x1

    invoke-virtual {v9, v2}, Ljava/lang/String;->charAt(I)C

    move-result v2

    if-ne v8, v2, :cond_12

    const/4 v2, 0x0

    goto :goto_b

    :cond_12
    const/4 v2, 0x1

    :goto_b
    aget v8, v14, v5

    add-int/2addr v8, v2

    aget v2, v14, v12

    const/16 v17, 0x1

    add-int/lit8 v2, v2, 0x1

    aget v5, v13, v5

    add-int/lit8 v5, v5, 0x1

    invoke-static {v2, v5}, Ljava/lang/Math;->min(II)I

    move-result v2

    invoke-static {v2, v8}, Ljava/lang/Math;->min(II)I

    move-result v2

    aput v2, v13, v12

    if-eq v12, v0, :cond_14

    add-int/lit8 v12, v12, 0x1

    move-object/from16 v5, v18

    move-object/from16 v8, v19

    move-object/from16 v2, v20

    goto :goto_a

    :cond_13
    move-object/from16 v20, v2

    move-object/from16 v18, v5

    move-object/from16 v19, v8

    move/from16 v17, v12

    :cond_14
    if-eq v15, v11, :cond_16

    add-int/lit8 v15, v15, 0x1

    move-object/from16 v0, p0

    move/from16 v12, v17

    move-object/from16 v5, v18

    move-object/from16 v8, v19

    move-object/from16 v2, v20

    const/16 v16, 0x0

    goto :goto_9

    :cond_15
    move-object/from16 v20, v2

    move-object/from16 v18, v5

    move-object/from16 v19, v8

    :cond_16
    invoke-virtual {v10}, Ljava/lang/String;->length()I

    move-result v0

    aget v0, v13, v0

    invoke-virtual {v10}, Ljava/lang/String;->length()I

    move-result v2

    sub-int/2addr v2, v0

    int-to-float v0, v2

    invoke-virtual {v10}, Ljava/lang/String;->length()I

    move-result v2

    int-to-float v2, v2

    div-float/2addr v0, v2

    :goto_c
    cmpl-float v2, v0, v6

    if-lez v2, :cond_17

    move v6, v0

    move-object/from16 v5, v18

    move-object/from16 v7, v19

    move-object/from16 v2, v20

    move-object/from16 v0, p0

    goto/16 :goto_4

    :cond_17
    move-object/from16 v0, p0

    move-object/from16 v5, v18

    move-object/from16 v2, v20

    goto/16 :goto_4

    :cond_18
    move-object/from16 v20, v2

    if-eqz v7, :cond_19

    return-object v7

    :cond_19
    const/16 v0, 0x80

    :try_start_1
    invoke-virtual {v1, v0}, Landroid/content/pm/PackageManager;->getInstalledApplications(I)Ljava/util/List;

    move-result-object v0

    const-string v2, "getInstalledApplications(...)"

    invoke-static {v2, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_d
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1c

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/content/pm/ApplicationInfo;

    invoke-virtual {v1, v2}, Landroid/content/pm/PackageManager;->getApplicationLabel(Landroid/content/pm/ApplicationInfo;)Ljava/lang/CharSequence;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v5

    sget-object v6, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v3, v6}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v5, v6}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v5

    invoke-static {v4, v5}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v5}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v5

    move-object/from16 v6, v20

    const/4 v7, 0x0

    invoke-static {v5, v6, v7}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v8

    if-nez v8, :cond_1b

    invoke-static {v6, v5, v7}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v5

    if-eqz v5, :cond_1a

    goto :goto_e

    :cond_1a
    move-object/from16 v20, v6

    goto :goto_d

    :cond_1b
    :goto_e
    iget-object v5, v2, Landroid/content/pm/ApplicationInfo;->packageName:Ljava/lang/String;

    invoke-virtual {v1, v5}, Landroid/content/pm/PackageManager;->getLaunchIntentForPackage(Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v5

    if-eqz v5, :cond_1a

    iget-object v0, v2, Landroid/content/pm/ApplicationInfo;->packageName:Ljava/lang/String;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    return-object v0

    :catch_1
    :cond_1c
    const/4 v0, 0x0

    return-object v0
.end method

.method public final j(I)Ljava/lang/String;
    .locals 12

    const-string v0, "Screen brightness set to "

    const-string v1, "Brightness set to "

    const-string v2, "screen_brightness_float not supported: "

    const-string v3, "package:"

    const/4 v4, 0x0

    const/16 v5, 0x64

    invoke-static {p1, v4, v5}, La/a;->m(III)I

    move-result p1

    iget-object v5, p0, LE1/e;->a:Lcom/jarvis/assistant/JarvisApp;

    invoke-static {v5}, Landroid/provider/Settings$System;->canWrite(Landroid/content/Context;)Z

    move-result v6

    const-string v7, "PhoneControlManager"

    if-nez v6, :cond_0

    const-string p1, "WRITE_SETTINGS permission is required for system brightness"

    invoke-static {v7, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    :try_start_0
    new-instance p1, Landroid/content/Intent;

    const-string v0, "android.settings.action.MANAGE_WRITE_SETTINGS"

    invoke-direct {p1, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    const/high16 v0, 0x10000000

    invoke-virtual {p1, v0}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    invoke-static {v5, p1}, LK2/l;->G0(Landroid/content/Context;Landroid/content/Intent;)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    const-string p1, "Please grant System Settings permission in Settings to allow brightness control."

    return-object p1

    :cond_0
    :try_start_1
    invoke-virtual {v5}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v3

    const-string v6, "screen_brightness_mode"

    invoke-static {v3, v6, v4}, Landroid/provider/Settings$System;->putInt(Landroid/content/ContentResolver;Ljava/lang/String;I)Z
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_2

    int-to-float v3, p1

    const/high16 v4, 0x42c80000    # 100.0f

    div-float/2addr v3, v4

    :try_start_2
    invoke-virtual {v5}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v4

    const-string v6, "screen_brightness_float"

    invoke-static {v4, v6, v3}, Landroid/provider/Settings$System;->putFloat(Landroid/content/ContentResolver;Ljava/lang/String;F)Z
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    goto :goto_0

    :catch_1
    move-exception v4

    :try_start_3
    invoke-virtual {v4}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v4

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v7, v2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    :goto_0
    int-to-double v8, p1

    const-wide/high16 v10, 0x4059000000000000L    # 100.0

    div-double/2addr v8, v10

    const/16 v2, 0xff

    int-to-double v10, v2

    mul-double/2addr v8, v10

    invoke-static {v8, v9}, La/a;->O(D)I

    move-result v4

    const/4 v6, 0x1

    invoke-static {v4, v6, v2}, La/a;->m(III)I

    move-result v2

    invoke-virtual {v5}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v4

    const-string v5, "screen_brightness"

    invoke-static {v4, v5, v2}, Landroid/provider/Settings$System;->putInt(Landroid/content/ContentResolver;Ljava/lang/String;I)Z

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, "% (float="

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v1, ", raw="

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", mode=MANUAL)"

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v7, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, " percent."

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2

    goto :goto_1

    :catch_2
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Failed to set brightness: "

    invoke-static {v1, v0, v7, p1}, Lt/a;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    const-string p1, "Failed to change brightness."

    :goto_1
    return-object p1
.end method

.method public final k(Z)Ljava/lang/String;
    .locals 3

    :try_start_0
    invoke-virtual {p0}, LE1/e;->d()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    const-string p1, "No flashlight hardware detected on this device."

    return-object p1

    :catch_0
    move-exception p1

    goto :goto_0

    :cond_0
    iget-object v1, p0, LE1/e;->d:Landroid/hardware/camera2/CameraManager;

    invoke-virtual {v1, v0, p1}, Landroid/hardware/camera2/CameraManager;->setTorchMode(Ljava/lang/String;Z)V

    iput-boolean p1, p0, LE1/e;->e:Z

    if-eqz p1, :cond_1

    const-string p1, "Flashlight turned on."

    goto :goto_1

    :cond_1
    const-string p1, "Flashlight turned off."
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :goto_0
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Error setting torch mode: "

    const-string v2, "PhoneControlManager"

    invoke-static {v1, v0, v2, p1}, Lt/a;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    const-string p1, "Unable to access the flashlight."

    :goto_1
    return-object p1
.end method

.method public final l(I)Ljava/lang/String;
    .locals 9

    const-string v0, "Volume set to "

    const/16 v1, 0x64

    const/4 v2, 0x0

    invoke-static {p1, v2, v1}, La/a;->m(III)I

    move-result p1

    iget-object v1, p0, LE1/e;->c:Landroid/media/AudioManager;

    const/4 v3, 0x3

    invoke-virtual {v1, v3}, Landroid/media/AudioManager;->getStreamMaxVolume(I)I

    move-result v4

    int-to-double v5, p1

    const-wide/high16 v7, 0x4059000000000000L    # 100.0

    div-double/2addr v5, v7

    int-to-double v7, v4

    mul-double/2addr v5, v7

    invoke-static {v5, v6}, La/a;->O(D)I

    move-result v5

    invoke-static {v5, v2, v4}, La/a;->m(III)I

    move-result v4

    const/4 v5, 0x5

    :try_start_0
    invoke-virtual {v1, v3, v4, v5}, Landroid/media/AudioManager;->setStreamVolume(III)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    if-nez p1, :cond_0

    :try_start_1
    invoke-virtual {v1, v5, v2, v2}, Landroid/media/AudioManager;->setStreamVolume(III)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    :catch_0
    :cond_0
    if-nez p1, :cond_1

    :try_start_2
    const-string p1, "Media volume muted."

    goto :goto_1

    :catch_1
    move-exception p1

    goto :goto_0

    :cond_1
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, " percent."

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    goto :goto_1

    :goto_0
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Failed to set volume: "

    const-string v2, "PhoneControlManager"

    invoke-static {v1, v0, v2, p1}, Lt/a;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    const-string p1, "Could not change volume."

    :goto_1
    return-object p1
.end method
