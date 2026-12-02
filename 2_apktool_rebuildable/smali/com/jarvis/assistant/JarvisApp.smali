.class public final Lcom/jarvis/assistant/JarvisApp;
.super Landroid/app/Application;
.source "SourceFile"


# static fields
.field public static final n:Lw2/v;

.field public static final o:Ll0/d;

.field public static p:Lcom/jarvis/assistant/JarvisApp;


# instance fields
.field public final b:Ly2/e;

.field public c:LJ1/b;

.field public d:LG1/h;

.field public e:LI1/t;

.field public f:Lh1/o;

.field public g:LE2/c;

.field public h:LG1/h;

.field public i:LD1/f;

.field public j:LE1/e;

.field public k:LB/j;

.field public l:LB/j;

.field public m:Landroid/app/Activity;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v0}, Lw2/r;->b(Ljava/lang/Object;)Lw2/v;

    move-result-object v0

    sput-object v0, Lcom/jarvis/assistant/JarvisApp;->n:Lw2/v;

    new-instance v1, Ll0/d;

    const/16 v2, 0xb

    invoke-direct {v1, v2, v0}, Ll0/d;-><init>(ILjava/lang/Object;)V

    sput-object v1, Lcom/jarvis/assistant/JarvisApp;->o:Ll0/d;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Landroid/app/Application;-><init>()V

    invoke-static {}, Lt2/v;->b()Lt2/n0;

    move-result-object v0

    sget-object v1, Lt2/C;->a:LA2/e;

    invoke-static {v0, v1}, LS2/a;->M(Lb2/g;Lb2/i;)Lb2/i;

    move-result-object v0

    invoke-static {v0}, Lt2/v;->a(Lb2/i;)Ly2/e;

    move-result-object v0

    iput-object v0, p0, Lcom/jarvis/assistant/JarvisApp;->b:Ly2/e;

    return-void
.end method


# virtual methods
.method public final a()LG1/h;
    .locals 1

    iget-object v0, p0, Lcom/jarvis/assistant/JarvisApp;->d:LG1/h;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    const-string v0, "chatRepository"

    invoke-static {v0}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0
.end method

.method public final b()Lh1/o;
    .locals 1

    iget-object v0, p0, Lcom/jarvis/assistant/JarvisApp;->f:Lh1/o;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    const-string v0, "memoryManager"

    invoke-static {v0}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0
.end method

.method public final c()LE1/e;
    .locals 1

    iget-object v0, p0, Lcom/jarvis/assistant/JarvisApp;->j:LE1/e;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    const-string v0, "phoneControlManager"

    invoke-static {v0}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0
.end method

.method public final d()LJ1/b;
    .locals 1

    iget-object v0, p0, Lcom/jarvis/assistant/JarvisApp;->c:LJ1/b;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    const-string v0, "preferences"

    invoke-static {v0}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0
.end method

