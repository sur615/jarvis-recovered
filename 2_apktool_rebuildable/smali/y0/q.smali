.class public final Ly0/q;
.super Ly0/b;
.source "SourceFile"


# virtual methods
.method public final b()Z
    .locals 2

    invoke-super {p0}, Ly0/c;->b()Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    :cond_0
    const-string v0, "MULTI_PROCESS"

    invoke-static {v0}, Lv2/j;->b(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_2

    sget v0, Lx0/g;->a:I

    sget-object v0, Ly0/r;->d:Ly0/b;

    invoke-virtual {v0}, Ly0/c;->b()Z

    move-result v0

    if-eqz v0, :cond_1

    sget-object v0, Ly0/t;->a:Ly0/u;

    invoke-interface {v0}, Ly0/u;->getStatics()Lorg/chromium/support_lib_boundary/StaticsBoundaryInterface;

    move-result-object v0

    invoke-interface {v0}, Lorg/chromium/support_lib_boundary/StaticsBoundaryInterface;->isMultiProcessEnabled()Z

    move-result v0

    return v0

    :cond_1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    const-string v1, "This method is not supported by the current version of the framework and the current WebView APK"

    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    return v1
.end method
