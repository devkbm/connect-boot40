package com.like.system.webresource.application.port.in.select;

import java.util.Optional;

public interface WebResourceSelectUseCase {
	Optional<WebResourceSelectDTO> select(String id);
}
