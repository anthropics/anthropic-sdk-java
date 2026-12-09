fix(client): keep going when the federation token cache can't be written

With a workload identity federation profile, every request failed when the SDK couldn't save the exchanged token under the config folder, as in a read-only or non-root container. The client now uses the token it holds in memory, and each process makes its own exchange.
