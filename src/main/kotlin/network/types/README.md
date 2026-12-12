All the objects and packets sent by the server. This is needed to rehydrate the default values omitted by the server. 
If not, we would need to handle this on the frontend, which is way worse due to how TypeScript works.

The files in `generated/` are generated, do not edit them. `NetworkMessage` and `NetworkEnum` are the base they build 
on. A packet which can't be decoded is logged and forwarded as the server sent it.