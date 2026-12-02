.class public final LP/s0;
.super LP/r0;
.source "SourceFile"


# static fields
.field public static final q:LP/v0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    invoke-static {}, LA1/a;->j()Landroid/view/WindowInsets;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v1, v0}, LP/v0;->g(Landroid/view/View;Landroid/view/WindowInsets;)LP/v0;

    move-result-object v0

    sput-object v0, LP/s0;->q:LP/v0;

    return-void
.end method

.method public constructor <init>(LP/v0;Landroid/view/WindowInsets;)V
    .locals 0

    invoke-direct {p0, p1, p2}, LP/r0;-><init>(LP/v0;Landroid/view/WindowInsets;)V

    return-void
.end method


# virtual methods
.method public final d(Landroid/view/View;)V
    .locals 0

    return-void
.end method

.method public f(I)LG/c;
    .locals 1

    iget-object v0, p0, LP/o0;->c:Landroid/view/WindowInsets;

    invoke-static {p1}, LP/u0;->a(I)I

    move-result p1

    invoke-static {v0, p1}, LA1/a;->f(Landroid/view/WindowInsets;I)Landroid/graphics/Insets;

    move-result-object p1

    invoke-static {p1}, LG/c;->c(Landroid/graphics/Insets;)LG/c;

    move-result-object p1

    return-object p1
.end method
