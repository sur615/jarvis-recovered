.class public final LP/m0;
.super LP/l0;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LP/l0;-><init>()V

    return-void
.end method

.method public constructor <init>(LP/v0;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, LP/l0;-><init>(LP/v0;)V

    return-void
.end method


# virtual methods
.method public c(ILG/c;)V
    .locals 1

    iget-object v0, p0, LP/l0;->c:Landroid/view/WindowInsets$Builder;

    invoke-static {p1}, LP/u0;->a(I)I

    move-result p1

    invoke-virtual {p2}, LG/c;->d()Landroid/graphics/Insets;

    move-result-object p2

    invoke-static {v0, p1, p2}, LA1/a;->s(Landroid/view/WindowInsets$Builder;ILandroid/graphics/Insets;)V

    return-void
.end method
