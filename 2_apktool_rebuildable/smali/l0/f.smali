.class public final Ll0/f;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final h:LL/e;


# instance fields
.field public final a:LB/a;

.field public final b:LE2/c;

.field public final c:LL/e;

.field public final d:Ljava/util/concurrent/CopyOnWriteArrayList;

.field public e:Ljava/util/List;

.field public f:Ljava/util/List;

.field public g:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LL/e;

    invoke-direct {v0}, LL/e;-><init>()V

    sput-object v0, Ll0/f;->h:LL/e;

    return-void
.end method

.method public constructor <init>(LB/a;LE2/c;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    iput-object v0, p0, Ll0/f;->d:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Ll0/f;->f:Ljava/util/List;

    iput-object p1, p0, Ll0/f;->a:LB/a;

    iput-object p2, p0, Ll0/f;->b:LE2/c;

    sget-object p1, Ll0/f;->h:LL/e;

    iput-object p1, p0, Ll0/f;->c:LL/e;

    return-void
.end method


# virtual methods
.method public final a(LF/n;)V
    .locals 2

    iget-object v0, p0, Ll0/f;->d:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ll0/G;

    iget-object v1, v1, Ll0/G;->a:Ll0/H;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    goto :goto_0

    :cond_0
    if-eqz p1, :cond_1

    invoke-virtual {p1}, LF/n;->run()V

    :cond_1
    return-void
.end method

.method public final b(Ljava/util/List;LF/n;)V
    .locals 8

    iget v0, p0, Ll0/f;->g:I

    add-int/lit8 v5, v0, 0x1

    iput v5, p0, Ll0/f;->g:I

    iget-object v3, p0, Ll0/f;->e:Ljava/util/List;

    if-ne p1, v3, :cond_1

    if-eqz p2, :cond_0

    invoke-virtual {p2}, LF/n;->run()V

    :cond_0
    return-void

    :cond_1
    const/4 v0, 0x0

    iget-object v1, p0, Ll0/f;->a:LB/a;

    if-nez p1, :cond_2

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result p1

    const/4 v2, 0x0

    iput-object v2, p0, Ll0/f;->e:Ljava/util/List;

    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object v2

    iput-object v2, p0, Ll0/f;->f:Ljava/util/List;

    invoke-virtual {v1, v0, p1}, LB/a;->u(II)V

    invoke-virtual {p0, p2}, Ll0/f;->a(LF/n;)V

    return-void

    :cond_2
    if-nez v3, :cond_3

    iput-object p1, p0, Ll0/f;->e:Ljava/util/List;

    invoke-static {p1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    iput-object v2, p0, Ll0/f;->f:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    invoke-virtual {v1, v0, p1}, LB/a;->s(II)V

    invoke-virtual {p0, p2}, Ll0/f;->a(LF/n;)V

    return-void

    :cond_3
    iget-object v0, p0, Ll0/f;->b:LE2/c;

    iget-object v0, v0, LE2/c;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/ExecutorService;

    new-instance v7, Ll0/e;

    move-object v1, v7

    move-object v2, p0

    move-object v4, p1

    move-object v6, p2

    invoke-direct/range {v1 .. v6}, Ll0/e;-><init>(Ll0/f;Ljava/util/List;Ljava/util/List;ILF/n;)V

    invoke-interface {v0, v7}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method
