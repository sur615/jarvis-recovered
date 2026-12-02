.class public final LE2/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LP/p;
.implements LZ/o;
.implements LL/c;
.implements Lo0/i;


# instance fields
.field public final synthetic b:I

.field public c:Ljava/lang/Object;

.field public d:Ljava/lang/Object;


# direct methods
.method public constructor <init>(I)V
    .locals 0

    iput p1, p0, LE2/c;->b:I

    sparse-switch p1, :sswitch_data_0

    .line 27
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 28
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, LE2/c;->c:Ljava/lang/Object;

    .line 29
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, LE2/c;->d:Ljava/lang/Object;

    return-void

    .line 30
    :sswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 31
    new-instance p1, Ls/k;

    invoke-direct {p1}, Ls/k;-><init>()V

    iput-object p1, p0, LE2/c;->c:Ljava/lang/Object;

    .line 32
    new-instance p1, Ls/e;

    invoke-direct {p1}, Ls/e;-><init>()V

    iput-object p1, p0, LE2/c;->d:Ljava/lang/Object;

    return-void

    .line 33
    :sswitch_1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 34
    new-instance p1, Landroid/util/SparseIntArray;

    invoke-direct {p1}, Landroid/util/SparseIntArray;-><init>()V

    iput-object p1, p0, LE2/c;->c:Ljava/lang/Object;

    .line 35
    new-instance p1, Landroid/util/SparseIntArray;

    invoke-direct {p1}, Landroid/util/SparseIntArray;-><init>()V

    iput-object p1, p0, LE2/c;->d:Ljava/lang/Object;

    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        0x10 -> :sswitch_1
        0x13 -> :sswitch_0
    .end sparse-switch
.end method

