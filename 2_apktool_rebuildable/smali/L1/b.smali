.class public final LL1/b;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Ljava/lang/Object;

.field public b:Ljava/lang/Object;

.field public c:Ljava/lang/Object;

.field public d:Ljava/lang/Object;

.field public e:Ljava/lang/Object;

.field public f:Ljava/lang/Object;

.field public g:Ljava/lang/Object;

.field public h:Ljava/lang/Object;

.field public i:Ljava/lang/Object;

.field public j:Ljava/lang/Object;

.field public k:Ljava/lang/Object;

.field public l:Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LU0/i;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LL1/b;->a:Ljava/lang/Object;

    new-instance v0, LU0/i;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LL1/b;->b:Ljava/lang/Object;

    new-instance v0, LU0/i;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LL1/b;->c:Ljava/lang/Object;

    new-instance v0, LU0/i;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LL1/b;->d:Ljava/lang/Object;

    new-instance v0, LU0/a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LU0/a;-><init>(F)V

    iput-object v0, p0, LL1/b;->e:Ljava/lang/Object;

    new-instance v0, LU0/a;

    invoke-direct {v0, v1}, LU0/a;-><init>(F)V

    iput-object v0, p0, LL1/b;->f:Ljava/lang/Object;

    new-instance v0, LU0/a;

    invoke-direct {v0, v1}, LU0/a;-><init>(F)V

    iput-object v0, p0, LL1/b;->g:Ljava/lang/Object;

    new-instance v0, LU0/a;

    invoke-direct {v0, v1}, LU0/a;-><init>(F)V

    iput-object v0, p0, LL1/b;->h:Ljava/lang/Object;

    new-instance v0, LU0/e;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LL1/b;->i:Ljava/lang/Object;

    new-instance v0, LU0/e;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LL1/b;->j:Ljava/lang/Object;

    new-instance v0, LU0/e;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LL1/b;->k:Ljava/lang/Object;

    new-instance v0, LU0/e;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LL1/b;->l:Ljava/lang/Object;

    return-void
.end method

.method public static b(LK2/d;)V
    .locals 1

    instance-of v0, p0, LU0/i;

    if-eqz v0, :cond_0

    check-cast p0, LU0/i;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-void

    :cond_0
    instance-of v0, p0, LU0/d;

    if-eqz v0, :cond_1

    check-cast p0, LU0/d;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :cond_1
    return-void
.end method


# virtual methods
.method public a()LU0/j;
    .locals 2

    new-instance v0, LU0/j;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iget-object v1, p0, LL1/b;->a:Ljava/lang/Object;

    check-cast v1, LK2/d;

    iput-object v1, v0, LU0/j;->a:LK2/d;

    iget-object v1, p0, LL1/b;->b:Ljava/lang/Object;

    check-cast v1, LK2/d;

    iput-object v1, v0, LU0/j;->b:LK2/d;

    iget-object v1, p0, LL1/b;->c:Ljava/lang/Object;

    check-cast v1, LK2/d;

    iput-object v1, v0, LU0/j;->c:LK2/d;

    iget-object v1, p0, LL1/b;->d:Ljava/lang/Object;

    check-cast v1, LK2/d;

    iput-object v1, v0, LU0/j;->d:LK2/d;

    iget-object v1, p0, LL1/b;->e:Ljava/lang/Object;

    check-cast v1, LU0/c;

    iput-object v1, v0, LU0/j;->e:LU0/c;

    iget-object v1, p0, LL1/b;->f:Ljava/lang/Object;

    check-cast v1, LU0/c;

    iput-object v1, v0, LU0/j;->f:LU0/c;

    iget-object v1, p0, LL1/b;->g:Ljava/lang/Object;

    check-cast v1, LU0/c;

    iput-object v1, v0, LU0/j;->g:LU0/c;

    iget-object v1, p0, LL1/b;->h:Ljava/lang/Object;

    check-cast v1, LU0/c;

    iput-object v1, v0, LU0/j;->h:LU0/c;

    iget-object v1, p0, LL1/b;->i:Ljava/lang/Object;

    check-cast v1, LU0/e;

    iput-object v1, v0, LU0/j;->i:LU0/e;

    iget-object v1, p0, LL1/b;->j:Ljava/lang/Object;

    check-cast v1, LU0/e;

    iput-object v1, v0, LU0/j;->j:LU0/e;

    iget-object v1, p0, LL1/b;->k:Ljava/lang/Object;

    check-cast v1, LU0/e;

    iput-object v1, v0, LU0/j;->k:LU0/e;

    iget-object v1, p0, LL1/b;->l:Ljava/lang/Object;

    check-cast v1, LU0/e;

    iput-object v1, v0, LU0/j;->l:LU0/e;

    return-object v0
.end method
