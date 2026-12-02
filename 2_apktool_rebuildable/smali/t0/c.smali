.class public final Lt0/c;
.super Lt0/m;
.source "SourceFile"


# instance fields
.field public a:Z

.field public final b:Landroid/view/ViewGroup;


# direct methods
.method public constructor <init>(Landroid/view/ViewGroup;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lt0/c;->a:Z

    iput-object p1, p0, Lt0/c;->b:Landroid/view/ViewGroup;

    return-void
.end method


# virtual methods
.method public final a(Lt0/l;)V
    .locals 2

    iget-boolean v0, p0, Lt0/c;->a:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Lt0/c;->b:Landroid/view/ViewGroup;

    const/4 v1, 0x0

    invoke-static {v0, v1}, La/a;->Z(Landroid/view/ViewGroup;Z)V

    :cond_0
    invoke-virtual {p1, p0}, Lt0/l;->x(Lt0/j;)Lt0/l;

    return-void
.end method

.method public final c(Lt0/l;)V
    .locals 1

    iget-object p1, p0, Lt0/c;->b:Landroid/view/ViewGroup;

    const/4 v0, 0x0

    invoke-static {p1, v0}, La/a;->Z(Landroid/view/ViewGroup;Z)V

    const/4 p1, 0x1

    iput-boolean p1, p0, Lt0/c;->a:Z

    return-void
.end method

.method public final d()V
    .locals 2

    iget-object v0, p0, Lt0/c;->b:Landroid/view/ViewGroup;

    const/4 v1, 0x0

    invoke-static {v0, v1}, La/a;->Z(Landroid/view/ViewGroup;Z)V

    return-void
.end method

.method public final e()V
    .locals 2

    iget-object v0, p0, Lt0/c;->b:Landroid/view/ViewGroup;

    const/4 v1, 0x1

    invoke-static {v0, v1}, La/a;->Z(Landroid/view/ViewGroup;Z)V

    return-void
.end method