.method public final onCreate()V
    .locals 6

    invoke-super {p0}, Landroid/app/Application;->onCreate()V

    sput-object p0, Lcom/jarvis/assistant/JarvisApp;->p:Lcom/jarvis/assistant/JarvisApp;

    new-instance v0, LJ1/b;

    invoke-direct {v0, p0}, LJ1/b;-><init>(Lcom/jarvis/assistant/JarvisApp;)V

    iput-object v0, p0, Lcom/jarvis/assistant/JarvisApp;->c:LJ1/b;

    new-instance v0, LG1/h;

    invoke-virtual {p0}, Lcom/jarvis/assistant/JarvisApp;->d()LJ1/b;

    move-result-object v1

    invoke-direct {v0, v1}, LG1/h;-><init>(LJ1/b;)V

    iput-object v0, p0, Lcom/jarvis/assistant/JarvisApp;->d:LG1/h;

    sget-object v0, Lcom/jarvis/assistant/data/memory/MemoryDatabase;->a:LI1/h;

    sget-object v1, Lcom/jarvis/assistant/data/memory/MemoryDatabase;->b:Lcom/jarvis/assistant/data/memory/MemoryDatabase;

    if-nez v1, :cond_1

    monitor-enter v0

    :try_start_0
    sget-object v1, Lcom/jarvis/assistant/data/memory/MemoryDatabase;->b:Lcom/jarvis/assistant/data/memory/MemoryDatabase;

    if-nez v1, :cond_0

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    const-string v2, "getApplicationContext(...)"

    invoke-static {v2, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const-class v2, Lcom/jarvis/assistant/data/memory/MemoryDatabase;

    const-string v3, "jarvis_memory.db"

    invoke-static {v1, v2, v3}, Landroidx/room/Room;->databaseBuilder(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;)Landroidx/room/RoomDatabase$Builder;

    move-result-object v1

    invoke-virtual {v1}, Landroidx/room/RoomDatabase$Builder;->fallbackToDestructiveMigration()Landroidx/room/RoomDatabase$Builder;

    move-result-object v1

    invoke-virtual {v1}, Landroidx/room/RoomDatabase$Builder;->build()Landroidx/room/RoomDatabase;

    move-result-object v1

    move-object v2, v1

    check-cast v2, Lcom/jarvis/assistant/data/memory/MemoryDatabase;

    sput-object v2, Lcom/jarvis/assistant/data/memory/MemoryDatabase;->b:Lcom/jarvis/assistant/data/memory/MemoryDatabase;

    check-cast v1, Lcom/jarvis/assistant/data/memory/MemoryDatabase;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v0

    goto :goto_2

    :goto_1
    monitor-exit v0

    throw v1

    :cond_1
    :goto_2
    new-instance v0, LI1/t;

    const/4 v2, 0x0

    if-eqz v1, :cond_6

    invoke-virtual {v1}, Lcom/jarvis/assistant/data/memory/MemoryDatabase;->a()LI1/g;

    move-result-object v1

    invoke-direct {v0, v1}, LI1/t;-><init>(LI1/g;)V

    iput-object v0, p0, Lcom/jarvis/assistant/JarvisApp;->e:LI1/t;

    new-instance v1, Lh1/o;

    invoke-virtual {p0}, Lcom/jarvis/assistant/JarvisApp;->d()LJ1/b;

    move-result-object v3

    invoke-virtual {p0}, Lcom/jarvis/assistant/JarvisApp;->a()LG1/h;

    move-result-object v4

    iget-object v5, p0, Lcom/jarvis/assistant/JarvisApp;->b:Ly2/e;

    invoke-direct {v1, v0, v3, v4, v5}, Lh1/o;-><init>(LI1/t;LJ1/b;LG1/h;Ly2/e;)V

    iput-object v1, p0, Lcom/jarvis/assistant/JarvisApp;->f:Lh1/o;

    new-instance v0, LE2/c;

    invoke-direct {v0, p0}, LE2/c;-><init>(Lcom/jarvis/assistant/JarvisApp;)V

    iput-object v0, p0, Lcom/jarvis/assistant/JarvisApp;->g:LE2/c;

    new-instance v1, LG1/h;

    invoke-direct {v1, p0, v0}, LG1/h;-><init>(Lcom/jarvis/assistant/JarvisApp;LE2/c;)V

    iput-object v1, p0, Lcom/jarvis/assistant/JarvisApp;->h:LG1/h;

    new-instance v0, LD1/f;

    invoke-direct {v0, p0}, LD1/f;-><init>(Lcom/jarvis/assistant/JarvisApp;)V

    iput-object v0, p0, Lcom/jarvis/assistant/JarvisApp;->i:LD1/f;

    new-instance v0, LE1/e;

    iget-object v1, p0, Lcom/jarvis/assistant/JarvisApp;->i:LD1/f;

    if-eqz v1, :cond_5

    invoke-direct {v0, p0, v1}, LE1/e;-><init>(Lcom/jarvis/assistant/JarvisApp;LD1/f;)V

    iput-object v0, p0, Lcom/jarvis/assistant/JarvisApp;->j:LE1/e;

    new-instance v0, LB/j;

    iget-object v1, p0, Lcom/jarvis/assistant/JarvisApp;->i:LD1/f;

    if-eqz v1, :cond_4

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object p0, v0, LB/j;->b:Ljava/lang/Object;

    iput-object v1, v0, LB/j;->c:Ljava/lang/Object;

    iput-object v0, p0, Lcom/jarvis/assistant/JarvisApp;->k:LB/j;

    new-instance v0, LB/j;

    invoke-virtual {p0}, Lcom/jarvis/assistant/JarvisApp;->c()LE1/e;

    move-result-object v1

    iget-object v3, p0, Lcom/jarvis/assistant/JarvisApp;->h:LG1/h;

    if-eqz v3, :cond_3

    iget-object v4, p0, Lcom/jarvis/assistant/JarvisApp;->k:LB/j;

    if-eqz v4, :cond_2

    invoke-virtual {p0}, Lcom/jarvis/assistant/JarvisApp;->b()Lh1/o;

    move-result-object v2

    invoke-direct {v0, v1, v3, v4, v2}, LB/j;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    iput-object v0, p0, Lcom/jarvis/assistant/JarvisApp;->l:LB/j;

    sget-object v0, Lz1/j;->a:Lw2/v;

    sget-object v0, Lt2/C;->a:LA2/e;

    invoke-static {v0}, Lt2/v;->a(Lb2/i;)Ly2/e;

    move-result-object v0

    invoke-static {p0, v0}, Lz1/j;->b(Landroid/content/Context;Lt2/t;)V

    new-instance v0, Ly1/a;

    invoke-direct {v0, p0}, Ly1/a;-><init>(Lcom/jarvis/assistant/JarvisApp;)V

    invoke-virtual {p0, v0}, Landroid/app/Application;->registerActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    return-void

    :cond_2
    const-string v0, "whatsAppAssistant"

    invoke-static {v0}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2

    :cond_3
    const-string v0, "youTubeAutomationManager"

    invoke-static {v0}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2

    :cond_4
    const-string v0, "contactResolver"

    invoke-static {v0}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2

    :cond_5
    const-string v0, "contactResolver"

    invoke-static {v0}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2

    :cond_6
    const-string v0, "memoryDatabase"

    invoke-static {v0}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2
.end method
