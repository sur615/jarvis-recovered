.class public final LB1/b;
.super Ld2/c;
.source "SourceFile"


# instance fields
.field public b:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

.field public c:Landroid/graphics/Rect;

.field public d:Ljava/lang/String;

.field public e:I

.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:LB1/c;

.field public i:I


# direct methods
.method public constructor <init>(LB1/c;Ld2/c;)V
    .locals 0

    iput-object p1, p0, LB1/b;->h:LB1/c;

    invoke-direct {p0, p2}, Ld2/c;-><init>(Lb2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    iput-object p1, p0, LB1/b;->g:Ljava/lang/Object;

    iget p1, p0, LB1/b;->i:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LB1/b;->i:I

    const/4 v1, 0x0

    const/4 v2, 0x0

    iget-object v0, p0, LB1/b;->h:LB1/c;

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v5, p0

    invoke-virtual/range {v0 .. v5}, LB1/c;->a(Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;Landroid/graphics/Rect;Ljava/lang/String;ILd2/c;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