.method public constructor <init>(II)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LE2/c;->b:I

    .line 64
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 65
    filled-new-array {p1, p2}, [I

    move-result-object p1

    iput-object p1, p0, LE2/c;->c:Ljava/lang/Object;

    const/4 p1, 0x2

    .line 66
    new-array p1, p1, [F

    fill-array-data p1, :array_0

    iput-object p1, p0, LE2/c;->d:Ljava/lang/Object;

    return-void

    nop

    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public constructor <init>(III)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LE2/c;->b:I

    .line 67
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 68
    filled-new-array {p1, p2, p3}, [I

    move-result-object p1

    iput-object p1, p0, LE2/c;->c:Ljava/lang/Object;

    const/4 p1, 0x3

    .line 69
    new-array p1, p1, [F

    fill-array-data p1, :array_0

    iput-object p1, p0, LE2/c;->d:Ljava/lang/Object;

    return-void

    nop

    :array_0
    .array-data 4
        0x0
        0x3f000000    # 0.5f
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, LE2/c;->b:I

    iput-object p2, p0, LE2/c;->d:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(IZ)V
    .locals 0

    .line 2
    iput p1, p0, LE2/c;->b:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Landroid/animation/Animator;)V
    .locals 1

    const/16 v0, 0xb

    iput v0, p0, LE2/c;->b:I

    .line 55
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 56
    iput-object v0, p0, LE2/c;->c:Ljava/lang/Object;

    .line 57
    iput-object p1, p0, LE2/c;->d:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/view/animation/Animation;)V
    .locals 1

    const/16 v0, 0xb

    iput v0, p0, LE2/c;->b:I

    .line 52
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 53
    iput-object p1, p0, LE2/c;->c:Ljava/lang/Object;

    const/4 p1, 0x0

    .line 54
    iput-object p1, p0, LE2/c;->d:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/widget/EditText;)V
    .locals 5

    const/16 v0, 0x9

    iput v0, p0, LE2/c;->b:I

    const/4 v0, 0x0

    .line 70
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 71
    iput-object p1, p0, LE2/c;->c:Ljava/lang/Object;

    .line 72
    new-instance v1, Lb0/i;

    invoke-direct {v1, p1}, Lb0/i;-><init>(Landroid/widget/EditText;)V

    iput-object v1, p0, LE2/c;->d:Ljava/lang/Object;

    .line 73
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 74
    sget-object v1, Lb0/a;->b:Lb0/a;

    if-nez v1, :cond_1

    .line 75
    sget-object v1, Lb0/a;->a:Ljava/lang/Object;

    monitor-enter v1

    .line 76
    :try_start_0
    sget-object v2, Lb0/a;->b:Lb0/a;

    if-nez v2, :cond_0

    .line 77
    new-instance v2, Lb0/a;

    .line 78
    invoke-direct {v2}, Landroid/text/Editable$Factory;-><init>()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 79
    :try_start_1
    const-string v3, "android.text.DynamicLayout$ChangeWatcher"

    .line 80
    const-class v4, Lb0/a;

    invoke-virtual {v4}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v4

    invoke-static {v3, v0, v4}, Ljava/lang/Class;->forName(Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;

    move-result-object v0

    sput-object v0, Lb0/a;->c:Ljava/lang/Class;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 81
    :catchall_0
    :try_start_2
    sput-object v2, Lb0/a;->b:Lb0/a;

    goto :goto_0

    :catchall_1
    move-exception p1

    goto :goto_1

    .line 82
    :cond_0
    :goto_0
    monitor-exit v1

    goto :goto_2

    :goto_1
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    throw p1

    .line 83
    :cond_1
    :goto_2
    sget-object v0, Lb0/a;->b:Lb0/a;

    .line 84
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setEditableFactory(Landroid/text/Editable$Factory;)V

    return-void
.end method

.method public constructor <init>(Lcom/jarvis/assistant/JarvisApp;)V
    .locals 6

    const/4 v0, 0x2

    iput v0, p0, LE2/c;->b:I

    const-string v0, "YouTubePreferences"

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    const-string v1, "jarvis_youtube_prefs"

    const/4 v2, 0x0

    invoke-virtual {p1, v1, v2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v1

    iput-object v1, p0, LE2/c;->c:Ljava/lang/Object;

    const/4 v1, 0x0

    .line 7
    :try_start_0
    new-instance v2, LF/d;

    invoke-direct {v2, p1}, LF/d;-><init>(Landroid/content/Context;)V

    .line 8
    invoke-virtual {v2}, LF/d;->f()V

    .line 9
    invoke-virtual {v2}, LF/d;->b()LZ/p;

    move-result-object v2

    .line 10
    const-string v3, "jarvis_youtube_secure_prefs"

    .line 11
    invoke-static {p1, v3, v2}, Ln0/b;->a(Landroid/content/Context;Ljava/lang/String;LZ/p;)Ln0/b;

    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    .line 12
    const-string v2, "Encrypted YouTube API-key storage could not be initialized"

    invoke-static {v0, v2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    move-object p1, v1

    .line 13
    :goto_0
    iput-object p1, p0, LE2/c;->d:Ljava/lang/Object;

    .line 14
    iget-object v2, p0, LE2/c;->c:Ljava/lang/Object;

    check-cast v2, Landroid/content/SharedPreferences;

    const-string v3, "key_youtube_api_key"

    invoke-interface {v2, v3, v1}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_0

    invoke-static {v4}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    goto :goto_1

    :cond_0
    move-object v4, v1

    :goto_1
    if-nez v4, :cond_1

    const-string v4, ""

    .line 15
    :cond_1
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v5

    if-nez v5, :cond_2

    goto :goto_4

    :cond_2
    if-nez p1, :cond_3

    .line 16
    invoke-interface {v2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    invoke-interface {p1, v3}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->commit()Z

    goto :goto_4

    .line 17
    :cond_3
    :try_start_1
    invoke-virtual {p1, v3, v1}, Ln0/b;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_4

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v5

    if-nez v5, :cond_5

    goto :goto_2

    :catch_1
    move-exception p1

    goto :goto_3

    .line 18
    :cond_4
    :goto_2
    invoke-virtual {p1}, Ln0/b;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v5

    check-cast v5, Ln0/a;

    invoke-virtual {v5, v3, v4}, Ln0/a;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    invoke-interface {v5}, Landroid/content/SharedPreferences$Editor;->commit()Z

    move-result v4

    if-eqz v4, :cond_7

    .line 19
    :cond_5
    invoke-virtual {p1, v3, v1}, Ln0/b;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_8

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p1

    if-nez p1, :cond_6

    goto :goto_4

    .line 20
    :cond_6
    invoke-interface {v2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    invoke-interface {p1, v3}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->commit()Z

    goto :goto_4

    .line 21
    :cond_7
    const-string p1, "Check failed."

    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-direct {v1, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 22
    :goto_3
    const-string v1, "Legacy YouTube API-key migration failed"

    invoke-static {v0, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_8
    :goto_4
    return-void
.end method

.method public constructor <init>(Ld0/I;)V
    .locals 1

    const/16 v0, 0xc

    iput v0, p0, LE2/c;->b:I

    .line 43
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 44
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    iput-object v0, p0, LE2/c;->c:Ljava/lang/Object;

    .line 45
    iput-object p1, p0, LE2/c;->d:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lh1/n;)V
    .locals 2

    const/16 v0, 0xe

    iput v0, p0, LE2/c;->b:I

    .line 36
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 37
    new-instance v0, Ljava/util/HashMap;

    .line 38
    iget-object v1, p1, Lh1/n;->a:Ljava/util/HashMap;

    .line 39
    invoke-direct {v0, v1}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    iput-object v0, p0, LE2/c;->c:Ljava/lang/Object;

    .line 40
    new-instance v0, Ljava/util/HashMap;

    .line 41
    iget-object p1, p1, Lh1/n;->b:Ljava/util/HashMap;

    .line 42
    invoke-direct {v0, p1}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    iput-object v0, p0, LE2/c;->d:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 3
    iput p2, p0, LE2/c;->b:I

    iput-object p1, p0, LE2/c;->c:Ljava/lang/Object;

    iput-object p3, p0, LE2/c;->d:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;IZ)V
    .locals 0

    .line 4
    iput p3, p0, LE2/c;->b:I

    iput-object p1, p0, LE2/c;->d:Ljava/lang/Object;

    iput-object p2, p0, LE2/c;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    const/16 v0, 0x14

    iput v0, p0, LE2/c;->b:I

    const-string v0, "query"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 v0, 0x0

    .line 26
    invoke-direct {p0, p1, v0}, LE2/c;-><init>(Ljava/lang/String;[Ljava/lang/Object;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;[Ljava/lang/Object;)V
    .locals 1

    const/16 v0, 0x14

    iput v0, p0, LE2/c;->b:I

    const-string v0, "query"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    .line 23
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 24
    iput-object p1, p0, LE2/c;->c:Ljava/lang/Object;

    .line 25
    iput-object p2, p0, LE2/c;->d:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ljava/util/ArrayList;Ljava/util/ArrayList;)V
    .locals 4

    const/4 v0, 0x1

    iput v0, p0, LE2/c;->b:I

    .line 58
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 59
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v0

    .line 60
    new-array v1, v0, [I

    iput-object v1, p0, LE2/c;->c:Ljava/lang/Object;

    .line 61
    new-array v1, v0, [F

    iput-object v1, p0, LE2/c;->d:Ljava/lang/Object;

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_0

    .line 62
    iget-object v2, p0, LE2/c;->c:Ljava/lang/Object;

    check-cast v2, [I

    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    aput v3, v2, v1

    .line 63
    iget-object v2, p0, LE2/c;->d:Ljava/lang/Object;

    check-cast v2, [F

    invoke-virtual {p2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Float;

    invoke-virtual {v3}, Ljava/lang/Float;->floatValue()F

    move-result v3

    aput v3, v2, v1

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public constructor <init>(Ll0/T;)V
    .locals 1

    const/16 v0, 0x12

    iput v0, p0, LE2/c;->b:I

    .line 46
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 47
    iput-object p1, p0, LE2/c;->c:Ljava/lang/Object;

    .line 48
    new-instance p1, Ll0/u0;

    .line 49
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 50
    iput v0, p1, Ll0/u0;->a:I

    .line 51
    iput-object p1, p0, LE2/c;->d:Ljava/lang/Object;

    return-void
.end method

.method public static d(Ljava/lang/Class;)Ljava/lang/String;
    .locals 2

    invoke-virtual {p0}, Ljava/lang/Class;->getModifiers()I

    move-result v0

    invoke-static {v0}, Ljava/lang/reflect/Modifier;->isInterface(I)Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p0

    const-string v0, "Interfaces can\'t be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Interface name: "

    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_0
    invoke-static {v0}, Ljava/lang/reflect/Modifier;->isAbstract(I)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p0

    const-string v0, "Abstract classes can\'t be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Class name: "

    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_1
    const/4 p0, 0x0

    return-object p0
.end method

.method public static y(II)I
    .locals 5

    const/4 v0, 0x0

    move v1, v0

    move v2, v1

    move v3, v2

    :goto_0
    const/4 v4, 0x1

    if-ge v1, p0, :cond_2

    add-int/lit8 v2, v2, 0x1

    if-ne v2, p1, :cond_0

    add-int/lit8 v3, v3, 0x1

    move v2, v0

    goto :goto_1

    :cond_0
    if-le v2, p1, :cond_1

    add-int/lit8 v3, v3, 0x1

    move v2, v4

    :cond_1
    :goto_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_2
    add-int/2addr v2, v4

    if-le v2, p1, :cond_3

    add-int/lit8 v3, v3, 0x1

    :cond_3
    return v3
.end method


# virtual methods
.method public A()V
    .locals 1

    iget-object v0, p0, LE2/c;->c:Ljava/lang/Object;

    check-cast v0, Landroid/util/SparseIntArray;

    invoke-virtual {v0}, Landroid/util/SparseIntArray;->clear()V

    return-void
.end method

.method public B(Landroid/view/View;)Z
    .locals 4

    iget-object v0, p0, LE2/c;->c:Ljava/lang/Object;

    check-cast v0, Ll0/T;

    invoke-virtual {v0}, Ll0/T;->d()I

    move-result v1

    invoke-virtual {v0}, Ll0/T;->c()I

    move-result v2

    invoke-virtual {v0, p1}, Ll0/T;->b(Landroid/view/View;)I

    move-result v3

    invoke-virtual {v0, p1}, Ll0/T;->a(Landroid/view/View;)I

    move-result p1

    iget-object v0, p0, LE2/c;->d:Ljava/lang/Object;

    check-cast v0, Ll0/u0;

    iput v1, v0, Ll0/u0;->b:I

    iput v2, v0, Ll0/u0;->c:I

    iput v3, v0, Ll0/u0;->d:I

    iput p1, v0, Ll0/u0;->e:I

    const/16 p1, 0x6003

    iput p1, v0, Ll0/u0;->a:I

    invoke-virtual {v0}, Ll0/u0;->a()Z

    move-result p1

    return p1
.end method

.method public C(II)V
    .locals 3

    iget-object v0, p0, LE2/c;->c:Ljava/lang/Object;

    check-cast v0, [I

    if-eqz v0, :cond_3

    array-length v0, v0

    if-lt p1, v0, :cond_0

    goto :goto_2

    :cond_0
    add-int v0, p1, p2

    invoke-virtual {p0, v0}, LE2/c;->v(I)V

    iget-object v1, p0, LE2/c;->c:Ljava/lang/Object;

    check-cast v1, [I

    array-length v2, v1

    sub-int/2addr v2, p1

    sub-int/2addr v2, p2

    invoke-static {v1, p1, v1, v0, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget-object v1, p0, LE2/c;->c:Ljava/lang/Object;

    check-cast v1, [I

    const/4 v2, -0x1

    invoke-static {v1, p1, v0, v2}, Ljava/util/Arrays;->fill([IIII)V

    iget-object v0, p0, LE2/c;->d:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    if-nez v0, :cond_1

    goto :goto_2

    :cond_1
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    :goto_0
    if-ltz v0, :cond_3

    iget-object v1, p0, LE2/c;->d:Ljava/lang/Object;

    check-cast v1, Ljava/util/ArrayList;

    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ll0/r0;

    iget v2, v1, Ll0/r0;->b:I

    if-ge v2, p1, :cond_2

    goto :goto_1

    :cond_2
    add-int/2addr v2, p2

    iput v2, v1, Ll0/r0;->b:I

    :goto_1
    add-int/lit8 v0, v0, -0x1

    goto :goto_0

    :cond_3
    :goto_2
    return-void
.end method

.method public D(II)V
    .locals 5

    iget-object v0, p0, LE2/c;->c:Ljava/lang/Object;

    check-cast v0, [I

    if-eqz v0, :cond_4

    array-length v0, v0

    if-lt p1, v0, :cond_0

    goto :goto_2

    :cond_0
    add-int v0, p1, p2

    invoke-virtual {p0, v0}, LE2/c;->v(I)V

    iget-object v1, p0, LE2/c;->c:Ljava/lang/Object;

    check-cast v1, [I

    array-length v2, v1

    sub-int/2addr v2, p1

    sub-int/2addr v2, p2

    invoke-static {v1, v0, v1, p1, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget-object v1, p0, LE2/c;->c:Ljava/lang/Object;

    check-cast v1, [I

    array-length v2, v1

    sub-int/2addr v2, p2

    array-length v3, v1

    const/4 v4, -0x1

    invoke-static {v1, v2, v3, v4}, Ljava/util/Arrays;->fill([IIII)V

    iget-object v1, p0, LE2/c;->d:Ljava/lang/Object;

    check-cast v1, Ljava/util/ArrayList;

    if-nez v1, :cond_1

    goto :goto_2

    :cond_1
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    add-int/lit8 v1, v1, -0x1

    :goto_0
    if-ltz v1, :cond_4

    iget-object v2, p0, LE2/c;->d:Ljava/lang/Object;

    check-cast v2, Ljava/util/ArrayList;

    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ll0/r0;

    iget v3, v2, Ll0/r0;->b:I

    if-ge v3, p1, :cond_2

    goto :goto_1

    :cond_2
    if-ge v3, v0, :cond_3

    iget-object v2, p0, LE2/c;->d:Ljava/lang/Object;

    check-cast v2, Ljava/util/ArrayList;

    invoke-interface {v2, v1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    goto :goto_1

    :cond_3
    sub-int/2addr v3, p2

    iput v3, v2, Ll0/r0;->b:I

    :goto_1
    add-int/lit8 v1, v1, -0x1

    goto :goto_0

    :cond_4
    :goto_2
    return-void
.end method

.method public E(Ll/a;)V
    .locals 3

    iget-object v0, p0, LE2/c;->c:Ljava/lang/Object;

    check-cast v0, LB/j;

    invoke-virtual {v0, p1}, LB/j;->n(Ll/a;)Ll/e;

    move-result-object p1

    iget-object v0, v0, LB/j;->b:Ljava/lang/Object;

    check-cast v0, Landroid/view/ActionMode$Callback;

    invoke-interface {v0, p1}, Landroid/view/ActionMode$Callback;->onDestroyActionMode(Landroid/view/ActionMode;)V

    iget-object p1, p0, LE2/c;->d:Ljava/lang/Object;

    check-cast p1, Lh/B;

    iget-object v0, p1, Lh/B;->x:Landroid/widget/PopupWindow;

    if-eqz v0, :cond_0

    iget-object v0, p1, Lh/B;->m:Landroid/view/Window;

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    iget-object v1, p1, Lh/B;->y:Lh/q;

    invoke-virtual {v0, v1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    :cond_0
    iget-object v0, p1, Lh/B;->w:Landroidx/appcompat/widget/ActionBarContextView;

    if-eqz v0, :cond_2

    iget-object v0, p1, Lh/B;->z:LP/Y;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, LP/Y;->b()V

    :cond_1
    iget-object v0, p1, Lh/B;->w:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-static {v0}, LP/P;->a(Landroid/view/View;)LP/Y;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, LP/Y;->a(F)V

    iput-object v0, p1, Lh/B;->z:LP/Y;

    new-instance v1, Lh/s;

    const/4 v2, 0x2

    invoke-direct {v1, v2, p0}, Lh/s;-><init>(ILjava/lang/Object;)V

    invoke-virtual {v0, v1}, LP/Y;->d(LP/Z;)V

    :cond_2
    const/4 v0, 0x0

    iput-object v0, p1, Lh/B;->v:Ll/a;

    iget-object v0, p1, Lh/B;->B:Landroid/view/ViewGroup;

    sget-object v1, LP/P;->a:Ljava/util/WeakHashMap;

    invoke-static {v0}, LP/C;->c(Landroid/view/View;)V

    invoke-virtual {p1}, Lh/B;->H()V

    return-void
.end method

.method public F(Ll/a;Lm/m;)Z
    .locals 4

    iget-object v0, p0, LE2/c;->d:Ljava/lang/Object;

    check-cast v0, Lh/B;

    iget-object v0, v0, Lh/B;->B:Landroid/view/ViewGroup;

    sget-object v1, LP/P;->a:Ljava/util/WeakHashMap;

    invoke-static {v0}, LP/C;->c(Landroid/view/View;)V

    iget-object v0, p0, LE2/c;->c:Ljava/lang/Object;

    check-cast v0, LB/j;

    invoke-virtual {v0, p1}, LB/j;->n(Ll/a;)Ll/e;

    move-result-object p1

    iget-object v1, v0, LB/j;->c:Ljava/lang/Object;

    check-cast v1, Ls/k;

    const/4 v2, 0x0

    invoke-virtual {v1, p2, v2}, Ls/k;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/view/Menu;

    if-nez v2, :cond_0

    new-instance v2, Lm/B;

    iget-object v3, v0, LB/j;->e:Ljava/lang/Object;

    check-cast v3, Landroid/content/Context;

    invoke-direct {v2, v3, p2}, Lm/B;-><init>(Landroid/content/Context;Lm/m;)V

    invoke-virtual {v1, p2, v2}, Ls/k;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    iget-object p2, v0, LB/j;->b:Ljava/lang/Object;

    check-cast p2, Landroid/view/ActionMode$Callback;

    invoke-interface {p2, p1, v2}, Landroid/view/ActionMode$Callback;->onPrepareActionMode(Landroid/view/ActionMode;Landroid/view/Menu;)Z

    move-result p1

    return p1
.end method

.method public G(LG2/j;LC2/w;)V
    .locals 20

    move-object/from16 v1, p0

    move-object/from16 v2, p2

    iget-object v3, v2, LC2/w;->n:LG2/e;

    const/4 v5, 0x1

    :try_start_0
    iget-object v0, v1, LE2/c;->d:Ljava/lang/Object;

    check-cast v0, LP2/f;

    invoke-virtual {v0, v2, v3}, LP2/f;->a(LC2/w;LG2/e;)V

    invoke-virtual {v3}, LG2/e;->b()LG2/l;

    move-result-object v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1

    iget-object v3, v2, LC2/w;->g:LC2/n;

    invoke-virtual {v3}, LC2/n;->size()I

    move-result v6

    const/4 v7, 0x0

    move v8, v7

    move v10, v8

    move v12, v10

    move v14, v12

    move/from16 v18, v14

    const/16 v16, 0x0

    const/16 v17, 0x0

    :goto_0
    if-ge v8, v6, :cond_14

    invoke-virtual {v3, v8}, LC2/n;->g(I)Ljava/lang/String;

    move-result-object v9

    const-string v11, "Sec-WebSocket-Extensions"

    invoke-static {v9, v11}, Ls2/r;->z0(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v9

    if-nez v9, :cond_1

    :cond_0
    move-object/from16 v19, v3

    goto/16 :goto_8

    :cond_1
    invoke-virtual {v3, v8}, LC2/n;->i(I)Ljava/lang/String;

    move-result-object v9

    move v11, v7

    :goto_1
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    move-result v13

    if-ge v11, v13, :cond_0

    const/16 v13, 0x2c

    const/4 v15, 0x4

    invoke-static {v9, v13, v11, v7, v15}, LD2/c;->g(Ljava/lang/String;CIII)I

    move-result v13

    const/16 v15, 0x3b

    invoke-static {v9, v15, v11, v13}, LD2/c;->f(Ljava/lang/String;CII)I

    move-result v4

    invoke-static {v9, v11, v4}, LD2/c;->z(Ljava/lang/String;II)Ljava/lang/String;

    move-result-object v11

    add-int/2addr v4, v5

    const-string v5, "permessage-deflate"

    invoke-virtual {v11, v5}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_13

    if-eqz v10, :cond_2

    const/16 v18, 0x1

    :cond_2
    move v11, v4

    :goto_2
    if-ge v11, v13, :cond_12

    invoke-static {v9, v15, v11, v13}, LD2/c;->f(Ljava/lang/String;CII)I

    move-result v4

    const/16 v5, 0x3d

    invoke-static {v9, v5, v11, v4}, LD2/c;->f(Ljava/lang/String;CII)I

    move-result v5

    invoke-static {v9, v11, v5}, LD2/c;->z(Ljava/lang/String;II)Ljava/lang/String;

    move-result-object v10

    if-ge v5, v4, :cond_4

    add-int/lit8 v5, v5, 0x1

    invoke-static {v9, v5, v4}, LD2/c;->z(Ljava/lang/String;II)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v11

    const-string v15, "\""

    move-object/from16 v19, v3

    const/4 v3, 0x2

    if-lt v11, v3, :cond_3

    invoke-static {v5, v15, v7}, Ls2/r;->D0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v3

    if-eqz v3, :cond_3

    invoke-static {v5, v15}, Ls2/j;->J0(Ljava/lang/CharSequence;Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_3

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v3

    const/4 v11, 0x1

    sub-int/2addr v3, v11

    invoke-virtual {v5, v11, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v3

    const-string v5, "substring(...)"

    invoke-static {v5, v3}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_3

    :cond_3
    move-object v3, v5

    goto :goto_3

    :cond_4
    move-object/from16 v19, v3

    const/4 v3, 0x0

    :goto_3
    add-int/lit8 v11, v4, 0x1

    const-string v4, "client_max_window_bits"

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_9

    if-eqz v16, :cond_5

    const/16 v18, 0x1

    :cond_5
    if-eqz v3, :cond_6

    invoke-static {v3}, Ls2/q;->x0(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v3

    move-object/from16 v16, v3

    goto :goto_4

    :cond_6
    const/16 v16, 0x0

    :goto_4
    if-nez v16, :cond_8

    :cond_7
    :goto_5
    move-object/from16 v3, v19

    const/16 v15, 0x3b

    const/16 v18, 0x1

    goto :goto_2

    :cond_8
    move-object/from16 v3, v19

    :goto_6
    const/16 v15, 0x3b

    goto :goto_2

    :cond_9
    const-string v4, "client_no_context_takeover"

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_c

    if-eqz v12, :cond_a

    const/16 v18, 0x1

    :cond_a
    if-eqz v3, :cond_b

    const/16 v18, 0x1

    :cond_b
    move-object/from16 v3, v19

    const/4 v12, 0x1

    goto :goto_6

    :cond_c
    const-string v4, "server_max_window_bits"

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_f

    if-eqz v17, :cond_d

    const/16 v18, 0x1

    :cond_d
    if-eqz v3, :cond_e

    invoke-static {v3}, Ls2/q;->x0(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v3

    move-object/from16 v17, v3

    goto :goto_7

    :cond_e
    const/16 v17, 0x0

    :goto_7
    if-nez v17, :cond_8

    goto :goto_5

    :cond_f
    const-string v4, "server_no_context_takeover"

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_7

    if-eqz v14, :cond_10

    const/16 v18, 0x1

    :cond_10
    if-eqz v3, :cond_11

    const/16 v18, 0x1

    :cond_11
    move-object/from16 v3, v19

    const/4 v14, 0x1

    goto :goto_6

    :cond_12
    const/4 v5, 0x1

    const/4 v10, 0x1

    goto/16 :goto_1

    :cond_13
    move v11, v4

    const/4 v5, 0x1

    const/16 v18, 0x1

    goto/16 :goto_1

    :goto_8
    add-int/lit8 v8, v8, 0x1

    move-object/from16 v3, v19

    const/4 v5, 0x1

    goto/16 :goto_0

    :cond_14
    new-instance v3, LP2/g;

    move-object v9, v3

    move-object/from16 v11, v16

    move-object/from16 v13, v17

    move/from16 v15, v18

    invoke-direct/range {v9 .. v15}, LP2/g;-><init>(ZLjava/lang/Integer;ZLjava/lang/Integer;ZZ)V

    iget-object v4, v1, LE2/c;->d:Ljava/lang/Object;

    check-cast v4, LP2/f;

    iput-object v3, v4, LP2/f;->d:LP2/g;

    if-eqz v18, :cond_15

    goto :goto_9

    :cond_15
    if-eqz v16, :cond_16

    goto :goto_9

    :cond_16
    if-eqz v17, :cond_17

    new-instance v3, Lp2/c;

    const/16 v4, 0x8

    const/16 v5, 0xf

    const/4 v6, 0x1

    invoke-direct {v3, v4, v5, v6}, Lp2/a;-><init>(III)V

    invoke-virtual/range {v17 .. v17}, Ljava/lang/Integer;->intValue()I

    move-result v4

    invoke-virtual {v3, v4}, Lp2/c;->f(I)Z

    move-result v3

    if-nez v3, :cond_17

    :goto_9
    iget-object v3, v1, LE2/c;->d:Ljava/lang/Object;

    check-cast v3, LP2/f;

    monitor-enter v3

    :try_start_1
    iget-object v4, v3, LP2/f;->o:Ljava/util/ArrayDeque;

    invoke-virtual {v4}, Ljava/util/ArrayDeque;->clear()V

    const-string v4, "unexpected Sec-WebSocket-Extensions in response header"

    const/16 v5, 0x3f2

    invoke-virtual {v3, v5, v4}, LP2/f;->b(ILjava/lang/String;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit v3

    goto :goto_a

    :catchall_0
    move-exception v0

    monitor-exit v3

    throw v0

    :cond_17
    :goto_a
    :try_start_2
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    sget-object v4, LD2/c;->g:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, " WebSocket "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v4, v1, LE2/c;->c:Ljava/lang/Object;

    check-cast v4, LI1/g;

    iget-object v4, v4, LI1/g;->c:Ljava/lang/Object;

    check-cast v4, LC2/p;

    invoke-virtual {v4}, LC2/p;->f()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    iget-object v4, v1, LE2/c;->d:Ljava/lang/Object;

    check-cast v4, LP2/f;

    invoke-virtual {v4, v3, v0}, LP2/f;->d(Ljava/lang/String;LG2/l;)V

    iget-object v0, v1, LE2/c;->d:Ljava/lang/Object;

    check-cast v0, LP2/f;

    iget-object v3, v0, LP2/f;->a:LB/a;

    invoke-virtual {v3, v0, v2}, LB/a;->t(LC2/A;LC2/w;)V

    iget-object v0, v1, LE2/c;->d:Ljava/lang/Object;

    check-cast v0, LP2/f;

    invoke-virtual {v0}, LP2/f;->e()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    goto :goto_b

    :catch_0
    move-exception v0

    iget-object v2, v1, LE2/c;->d:Ljava/lang/Object;

    check-cast v2, LP2/f;

    const/4 v3, 0x0

    invoke-virtual {v2, v0, v3}, LP2/f;->c(Ljava/lang/Exception;LC2/w;)V

    :goto_b
    return-void

    :catch_1
    move-exception v0

    iget-object v4, v1, LE2/c;->d:Ljava/lang/Object;

    check-cast v4, LP2/f;

    invoke-virtual {v4, v0, v2}, LP2/f;->c(Ljava/lang/Exception;LC2/w;)V

    invoke-static/range {p2 .. p2}, LD2/c;->c(Ljava/io/Closeable;)V

    if-eqz v3, :cond_18

    const/4 v2, 0x0

    const/4 v4, 0x1

    invoke-virtual {v3, v4, v4, v2}, LG2/e;->a(ZZLjava/io/IOException;)Ljava/io/IOException;

    :cond_18
    return-void
.end method

.method public H(LM/f;)V
    .locals 4

    iget v0, p1, LM/f;->b:I

    iget-object v1, p0, LE2/c;->d:Ljava/lang/Object;

    check-cast v1, Landroid/os/Handler;

    iget-object v2, p0, LE2/c;->c:Ljava/lang/Object;

    check-cast v2, LB/a;

    if-nez v0, :cond_0

    new-instance v0, LD/c;

    iget-object p1, p1, LM/f;->a:Landroid/graphics/Typeface;

    const/4 v3, 0x3

    invoke-direct {v0, v2, v3, p1}, LD/c;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    invoke-virtual {v1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    goto :goto_0

    :cond_0
    new-instance p1, LM/a;

    const/4 v3, 0x0

    invoke-direct {p1, v0, v3, v2}, LM/a;-><init>(IILjava/lang/Object;)V

    invoke-virtual {v1, p1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :goto_0
    return-void
.end method

.method public I(Landroid/content/Context;Landroid/content/res/XmlResourceParser;)V
    .locals 11

    new-instance v0, Lz/n;

    invoke-direct {v0}, Lz/n;-><init>()V

    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeCount()I

    move-result v1

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    if-ge v3, v1, :cond_11

    invoke-interface {p2, v3}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeName(I)Ljava/lang/String;

    move-result-object v4

    invoke-interface {p2, v3}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(I)Ljava/lang/String;

    move-result-object v5

    if-eqz v4, :cond_10

    if-nez v5, :cond_0

    goto/16 :goto_c

    :cond_0
    const-string v6, "id"

    invoke-virtual {v6, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_10

    const-string v1, "/"

    invoke-virtual {v5, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v1

    const/4 v3, 0x1

    const/4 v4, -0x1

    if-eqz v1, :cond_1

    const/16 v1, 0x2f

    invoke-virtual {v5, v1}, Ljava/lang/String;->indexOf(I)I

    move-result v1

    add-int/2addr v1, v3

    invoke-virtual {v5, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v7

    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v7, v1, v6, v8}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v1

    goto :goto_1

    :cond_1
    move v1, v4

    :goto_1
    if-ne v1, v4, :cond_3

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v6

    if-le v6, v3, :cond_2

    invoke-virtual {v5, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v1

    goto :goto_2

    :cond_2
    const-string v5, "ConstraintLayoutStates"

    const-string v6, "error in parsing id"

    invoke-static {v5, v6}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    :cond_3
    :goto_2
    :try_start_0
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getEventType()I

    move-result v5

    const/4 v6, 0x0

    move-object v7, v6

    :goto_3
    if-eq v5, v3, :cond_f

    if-eqz v5, :cond_e

    const/4 v8, 0x3

    const/4 v9, 0x2

    if-eq v5, v9, :cond_7

    if-eq v5, v8, :cond_4

    goto/16 :goto_8

    :cond_4
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    move-result-object v5

    sget-object v10, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v5, v10}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/String;->hashCode()I

    move-result v10

    sparse-switch v10, :sswitch_data_0

    goto :goto_4

    :sswitch_0
    const-string v10, "constraintset"

    invoke-virtual {v5, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_5

    move v5, v2

    goto :goto_5

    :catch_0
    move-exception p1

    goto/16 :goto_9

    :catch_1
    move-exception p1

    goto/16 :goto_a

    :sswitch_1
    const-string v10, "constraintoverride"

    invoke-virtual {v5, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_5

    move v5, v9

    goto :goto_5

    :sswitch_2
    const-string v10, "constraint"

    invoke-virtual {v5, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_5

    move v5, v3

    goto :goto_5

    :sswitch_3
    const-string v10, "guideline"

    invoke-virtual {v5, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_5

    move v5, v8

    goto :goto_5

    :cond_5
    :goto_4
    move v5, v4

    :goto_5
    if-eqz v5, :cond_f

    if-eq v5, v3, :cond_6

    if-eq v5, v9, :cond_6

    if-eq v5, v8, :cond_6

    goto/16 :goto_8

    :cond_6
    iget-object v5, v0, Lz/n;->c:Ljava/util/HashMap;

    iget v8, v7, Lz/i;->a:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v5, v8, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object v7, v6

    goto/16 :goto_8

    :cond_7
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/String;->hashCode()I

    move-result v10

    sparse-switch v10, :sswitch_data_1

    goto/16 :goto_6

    :sswitch_4
    const-string v8, "Constraint"

    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_8

    move v8, v2

    goto/16 :goto_7

    :sswitch_5
    const-string v8, "CustomAttribute"

    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_8

    const/16 v8, 0x8

    goto :goto_7

    :sswitch_6
    const-string v9, "Barrier"

    invoke-virtual {v5, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_8

    goto :goto_7

    :sswitch_7
    const-string v8, "CustomMethod"

    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_8

    const/16 v8, 0x9

    goto :goto_7

    :sswitch_8
    const-string v8, "Guideline"

    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_8

    move v8, v9

    goto :goto_7

    :sswitch_9
    const-string v8, "Transform"

    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_8

    const/4 v8, 0x5

    goto :goto_7

    :sswitch_a
    const-string v8, "PropertySet"

    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_8

    const/4 v8, 0x4

    goto :goto_7

    :sswitch_b
    const-string v8, "ConstraintOverride"

    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_8

    move v8, v3

    goto :goto_7

    :sswitch_c
    const-string v8, "Motion"

    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_8

    const/4 v8, 0x7

    goto :goto_7

    :sswitch_d
    const-string v8, "Layout"

    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5
    :try_end_0
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    if-eqz v5, :cond_8

    const/4 v8, 0x6

    goto :goto_7

    :cond_8
    :goto_6
    move v8, v4

    :goto_7
    const-string v5, "XML parser error must be within a Constraint "

    packed-switch v8, :pswitch_data_0

    goto/16 :goto_8

    :pswitch_0
    if-eqz v7, :cond_9

    :try_start_1
    iget-object v5, v7, Lz/i;->f:Ljava/util/HashMap;

    invoke-static {p1, p2, v5}, Lz/b;->a(Landroid/content/Context;Landroid/content/res/XmlResourceParser;Ljava/util/HashMap;)V

    goto/16 :goto_8

    :cond_9
    new-instance p1, Ljava/lang/RuntimeException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getLineNumber()I

    move-result p2

    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_1
    if-eqz v7, :cond_a

    iget-object v5, v7, Lz/i;->c:Lz/k;

    invoke-static {p2}, Landroid/util/Xml;->asAttributeSet(Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/AttributeSet;

    move-result-object v8

    invoke-virtual {v5, p1, v8}, Lz/k;->a(Landroid/content/Context;Landroid/util/AttributeSet;)V

    goto/16 :goto_8

    :cond_a
    new-instance p1, Ljava/lang/RuntimeException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getLineNumber()I

    move-result p2

    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_2
    if-eqz v7, :cond_b

    iget-object v5, v7, Lz/i;->d:Lz/j;

    invoke-static {p2}, Landroid/util/Xml;->asAttributeSet(Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/AttributeSet;

    move-result-object v8

    invoke-virtual {v5, p1, v8}, Lz/j;->a(Landroid/content/Context;Landroid/util/AttributeSet;)V

    goto/16 :goto_8

    :cond_b
    new-instance p1, Ljava/lang/RuntimeException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getLineNumber()I

    move-result p2

    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_3
    if-eqz v7, :cond_c

    iget-object v5, v7, Lz/i;->e:Lz/m;

    invoke-static {p2}, Landroid/util/Xml;->asAttributeSet(Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/AttributeSet;

    move-result-object v8

    invoke-virtual {v5, p1, v8}, Lz/m;->a(Landroid/content/Context;Landroid/util/AttributeSet;)V

    goto :goto_8

    :cond_c
    new-instance p1, Ljava/lang/RuntimeException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getLineNumber()I

    move-result p2

    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_4
    if-eqz v7, :cond_d

    iget-object v5, v7, Lz/i;->b:Lz/l;

    invoke-static {p2}, Landroid/util/Xml;->asAttributeSet(Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/AttributeSet;

    move-result-object v8

    invoke-virtual {v5, p1, v8}, Lz/l;->a(Landroid/content/Context;Landroid/util/AttributeSet;)V

    goto :goto_8

    :cond_d
    new-instance p1, Ljava/lang/RuntimeException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getLineNumber()I

    move-result p2

    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_5
    invoke-static {p2}, Landroid/util/Xml;->asAttributeSet(Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/AttributeSet;

    move-result-object v5

    invoke-static {p1, v5, v2}, Lz/n;->d(Landroid/content/Context;Landroid/util/AttributeSet;Z)Lz/i;

    move-result-object v7

    iget-object v5, v7, Lz/i;->d:Lz/j;

    iput v3, v5, Lz/j;->h0:I

    goto :goto_8

    :pswitch_6
    invoke-static {p2}, Landroid/util/Xml;->asAttributeSet(Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/AttributeSet;

    move-result-object v5

    invoke-static {p1, v5, v2}, Lz/n;->d(Landroid/content/Context;Landroid/util/AttributeSet;Z)Lz/i;

    move-result-object v7

    iget-object v5, v7, Lz/i;->d:Lz/j;

    iput-boolean v3, v5, Lz/j;->a:Z

    goto :goto_8

    :pswitch_7
    invoke-static {p2}, Landroid/util/Xml;->asAttributeSet(Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/AttributeSet;

    move-result-object v5

    invoke-static {p1, v5, v3}, Lz/n;->d(Landroid/content/Context;Landroid/util/AttributeSet;Z)Lz/i;

    move-result-object v7

    goto :goto_8

    :pswitch_8
    invoke-static {p2}, Landroid/util/Xml;->asAttributeSet(Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/AttributeSet;

    move-result-object v5

    invoke-static {p1, v5, v2}, Lz/n;->d(Landroid/content/Context;Landroid/util/AttributeSet;Z)Lz/i;

    move-result-object v7

    goto :goto_8

    :cond_e
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    :goto_8
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    move-result v5
    :try_end_1
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    goto/16 :goto_3

    :goto_9
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    goto :goto_b

    :goto_a
    invoke-virtual {p1}, Lorg/xmlpull/v1/XmlPullParserException;->printStackTrace()V

    :cond_f
    :goto_b
    iget-object p1, p0, LE2/c;->d:Ljava/lang/Object;

    check-cast p1, Landroid/util/SparseArray;

    invoke-virtual {p1, v1, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    goto :goto_d

    :cond_10
    :goto_c
    add-int/lit8 v3, v3, 0x1

    goto/16 :goto_0

    :cond_11
    :goto_d
    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        -0x7bb8f310 -> :sswitch_3
        -0xb58ea23 -> :sswitch_2
        0x196d04a9 -> :sswitch_1
        0x7feafd65 -> :sswitch_0
    .end sparse-switch

    :sswitch_data_1
    .sparse-switch
        -0x78c018b6 -> :sswitch_d
        -0x7648542a -> :sswitch_c
        -0x74f4db17 -> :sswitch_b
        -0x4bab3dd3 -> :sswitch_a
        -0x49cf74b4 -> :sswitch_9
        -0x446d330 -> :sswitch_8
        0x15d883d2 -> :sswitch_7
        0x4f5d3b97 -> :sswitch_6
        0x6acd460b -> :sswitch_5
        0x6b78f1fd -> :sswitch_4
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public J(Ll0/l0;I)LP/o;
    .locals 5

    iget-object v0, p0, LE2/c;->c:Ljava/lang/Object;

    check-cast v0, Ls/k;

    invoke-virtual {v0, p1}, Ls/k;->e(Ljava/lang/Object;)I

    move-result p1

    const/4 v1, 0x0

    if-gez p1, :cond_0

    return-object v1

    :cond_0
    invoke-virtual {v0, p1}, Ls/k;->j(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ll0/v0;

    if-eqz v2, :cond_4

    iget v3, v2, Ll0/v0;->a:I

    and-int v4, v3, p2

    if-eqz v4, :cond_4

    not-int v4, p2

    and-int/2addr v3, v4

    iput v3, v2, Ll0/v0;->a:I

    const/4 v4, 0x4

    if-ne p2, v4, :cond_1

    iget-object p2, v2, Ll0/v0;->b:LP/o;

    goto :goto_0

    :cond_1
    const/16 v4, 0x8

    if-ne p2, v4, :cond_3

    iget-object p2, v2, Ll0/v0;->c:LP/o;

    :goto_0
    and-int/lit8 v3, v3, 0xc

    if-nez v3, :cond_2

    invoke-virtual {v0, p1}, Ls/k;->i(I)Ljava/lang/Object;

    const/4 p1, 0x0

    iput p1, v2, Ll0/v0;->a:I

    iput-object v1, v2, Ll0/v0;->b:LP/o;

    iput-object v1, v2, Ll0/v0;->c:LP/o;

    sget-object p1, Ll0/v0;->d:LO/c;

    invoke-virtual {p1, v2}, LO/c;->c(Ljava/lang/Object;)Z

    :cond_2
    return-object p2

    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Must provide flag PRE or POST"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_4
    return-object v1
.end method

.method public K(Lh1/l;)V
    .locals 3

    new-instance v0, Lh1/m;

    iget-object v1, p1, Lh1/l;->a:Ljava/lang/Class;

    const-class v2, Li1/g;

    invoke-direct {v0, v1, v2}, Lh1/m;-><init>(Ljava/lang/Class;Ljava/lang/Class;)V

    iget-object v1, p0, LE2/c;->c:Ljava/lang/Object;

    check-cast v1, Ljava/util/HashMap;

    invoke-virtual {v1, v0}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-virtual {v1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lh1/l;

    invoke-virtual {v1, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/security/GeneralSecurityException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Attempt to register non-equal PrimitiveConstructor object for already existing object of type: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-virtual {v1, v0, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :goto_0
    return-void
.end method

.method public L(La1/m;)V
    .locals 3

    if-eqz p1, :cond_2

    invoke-interface {p1}, La1/m;->c()Ljava/lang/Class;

    move-result-object v0

    iget-object v1, p0, LE2/c;->d:Ljava/lang/Object;

    check-cast v1, Ljava/util/HashMap;

    invoke-virtual {v1, v0}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-virtual {v1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, La1/m;

    invoke-virtual {v1, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/security/GeneralSecurityException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Attempt to register non-equal PrimitiveWrapper object or input class object for already existing object of type"

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-virtual {v1, v0, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :goto_0
    return-void

    :cond_2
    new-instance p1, Ljava/lang/NullPointerException;

    const-string v0, "wrapper must be non-null"

    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public M(Ll0/l0;)V
    .locals 2

    iget-object v0, p0, LE2/c;->c:Ljava/lang/Object;

    check-cast v0, Ls/k;

    const/4 v1, 0x0

    invoke-virtual {v0, p1, v1}, Ls/k;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ll0/v0;

    if-nez p1, :cond_0

    return-void

    :cond_0
    iget v0, p1, Ll0/v0;->a:I

    and-int/lit8 v0, v0, -0x2

    iput v0, p1, Ll0/v0;->a:I

    return-void
.end method

.method public N(Ll0/l0;)V
    .locals 6

    iget-object v0, p0, LE2/c;->d:Ljava/lang/Object;

    check-cast v0, Ls/e;

    invoke-virtual {v0}, Ls/e;->f()I

    move-result v1

    const/4 v2, 0x1

    sub-int/2addr v1, v2

    :goto_0
    if-ltz v1, :cond_1

    invoke-virtual {v0, v1}, Ls/e;->g(I)Ljava/lang/Object;

    move-result-object v3

    if-ne p1, v3, :cond_0

    iget-object v3, v0, Ls/e;->d:[Ljava/lang/Object;

    aget-object v4, v3, v1

    sget-object v5, Ls/e;->f:Ljava/lang/Object;

    if-eq v4, v5, :cond_1

    aput-object v5, v3, v1

    iput-boolean v2, v0, Ls/e;->b:Z

    goto :goto_1

    :cond_0
    add-int/lit8 v1, v1, -0x1

    goto :goto_0

    :cond_1
    :goto_1
    iget-object v0, p0, LE2/c;->c:Ljava/lang/Object;

    check-cast v0, Ls/k;

    invoke-virtual {v0, p1}, Ls/k;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ll0/v0;

    if-eqz p1, :cond_2

    const/4 v0, 0x0

    iput v0, p1, Ll0/v0;->a:I

    const/4 v0, 0x0

    iput-object v0, p1, Ll0/v0;->b:LP/o;

    iput-object v0, p1, Ll0/v0;->c:LP/o;

    sget-object v0, Ll0/v0;->d:LO/c;

    invoke-virtual {v0, p1}, LO/c;->c(Ljava/lang/Object;)Z

    :cond_2
    return-void
.end method

.method public O(IIII)V
    .locals 3

    iget-object v0, p0, LE2/c;->d:Ljava/lang/Object;

    check-cast v0, Lr/a;

    iget-object v1, v0, Lr/a;->e:Landroid/graphics/Rect;

    invoke-virtual {v1, p1, p2, p3, p4}, Landroid/graphics/Rect;->set(IIII)V

    iget-object v1, v0, Lr/a;->d:Landroid/graphics/Rect;

    iget v2, v1, Landroid/graphics/Rect;->left:I

    add-int/2addr p1, v2

    iget v2, v1, Landroid/graphics/Rect;->top:I

    add-int/2addr p2, v2

    iget v2, v1, Landroid/graphics/Rect;->right:I

    add-int/2addr p3, v2

    iget v1, v1, Landroid/graphics/Rect;->bottom:I

    add-int/2addr p4, v1

    invoke-static {v0, p1, p2, p3, p4}, Lr/a;->a(Lr/a;IIII)V

    return-void
.end method

.method public a()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LE2/c;->c:Ljava/lang/Object;

    check-cast v0, LZ/z;

    return-object v0
.end method

.method public b(Ljava/lang/CharSequence;IILZ/w;)Z
    .locals 3

    iget v0, p4, LZ/w;->c:I

    and-int/lit8 v0, v0, 0x4

    const/4 v1, 0x1

    if-lez v0, :cond_0

    return v1

    :cond_0
    iget-object v0, p0, LE2/c;->c:Ljava/lang/Object;

    check-cast v0, LZ/z;

    if-nez v0, :cond_2

    new-instance v0, LZ/z;

    instance-of v2, p1, Landroid/text/Spannable;

    if-eqz v2, :cond_1

    check-cast p1, Landroid/text/Spannable;

    goto :goto_0

    :cond_1
    new-instance v2, Landroid/text/SpannableString;

    invoke-direct {v2, p1}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    move-object p1, v2

    :goto_0
    invoke-direct {v0, p1}, LZ/z;-><init>(Landroid/text/Spannable;)V

    iput-object v0, p0, LE2/c;->c:Ljava/lang/Object;

    :cond_2
    iget-object p1, p0, LE2/c;->d:Ljava/lang/Object;

    check-cast p1, LU0/e;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p1, LZ/x;

    invoke-direct {p1, p4}, LZ/x;-><init>(LZ/w;)V

    iget-object p4, p0, LE2/c;->c:Ljava/lang/Object;

    check-cast p4, LZ/z;

    const/16 v0, 0x21

    invoke-virtual {p4, p1, p2, p3, v0}, LZ/z;->setSpan(Ljava/lang/Object;III)V

    return v1
.end method

.method public bindTo(Lo0/h;)V
    .locals 1

    iget-object v0, p0, LE2/c;->d:Ljava/lang/Object;

    check-cast v0, [Ljava/lang/Object;

    invoke-static {p1, v0}, LK2/l;->b(Lo0/h;[Ljava/lang/Object;)V

    return-void
.end method

.method public c(Ll0/l0;LP/o;)V
    .locals 2

    iget-object v0, p0, LE2/c;->c:Ljava/lang/Object;

    check-cast v0, Ls/k;

    const/4 v1, 0x0

    invoke-virtual {v0, p1, v1}, Ls/k;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ll0/v0;

    if-nez v1, :cond_0

    invoke-static {}, Ll0/v0;->a()Ll0/v0;

    move-result-object v1

    invoke-virtual {v0, p1, v1}, Ls/k;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    iput-object p2, v1, Ll0/v0;->c:LP/o;

    iget p1, v1, Ll0/v0;->a:I

    or-int/lit8 p1, p1, 0x8

    iput p1, v1, Ll0/v0;->a:I

    return-void
.end method

.method public e()V
    .locals 2

    iget-object v0, p0, LE2/c;->c:Ljava/lang/Object;

    check-cast v0, [I

    if-eqz v0, :cond_0

    const/4 v1, -0x1

    invoke-static {v0, v1}, Ljava/util/Arrays;->fill([II)V

    :cond_0
    const/4 v0, 0x0

    iput-object v0, p0, LE2/c;->d:Ljava/lang/Object;

    return-void
.end method

.method public f(Landroid/view/View;LP/v0;)LP/v0;
    .locals 16

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    iget-object v3, v0, LE2/c;->d:Ljava/lang/Object;

    check-cast v3, LO0/m;

    iget v4, v3, LO0/m;->a:I

    iget-object v5, v0, LE2/c;->c:Ljava/lang/Object;

    check-cast v5, LE0/c;

    iget-object v6, v2, LP/v0;->a:LP/t0;

    const/4 v7, 0x7

    invoke-virtual {v6, v7}, LP/t0;->f(I)LG/c;

    move-result-object v7

    const/16 v8, 0x20

    invoke-virtual {v6, v8}, LP/t0;->f(I)LG/c;

    move-result-object v6

    iget v8, v7, LG/c;->b:I

    iget-object v9, v5, LE0/c;->b:Ljava/lang/Object;

    check-cast v9, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    iput v8, v9, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->w:I

    invoke-static/range {p1 .. p1}, LO0/k;->e(Landroid/view/View;)Z

    move-result v8

    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getPaddingBottom()I

    move-result v10

    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getPaddingLeft()I

    move-result v11

    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getPaddingRight()I

    move-result v12

    iget-boolean v13, v9, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->o:Z

    if-eqz v13, :cond_0

    invoke-virtual/range {p2 .. p2}, LP/v0;->a()I

    move-result v10

    iput v10, v9, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->v:I

    iget v14, v3, LO0/m;->c:I

    add-int/2addr v10, v14

    :cond_0
    iget v3, v3, LO0/m;->b:I

    iget-boolean v14, v9, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->p:Z

    iget v15, v7, LG/c;->a:I

    if-eqz v14, :cond_2

    if-eqz v8, :cond_1

    move v11, v3

    goto :goto_0

    :cond_1
    move v11, v4

    :goto_0
    add-int/2addr v11, v15

    :cond_2
    iget-boolean v14, v9, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->q:Z

    iget v0, v7, LG/c;->c:I

    if-eqz v14, :cond_4

    if-eqz v8, :cond_3

    goto :goto_1

    :cond_3
    move v4, v3

    :goto_1
    add-int v12, v4, v0

    :cond_4
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v3

    check-cast v3, Landroid/view/ViewGroup$MarginLayoutParams;

    iget-boolean v4, v9, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->s:Z

    const/4 v8, 0x1

    if-eqz v4, :cond_5

    iget v4, v3, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    if-eq v4, v15, :cond_5

    iput v15, v3, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    move v4, v8

    goto :goto_2

    :cond_5
    const/4 v4, 0x0

    :goto_2
    iget-boolean v14, v9, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->t:Z

    if-eqz v14, :cond_6

    iget v14, v3, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    if-eq v14, v0, :cond_6

    iput v0, v3, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    move v4, v8

    :cond_6
    iget-boolean v0, v9, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->u:Z

    if-eqz v0, :cond_7

    iget v0, v3, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    iget v7, v7, LG/c;->b:I

    if-eq v0, v7, :cond_7

    iput v7, v3, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    goto :goto_3

    :cond_7
    move v8, v4

    :goto_3
    if-eqz v8, :cond_8

    invoke-virtual {v1, v3}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    :cond_8
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getPaddingTop()I

    move-result v0

    invoke-virtual {v1, v11, v0, v12, v10}, Landroid/view/View;->setPadding(IIII)V

    iget-boolean v0, v5, LE0/c;->a:Z

    if-eqz v0, :cond_9

    iget v1, v6, LG/c;->d:I

    iput v1, v9, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->m:I

    :cond_9
    if-nez v13, :cond_a

    if-eqz v0, :cond_b

    :cond_a
    invoke-virtual {v9}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->O()V

    :cond_b
    return-object v2
.end method

.method public g(Z)V
    .locals 2

    iget-object v0, p0, LE2/c;->d:Ljava/lang/Object;

    check-cast v0, Ld0/I;

    iget-object v0, v0, Ld0/I;->v:Ld0/t;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ld0/t;->k()Ld0/I;

    move-result-object v0

    const/4 v1, 0x1

    iget-object v0, v0, Ld0/I;->l:LE2/c;

    invoke-virtual {v0, v1}, LE2/c;->g(Z)V

    :cond_0
    iget-object v0, p0, LE2/c;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_2

    const/4 v0, 0x0

    if-eqz p1, :cond_1

    throw v0

    :cond_1
    throw v0

    :cond_2
    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1

    :cond_3
    return-void
.end method

.method public getArgCount()I
    .locals 1

    iget-object v0, p0, LE2/c;->d:Ljava/lang/Object;

    check-cast v0, [Ljava/lang/Object;

    if-eqz v0, :cond_0

    array-length v0, v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public getSql()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LE2/c;->c:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    return-object v0
.end method

.method public h(Z)V
    .locals 2

    iget-object v0, p0, LE2/c;->d:Ljava/lang/Object;

    check-cast v0, Ld0/I;

    iget-object v1, v0, Ld0/I;->t:Ld0/v;

    iget-object v1, v1, Ld0/v;->h:Lh/i;

    iget-object v0, v0, Ld0/I;->v:Ld0/t;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ld0/t;->k()Ld0/I;

    move-result-object v0

    const/4 v1, 0x1

    iget-object v0, v0, Ld0/I;->l:LE2/c;

    invoke-virtual {v0, v1}, LE2/c;->h(Z)V

    :cond_0
    iget-object v0, p0, LE2/c;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_2

    const/4 v0, 0x0

    if-eqz p1, :cond_1

    throw v0

    :cond_1
    throw v0

    :cond_2
    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1

    :cond_3
    return-void
.end method

.method public i(Z)V
    .locals 2

    iget-object v0, p0, LE2/c;->d:Ljava/lang/Object;

    check-cast v0, Ld0/I;

    iget-object v0, v0, Ld0/I;->v:Ld0/t;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ld0/t;->k()Ld0/I;

    move-result-object v0

    const/4 v1, 0x1

    iget-object v0, v0, Ld0/I;->l:LE2/c;

    invoke-virtual {v0, v1}, LE2/c;->i(Z)V

    :cond_0
    iget-object v0, p0, LE2/c;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_2

    const/4 v0, 0x0

    if-eqz p1, :cond_1

    throw v0

    :cond_1
    throw v0

    :cond_2
    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1

    :cond_3
    return-void
.end method

.method public j(Z)V
    .locals 2

    iget-object v0, p0, LE2/c;->d:Ljava/lang/Object;

    check-cast v0, Ld0/I;

    iget-object v0, v0, Ld0/I;->v:Ld0/t;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ld0/t;->k()Ld0/I;

    move-result-object v0

    const/4 v1, 0x1

    iget-object v0, v0, Ld0/I;->l:LE2/c;

    invoke-virtual {v0, v1}, LE2/c;->j(Z)V

    :cond_0
    iget-object v0, p0, LE2/c;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_2

    const/4 v0, 0x0

    if-eqz p1, :cond_1

    throw v0

    :cond_1
    throw v0

    :cond_2
    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1

    :cond_3
    return-void
.end method

.method public k(Z)V
    .locals 2

    iget-object v0, p0, LE2/c;->d:Ljava/lang/Object;

    check-cast v0, Ld0/I;

    iget-object v0, v0, Ld0/I;->v:Ld0/t;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ld0/t;->k()Ld0/I;

    move-result-object v0

    const/4 v1, 0x1

    iget-object v0, v0, Ld0/I;->l:LE2/c;

    invoke-virtual {v0, v1}, LE2/c;->k(Z)V

    :cond_0
    iget-object v0, p0, LE2/c;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_2

    const/4 v0, 0x0

    if-eqz p1, :cond_1

    throw v0

    :cond_1
    throw v0

    :cond_2
    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1

    :cond_3
    return-void
.end method

.method public l()V
    .locals 3

    iget-object v0, p0, LE2/c;->c:Ljava/lang/Object;

    check-cast v0, Landroid/animation/Animator;

    invoke-virtual {v0}, Landroid/animation/Animator;->end()V

    const-string v0, "FragmentManager"

    const/4 v1, 0x2

    invoke-static {v0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v1

    if-eqz v1, :cond_0

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Animator from operation "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v2, p0, LE2/c;->d:Ljava/lang/Object;

    check-cast v2, Ld0/U;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " has been canceled."

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    :cond_0
    return-void
.end method

.method public m(Z)V
    .locals 2

    iget-object v0, p0, LE2/c;->d:Ljava/lang/Object;

    check-cast v0, Ld0/I;

    iget-object v0, v0, Ld0/I;->v:Ld0/t;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ld0/t;->k()Ld0/I;

    move-result-object v0

    const/4 v1, 0x1

    iget-object v0, v0, Ld0/I;->l:LE2/c;

    invoke-virtual {v0, v1}, LE2/c;->m(Z)V

    :cond_0
    iget-object v0, p0, LE2/c;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_2

    const/4 v0, 0x0

    if-eqz p1, :cond_1

    throw v0

    :cond_1
    throw v0

    :cond_2
    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1

    :cond_3
    return-void
.end method

.method public n(Z)V
    .locals 2

    iget-object v0, p0, LE2/c;->d:Ljava/lang/Object;

    check-cast v0, Ld0/I;

    iget-object v1, v0, Ld0/I;->t:Ld0/v;

    iget-object v1, v1, Ld0/v;->h:Lh/i;

    iget-object v0, v0, Ld0/I;->v:Ld0/t;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ld0/t;->k()Ld0/I;

    move-result-object v0

    const/4 v1, 0x1

    iget-object v0, v0, Ld0/I;->l:LE2/c;

    invoke-virtual {v0, v1}, LE2/c;->n(Z)V

    :cond_0
    iget-object v0, p0, LE2/c;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_2

    const/4 v0, 0x0

    if-eqz p1, :cond_1

    throw v0

    :cond_1
    throw v0

    :cond_2
    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1

    :cond_3
    return-void
.end method

.method public o(Z)V
    .locals 2

    iget-object v0, p0, LE2/c;->d:Ljava/lang/Object;

    check-cast v0, Ld0/I;

    iget-object v0, v0, Ld0/I;->v:Ld0/t;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ld0/t;->k()Ld0/I;

    move-result-object v0

    const/4 v1, 0x1

    iget-object v0, v0, Ld0/I;->l:LE2/c;

    invoke-virtual {v0, v1}, LE2/c;->o(Z)V

    :cond_0
    iget-object v0, p0, LE2/c;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_2

    const/4 v0, 0x0

    if-eqz p1, :cond_1

    throw v0

    :cond_1
    throw v0

    :cond_2
    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1

    :cond_3
    return-void
.end method

.method public p(Z)V
    .locals 2

    iget-object v0, p0, LE2/c;->d:Ljava/lang/Object;

    check-cast v0, Ld0/I;

    iget-object v0, v0, Ld0/I;->v:Ld0/t;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ld0/t;->k()Ld0/I;

    move-result-object v0

    const/4 v1, 0x1

    iget-object v0, v0, Ld0/I;->l:LE2/c;

    invoke-virtual {v0, v1}, LE2/c;->p(Z)V

    :cond_0
    iget-object v0, p0, LE2/c;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_2

    const/4 v0, 0x0

    if-eqz p1, :cond_1

    throw v0

    :cond_1
    throw v0

    :cond_2
    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1

    :cond_3
    return-void
.end method

.method public q(Z)V
    .locals 2

    iget-object v0, p0, LE2/c;->d:Ljava/lang/Object;

    check-cast v0, Ld0/I;

    iget-object v0, v0, Ld0/I;->v:Ld0/t;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ld0/t;->k()Ld0/I;

    move-result-object v0

    const/4 v1, 0x1

    iget-object v0, v0, Ld0/I;->l:LE2/c;

    invoke-virtual {v0, v1}, LE2/c;->q(Z)V

    :cond_0
    iget-object v0, p0, LE2/c;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_2

    const/4 v0, 0x0

    if-eqz p1, :cond_1

    throw v0

    :cond_1
    throw v0

    :cond_2
    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1

    :cond_3
    return-void
.end method

.method public r(Z)V
    .locals 2

    iget-object v0, p0, LE2/c;->d:Ljava/lang/Object;

    check-cast v0, Ld0/I;

    iget-object v0, v0, Ld0/I;->v:Ld0/t;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ld0/t;->k()Ld0/I;

    move-result-object v0

    const/4 v1, 0x1

    iget-object v0, v0, Ld0/I;->l:LE2/c;

    invoke-virtual {v0, v1}, LE2/c;->r(Z)V

    :cond_0
    iget-object v0, p0, LE2/c;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_2

    const/4 v0, 0x0

    if-eqz p1, :cond_1

    throw v0

    :cond_1
    throw v0

    :cond_2
    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1

    :cond_3
    return-void
.end method

.method public s(Z)V
    .locals 2

    iget-object v0, p0, LE2/c;->d:Ljava/lang/Object;

    check-cast v0, Ld0/I;

    iget-object v0, v0, Ld0/I;->v:Ld0/t;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ld0/t;->k()Ld0/I;

    move-result-object v0

    const/4 v1, 0x1

    iget-object v0, v0, Ld0/I;->l:LE2/c;

    invoke-virtual {v0, v1}, LE2/c;->s(Z)V

    :cond_0
    iget-object v0, p0, LE2/c;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_2

    const/4 v0, 0x0

    if-eqz p1, :cond_1

    throw v0

    :cond_1
    throw v0

    :cond_2
    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1

    :cond_3
    return-void
.end method

.method public t(Z)V
    .locals 2

    iget-object v0, p0, LE2/c;->d:Ljava/lang/Object;

    check-cast v0, Ld0/I;

    iget-object v0, v0, Ld0/I;->v:Ld0/t;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ld0/t;->k()Ld0/I;

    move-result-object v0

    const/4 v1, 0x1

    iget-object v0, v0, Ld0/I;->l:LE2/c;

    invoke-virtual {v0, v1}, LE2/c;->t(Z)V

    :cond_0
    iget-object v0, p0, LE2/c;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_2

    const/4 v0, 0x0

    if-eqz p1, :cond_1

    throw v0

    :cond_1
    throw v0

    :cond_2
    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1

    :cond_3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    iget v0, p0, LE2/c;->b:I

    sparse-switch v0, :sswitch_data_0

    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :sswitch_0
    iget-object v0, p0, LE2/c;->c:Ljava/lang/Object;

    check-cast v0, Lu/f;

    const-string v1, "[ "

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    :goto_0
    const/16 v2, 0x9

    if-ge v0, v2, :cond_0

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LE2/c;->c:Ljava/lang/Object;

    check-cast v1, Lu/f;

    iget-object v1, v1, Lu/f;->i:[F

    aget v1, v1, v0

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v1, " "

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "] "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LE2/c;->c:Ljava/lang/Object;

    check-cast v1, Lu/f;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :sswitch_1
    iget-object v0, p0, LE2/c;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/Map;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :sswitch_2
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Bounds{lower="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LE2/c;->c:Ljava/lang/Object;

    check-cast v1, LG/c;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " upper="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LE2/c;->d:Ljava/lang/Object;

    check-cast v1, LG/c;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "}"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :sswitch_data_0
    .sparse-switch
        0x6 -> :sswitch_2
        0x16 -> :sswitch_1
        0x17 -> :sswitch_0
    .end sparse-switch
.end method

.method public u(Z)V
    .locals 2

    iget-object v0, p0, LE2/c;->d:Ljava/lang/Object;

    check-cast v0, Ld0/I;

    iget-object v0, v0, Ld0/I;->v:Ld0/t;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ld0/t;->k()Ld0/I;

    move-result-object v0

    const/4 v1, 0x1

    iget-object v0, v0, Ld0/I;->l:LE2/c;

    invoke-virtual {v0, v1}, LE2/c;->u(Z)V

    :cond_0
    iget-object v0, p0, LE2/c;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_2

    const/4 v0, 0x0

    if-eqz p1, :cond_1

    throw v0

    :cond_1
    throw v0

    :cond_2
    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1

    :cond_3
    return-void
.end method

.method public v(I)V
    .locals 4

    iget-object v0, p0, LE2/c;->c:Ljava/lang/Object;

    check-cast v0, [I

    const/4 v1, -0x1

    if-nez v0, :cond_0

    const/16 v0, 0xa

    invoke-static {p1, v0}, Ljava/lang/Math;->max(II)I

    move-result p1

    add-int/lit8 p1, p1, 0x1

    new-array p1, p1, [I

    iput-object p1, p0, LE2/c;->c:Ljava/lang/Object;

    invoke-static {p1, v1}, Ljava/util/Arrays;->fill([II)V

    goto :goto_1

    :cond_0
    array-length v2, v0

    if-lt p1, v2, :cond_2

    array-length v2, v0

    :goto_0
    if-gt v2, p1, :cond_1

    mul-int/lit8 v2, v2, 0x2

    goto :goto_0

    :cond_1
    new-array p1, v2, [I

    iput-object p1, p0, LE2/c;->c:Ljava/lang/Object;

    array-length v2, v0

    const/4 v3, 0x0

    invoke-static {v0, v3, p1, v3, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget-object p1, p0, LE2/c;->c:Ljava/lang/Object;

    check-cast p1, [I

    array-length v0, v0

    array-length v2, p1

    invoke-static {p1, v0, v2, v1}, Ljava/util/Arrays;->fill([IIII)V

    :cond_2
    :goto_1
    return-void
.end method

.method public w(IIII)Landroid/view/View;
    .locals 9

    iget-object v0, p0, LE2/c;->c:Ljava/lang/Object;

    check-cast v0, Ll0/T;

    invoke-virtual {v0}, Ll0/T;->d()I

    move-result v1

    invoke-virtual {v0}, Ll0/T;->c()I

    move-result v2

    if-le p2, p1, :cond_0

    const/4 v3, 0x1

    goto :goto_0

    :cond_0
    const/4 v3, -0x1

    :goto_0
    const/4 v4, 0x0

    :goto_1
    if-eq p1, p2, :cond_3

    iget v5, v0, Ll0/T;->a:I

    packed-switch v5, :pswitch_data_0

    iget-object v5, v0, Ll0/T;->b:Ll0/V;

    invoke-virtual {v5, p1}, Ll0/V;->u(I)Landroid/view/View;

    move-result-object v5

    goto :goto_2

    :pswitch_0
    iget-object v5, v0, Ll0/T;->b:Ll0/V;

    invoke-virtual {v5, p1}, Ll0/V;->u(I)Landroid/view/View;

    move-result-object v5

    :goto_2
    invoke-virtual {v0, v5}, Ll0/T;->b(Landroid/view/View;)I

    move-result v6

    invoke-virtual {v0, v5}, Ll0/T;->a(Landroid/view/View;)I

    move-result v7

    iget-object v8, p0, LE2/c;->d:Ljava/lang/Object;

    check-cast v8, Ll0/u0;

    iput v1, v8, Ll0/u0;->b:I

    iput v2, v8, Ll0/u0;->c:I

    iput v6, v8, Ll0/u0;->d:I

    iput v7, v8, Ll0/u0;->e:I

    if-eqz p3, :cond_1

    iput p3, v8, Ll0/u0;->a:I

    invoke-virtual {v8}, Ll0/u0;->a()Z

    move-result v6

    if-eqz v6, :cond_1

    return-object v5

    :cond_1
    if-eqz p4, :cond_2

    iput p4, v8, Ll0/u0;->a:I

    invoke-virtual {v8}, Ll0/u0;->a()Z

    move-result v6

    if-eqz v6, :cond_2

    move-object v4, v5

    :cond_2
    add-int/2addr p1, v3

    goto :goto_1

    :cond_3
    return-object v4

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public x(Lw1/a;)Lr1/n;
    .locals 7

    const/4 v0, 0x1

    const/4 v1, 0x0

    iget-object v2, p0, LE2/c;->c:Ljava/lang/Object;

    check-cast v2, Ljava/util/Map;

    iget-object v3, p1, Lw1/a;->b:Ljava/lang/reflect/Type;

    invoke-interface {v2, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    if-nez v4, :cond_12

    iget-object p1, p1, Lw1/a;->a:Ljava/lang/Class;

    invoke-interface {v2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    if-nez v2, :cond_11

    const-class v2, Ljava/util/EnumSet;

    invoke-virtual {v2, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v2

    const/4 v4, 0x0

    if-eqz v2, :cond_0

    new-instance v2, Lr1/e;

    invoke-direct {v2, v3, v1}, Lr1/e;-><init>(Ljava/lang/reflect/Type;I)V

    goto :goto_0

    :cond_0
    const-class v2, Ljava/util/EnumMap;

    if-ne p1, v2, :cond_1

    new-instance v2, Lr1/e;

    invoke-direct {v2, v3, v0}, Lr1/e;-><init>(Ljava/lang/reflect/Type;I)V

    goto :goto_0

    :cond_1
    move-object v2, v4

    :goto_0
    if-eqz v2, :cond_2

    return-object v2

    :cond_2
    iget-object v2, p0, LE2/c;->d:Ljava/lang/Object;

    check-cast v2, Ljava/util/List;

    invoke-static {v2}, Lr1/d;->e(Ljava/util/List;)V

    invoke-virtual {p1}, Ljava/lang/Class;->getModifiers()I

    move-result v2

    invoke-static {v2}, Ljava/lang/reflect/Modifier;->isAbstract(I)Z

    move-result v2

    if-eqz v2, :cond_3

    :catch_0
    move-object v2, v4

    goto :goto_2

    :cond_3
    :try_start_0
    invoke-virtual {p1, v4}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v2
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_0

    sget-object v5, Lu1/d;->a:Lu1/a;

    :try_start_1
    invoke-virtual {v2, v0}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    move-object v0, v4

    goto :goto_1

    :catch_1
    move-exception v0

    new-instance v5, Ljava/lang/StringBuilder;

    const-string v6, "Failed making constructor \'"

    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {v2}, Lu1/d;->b(Ljava/lang/reflect/Constructor;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v6, "\' accessible; either increase its visibility or write a custom InstanceCreator or TypeAdapter for its declaring type: "

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    :goto_1
    if-eqz v0, :cond_4

    new-instance v2, LZ/p;

    const/4 v5, 0x3

    invoke-direct {v2, v0, v5}, LZ/p;-><init>(Ljava/lang/String;I)V

    goto :goto_2

    :cond_4
    new-instance v0, Ll0/d;

    const/16 v5, 0x9

    invoke-direct {v0, v5, v2}, Ll0/d;-><init>(ILjava/lang/Object;)V

    move-object v2, v0

    :goto_2
    if-eqz v2, :cond_5

    return-object v2

    :cond_5
    const-class v0, Ljava/util/Collection;

    invoke-virtual {v0, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v0

    if-eqz v0, :cond_9

    const-class v0, Ljava/util/SortedSet;

    invoke-virtual {v0, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v0

    if-eqz v0, :cond_6

    new-instance v4, Lj0/d;

    const/16 v0, 0xd

    invoke-direct {v4, v0}, Lj0/d;-><init>(I)V

    goto/16 :goto_3

    :cond_6
    const-class v0, Ljava/util/Set;

    invoke-virtual {v0, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v0

    if-eqz v0, :cond_7

    new-instance v4, Lj0/d;

    const/16 v0, 0xe

    invoke-direct {v4, v0}, Lj0/d;-><init>(I)V

    goto/16 :goto_3

    :cond_7
    const-class v0, Ljava/util/Queue;

    invoke-virtual {v0, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v0

    if-eqz v0, :cond_8

    new-instance v4, Lj0/d;

    const/16 v0, 0xf

    invoke-direct {v4, v0}, Lj0/d;-><init>(I)V

    goto/16 :goto_3

    :cond_8
    new-instance v4, Lj0/d;

    const/16 v0, 0x10

    invoke-direct {v4, v0}, Lj0/d;-><init>(I)V

    goto :goto_3

    :cond_9
    const-class v0, Ljava/util/Map;

    invoke-virtual {v0, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v0

    if-eqz v0, :cond_e

    const-class v0, Ljava/util/concurrent/ConcurrentNavigableMap;

    invoke-virtual {v0, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v0

    if-eqz v0, :cond_a

    new-instance v4, Lj0/d;

    const/16 v0, 0x11

    invoke-direct {v4, v0}, Lj0/d;-><init>(I)V

    goto :goto_3

    :cond_a
    const-class v0, Ljava/util/concurrent/ConcurrentMap;

    invoke-virtual {v0, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v0

    if-eqz v0, :cond_b

    new-instance v4, Lj0/d;

    const/16 v0, 0x12

    invoke-direct {v4, v0}, Lj0/d;-><init>(I)V

    goto :goto_3

    :cond_b
    const-class v0, Ljava/util/SortedMap;

    invoke-virtual {v0, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v0

    if-eqz v0, :cond_c

    new-instance v4, Lj0/d;

    const/16 v0, 0x13

    invoke-direct {v4, v0}, Lj0/d;-><init>(I)V

    goto :goto_3

    :cond_c
    instance-of v0, v3, Ljava/lang/reflect/ParameterizedType;

    if-eqz v0, :cond_d

    check-cast v3, Ljava/lang/reflect/ParameterizedType;

    invoke-interface {v3}, Ljava/lang/reflect/ParameterizedType;->getActualTypeArguments()[Ljava/lang/reflect/Type;

    move-result-object v0

    aget-object v0, v0, v1

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {v0}, Lr1/d;->a(Ljava/lang/reflect/Type;)Ljava/lang/reflect/Type;

    move-result-object v0

    invoke-static {v0}, Lr1/d;->g(Ljava/lang/reflect/Type;)Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    const-class v0, Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v0

    if-nez v0, :cond_d

    new-instance v4, Lj0/d;

    const/16 v0, 0x14

    invoke-direct {v4, v0}, Lj0/d;-><init>(I)V

    goto :goto_3

    :cond_d
    new-instance v4, Lj0/d;

    const/16 v0, 0x15

    invoke-direct {v4, v0}, Lj0/d;-><init>(I)V

    :cond_e
    :goto_3
    if-eqz v4, :cond_f

    return-object v4

    :cond_f
    invoke-static {p1}, LE2/c;->d(Ljava/lang/Class;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_10

    new-instance p1, LZ/p;

    const/4 v1, 0x2

    invoke-direct {p1, v0, v1}, LZ/p;-><init>(Ljava/lang/String;I)V

    return-object p1

    :cond_10
    new-instance v0, Ll0/d;

    const/16 v1, 0x8

    invoke-direct {v0, v1, p1}, Ll0/d;-><init>(ILjava/lang/Object;)V

    return-object v0

    :cond_11
    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1

    :cond_12
    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1
.end method

.method public z()Ljava/lang/String;
    .locals 3

    iget-object v0, p0, LE2/c;->d:Ljava/lang/Object;

    check-cast v0, Ln0/b;

    const-string v1, ""

    if-eqz v0, :cond_1

    const-string v2, "key_youtube_api_key"

    invoke-virtual {v0, v2, v1}, Ln0/b;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    move-object v1, v0

    :cond_1
    :goto_0
    return-object v1
.end method
